package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The lesson's counts and the agreement of the lazy iterator with the eager one. */
class IteratorTest {

    private static BstNode lesson() {
        return BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
    }

    private static List<Integer> order(BstNode node, List<Integer> out) {
        if (node == null) {
            return out;
        }
        order(node.left, out);
        out.add(node.value);
        order(node.right, out);
        return out;
    }

    @Test
    void lessonSequenceAndItsCounts() {
        BstIterator it = new BstIterator(lesson());
        assertEquals(3, it.pending());
        assertEquals(3, it.pushes());
        assertEquals(20, it.next());
        assertEquals(3, it.pushes());
        assertEquals(1, it.pops());
        assertEquals(2, it.pending());
        assertEquals(30, it.next());
        assertEquals(4, it.pushes());
        assertEquals(2, it.pops());
        assertEquals(40, it.next());
        assertEquals(4, it.pushes());
        assertEquals(3, it.pops());
        assertEquals(1, it.pending());
    }

    @Test
    void theRestOfTheLessonSequence() {
        BstIterator it = new BstIterator(lesson());
        int[] expected = {20, 30, 40, 50, 60, 70, 80};
        int index = 0;
        while (it.hasNext()) {
            assertEquals(expected[index++], it.next());
        }
        assertEquals(7, index);
        assertEquals(7, it.pops());
        assertEquals(7, it.pushes());
        assertEquals(0, it.pending());
    }

    @Test
    void pushesNeverExceedTheSize() {
        Random random = new Random(1914);
        for (int round = 0; round < 300; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            List<Integer> values = order(root, new ArrayList<>());
            BstIterator it = new BstIterator(root);
            while (it.hasNext()) {
                it.next();
                assertTrue(it.pushes() <= values.size());
            }
            assertEquals(values.size(), it.pushes());
            assertEquals(values.size(), it.pops());
        }
    }

    @Test
    void theLazyAndEagerFormsAgree() {
        Random random = new Random(1915);
        for (int round = 0; round < 300; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            BstIterator it = new BstIterator(root);
            BstIterator.Eager eager = new BstIterator.Eager(root);
            List<Integer> values = order(root, new ArrayList<>());
            assertEquals(values.size(), eager.reads());
            int index = 0;
            while (it.hasNext()) {
                assertTrue(eager.hasNext());
                assertEquals(values.get(index), it.next());
                assertEquals(values.get(index), eager.next());
                index++;
            }
            assertFalse(eager.hasNext());
            assertEquals(values.size(), index);
        }
    }

    @Test
    void theEagerFormReadsBeforeTheFirstValue() {
        BstIterator.Eager eager = new BstIterator.Eager(lesson());
        assertEquals(7, eager.reads());
        assertEquals(20, eager.next());
        assertEquals(7, eager.reads());
        assertEquals(3, new BstIterator(lesson()).pushes());
        assertEquals(1, new BstIterator(new BstNode(7)).pushes());
    }

    @Test
    void anEmptyTreeHasNoValues() {
        BstIterator it = new BstIterator(null);
        assertFalse(it.hasNext());
        assertEquals(0, it.pushes());
        assertEquals(0, it.pending());
        assertThrows(IllegalStateException.class, it::next);
    }

    @Test
    void aChainKeepsOneValuePending() {
        BstNode chain = BstEngine.of(1, 2, 3, 4, 5, 6, 7).root();
        BstIterator it = new BstIterator(chain);
        assertEquals(1, it.pending());
        int value = 1;
        while (it.hasNext()) {
            assertEquals(value++, it.next());
            if (it.hasNext()) {
                assertEquals(1, it.pending());
            }
        }
        assertEquals(0, it.pending());
        assertEquals(8, value);
        assertEquals(7, it.pushes());
    }

    @Test
    void aSingleNodeAndTheEndOfTheWalk() {
        BstIterator it = new BstIterator(new BstNode(7));
        assertTrue(it.hasNext());
        assertEquals(7, it.next());
        assertFalse(it.hasNext());
        assertThrows(IllegalStateException.class, it::next);
    }

    @Test
    void thePendingCountStaysWithinTheHeight() {
        Random random = new Random(1916);
        for (int round = 0; round < 200; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            BstIterator it = new BstIterator(root);
            int height = height(root);
            while (it.hasNext()) {
                it.next();
                assertTrue(it.pending() <= height);
            }
        }
    }

    private static int height(BstNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    private static int[] randomStream(Random random) {
        int size = 1 + random.nextInt(40);
        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            values[i] = 1 + random.nextInt(500);
        }
        return values;
    }
}
