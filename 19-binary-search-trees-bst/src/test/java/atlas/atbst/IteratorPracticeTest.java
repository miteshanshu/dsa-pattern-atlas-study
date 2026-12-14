package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The official examples of both problems and their answers against independent readings. */
class IteratorPracticeTest {

    private static BstNode lesson() {
        return BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
    }

    @Test
    void q173OfficialExamples() {
        Q173 it = new Q173(BstNode.fromQueue(new Integer[] {7, 3, 15, null, null, 9, 20}));
        assertEquals(3, it.next());
        assertEquals(7, it.next());
        assertTrue(it.hasNext());
        assertEquals(9, it.next());
        assertEquals(15, it.next());
        assertEquals(20, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    void q173OnTheLessonTree() {
        Q173 it = new Q173(lesson());
        assertEquals(20, it.next());
        assertEquals(30, it.next());
        assertTrue(it.hasNext());
        List<Integer> rest = new ArrayList<>();
        while (it.hasNext()) {
            rest.add(it.next());
        }
        assertEquals(List.of(40, 50, 60, 70, 80), rest);
    }

    @Test
    void q284OfficialExamples() {
        Q284 it = new Q284(List.of(1, 2, 3).iterator());
        assertEquals(1, it.peek());
        assertEquals(1, it.next());
        assertEquals(2, it.peek());
        assertEquals(2, it.next());
        assertEquals(3, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    void q284OnAnEmptySource() {
        Q284 it = new Q284(List.<Integer>of().iterator());
        assertFalse(it.hasNext());
    }

    @Test
    void q284OnASingleValue() {
        Q284 it = new Q284(List.of(9).iterator());
        assertTrue(it.hasNext());
        assertEquals(9, it.peek());
        assertEquals(9, it.peek());
        assertEquals(9, it.next());
        assertFalse(it.hasNext());
    }

    @Test
    void q173MatchesTheOrder() {
        Random random = new Random(1917);
        for (int round = 0; round < 200; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            List<Integer> values = new ArrayList<>();
            order(root, values);
            Q173 it = new Q173(root);
            List<Integer> seen = new ArrayList<>();
            while (it.hasNext()) {
                seen.add(it.next());
            }
            assertEquals(values, seen);
        }
    }

    @Test
    void q284MatchesACursor() {
        Random random = new Random(1918);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(20);
            List<Integer> source = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                source.add(random.nextInt(100));
            }
            Q284 it = new Q284(new ArrayList<>(source).iterator());
            int position = 0;
            while (position < source.size()) {
                assertEquals(source.get(position), it.peek());
                assertEquals(source.get(position), it.next());
                position++;
                assertEquals(position < source.size(), it.hasNext());
            }
        }
    }

    private static void order(BstNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        order(node.left, out);
        out.add(node.value);
        order(node.right, out);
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
