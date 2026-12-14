package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The lesson's counters and the agreement of the ordered walk with the set. */
class TwoSumTest {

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
    void lessonPairsAndTheirCounters() {
        BstTwoSum two = new BstTwoSum();
        assertArrayEquals(new int[] {20, 40}, two.pair(lesson(), 60));
        assertEquals(7, two.visits());
        assertEquals(5, two.steps());
        two.reset();
        assertArrayEquals(new int[] {20, 70}, two.pair(lesson(), 90));
        assertEquals(7, two.visits());
        assertEquals(2, two.steps());
        two.reset();
        assertArrayEquals(new int[] {20, 80}, two.pair(lesson(), 100));
        assertEquals(1, two.steps());
    }

    @Test
    void aTargetWithNoPair() {
        BstTwoSum two = new BstTwoSum();
        assertNull(two.pair(lesson(), 95));
        assertEquals(7, two.visits());
        assertEquals(6, two.steps());
        assertNull(two.pair(lesson(), 200));
        assertNull(two.pair(lesson(), 5));
    }

    @Test
    void theWalkBuildsTheSortedOrder() {
        BstTwoSum two = new BstTwoSum();
        two.pair(lesson(), 60);
        assertEquals(List.of(20, 30, 40, 50, 60, 70, 80), two.order());
    }

    @Test
    void theSetAnswersTheSameQuestion() {
        BstTwoSum two = new BstTwoSum();
        assertTrue(two.pairBySet(lesson(), 60));
        assertEquals(4, two.visits());
        assertEquals(4, two.steps());
        two.reset();
        assertTrue(two.pairBySet(lesson(), 100));
        assertEquals(5, two.visits());
        two.reset();
        assertFalse(two.pairBySet(lesson(), 95));
        assertEquals(7, two.visits());
    }

    @Test
    void theTwoFormsAgreeOnRandomTrees() {
        BstTwoSum two = new BstTwoSum();
        Random random = new Random(1913);
        for (int round = 0; round < 300; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            List<Integer> values = order(root, new ArrayList<>());
            int target = 1 + random.nextInt(1000);
            two.reset();
            int[] pair = two.pair(root, target);
            boolean bySet = two.pairBySet(root, target);
            assertEquals(pair != null, bySet);
            if (pair != null) {
                assertEquals(target, pair[0] + pair[1]);
                assertTrue(values.contains(pair[0]));
                assertTrue(values.contains(pair[1]));
            }
        }
    }

    @Test
    void theOrderedFormReadsEveryNode() {
        BstTwoSum two = new BstTwoSum();
        Random random = new Random(1914);
        for (int round = 0; round < 200; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            int size = order(root, new ArrayList<>()).size();
            two.reset();
            two.pair(root, 1 + random.nextInt(1000));
            assertEquals(size, two.visits());
            assertTrue(two.steps() <= size);
        }
    }

    @Test
    void theSetFormStopsWhenItFindsThePair() {
        BstTwoSum two = new BstTwoSum();
        Random random = new Random(1915);
        for (int round = 0; round < 200; round++) {
            BstNode root = BstEngine.of(randomStream(random)).root();
            List<Integer> values = order(root, new ArrayList<>());
            int target = 1 + random.nextInt(1000);
            two.reset();
            boolean found = two.pairBySet(root, target);
            assertTrue(two.visits() <= values.size());
            if (!found) {
                assertEquals(values.size(), two.visits());
            }
        }
    }

    @Test
    void theTwoRoutesAndTheEmptyTree() {
        BstTwoSum two = new BstTwoSum();
        assertEquals("order 20+40 after 7 reads and 5 moves, set true after 4 reads and 4 lookups",
                two.routes(lesson(), 60));
        assertEquals("order none after 7 reads and 6 moves, set false after 7 reads and 7 lookups",
                two.routes(lesson(), 95));
        assertEquals("order none after 0 reads and 0 moves, set false after 0 reads and 0 lookups",
                two.routes(null, 60));
    }

    @Test
    void aSingleNodeAndItsDouble() {
        BstTwoSum two = new BstTwoSum();
        BstNode single = new BstNode(7);
        assertNull(two.pair(single, 14));
        assertFalse(two.pairBySet(single, 14));
        two.reset();
        assertArrayEquals(new int[] {3, 7}, two.pair(new BstNode(7, new BstNode(3), null), 10));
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
