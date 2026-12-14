package atlas.mergetwo;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MergeTwoTest {
    private static SortedMerger merger = new SortedMerger();

    @Test
    @DisplayName("the lesson chain merges to 1, 1, 2, 3, 4, 4")
    void lessonChain() {
        MgNode merged = merger.mergeTwo(MgNodeArray.of(1, 2, 4), MgNodeArray.of(1, 3, 4));
        assertArrayEquals(new int[]{1, 1, 2, 3, 4, 4}, MgNodeArray.values(merged));
    }

    @Test
    @DisplayName("the lesson chain costs five comparisons and six links through the dummy")
    void lessonChainCost() {
        merger.reset();
        merger.mergeTwo(MgNodeArray.of(1, 2, 4), MgNodeArray.of(1, 3, 4));
        assertEquals(5, merger.comparisons());
        assertEquals(6, merger.links());
        assertEquals(5, merger.steps());
    }

    @Test
    @DisplayName("an empty left chain returns the right chain itself for one write")
    void emptyLeft() {
        MgNode right = MgNodeArray.of(2, 5);
        assertTrue(merger.mergeTwo(null, right) == right);
        merger.reset();
        merger.mergeTwo(null, right);
        assertEquals(0, merger.comparisons());
        assertEquals(1, merger.links());
    }

    @Test
    @DisplayName("an empty right chain returns the left chain itself")
    void emptyRight() {
        MgNode left = MgNodeArray.of(2, 5);
        assertTrue(merger.mergeTwo(left, null) == left);
    }

    @Test
    @DisplayName("two empty chains merge to nothing without a write")
    void bothEmpty() {
        merger.reset();
        assertNull(merger.mergeTwo(null, null));
        assertEquals(0, merger.links());
        assertEquals(0, merger.steps());
    }

    @Test
    @DisplayName("equal values come from the left chain first, so the merge is stable")
    void tiesComeFromLeft() {
        MgNode first = new MgNode(2);
        MgNode second = new MgNode(2);
        MgNode merged = merger.mergeTwo(first, second);
        assertTrue(merged == first);
        assertTrue(merged.next == second);
    }

    @Test
    @DisplayName("the merge relinks the input nodes instead of copying them")
    void relinksInputNodes() {
        MgNode left = MgNodeArray.of(1, 4);
        MgNode right = MgNodeArray.of(2, 3);
        MgNode merged = merger.mergeTwo(left, right);
        assertTrue(merged == left);
        assertEquals(4, MgNodeArray.size(merged));
        assertFalse(merged.next == null);
        assertTrue(merged.next == right);
    }

    @Test
    @DisplayName("the head route leaves the same values for one write fewer")
    void headRouteAgrees() {
        merger.reset();
        MgNode dummy = merger.mergeTwo(MgNodeArray.of(1, 2, 4), MgNodeArray.of(1, 3, 4));
        int dummyComparisons = merger.comparisons();
        int dummyLinks = merger.links();
        merger.reset();
        MgNode head = merger.mergeByHead(MgNodeArray.of(1, 2, 4), MgNodeArray.of(1, 3, 4));
        assertArrayEquals(MgNodeArray.values(dummy), MgNodeArray.values(head));
        assertEquals(dummyComparisons, merger.comparisons());
        assertEquals(dummyLinks, merger.links() + 1);
    }

    @Test
    @DisplayName("the recursive route agrees with the dummy route on the lesson chain")
    void recursiveRouteAgrees() {
        merger.reset();
        MgNode recursive = merger.mergeRecursive(MgNodeArray.of(1, 2, 4), MgNodeArray.of(1, 3, 4));
        assertArrayEquals(new int[]{1, 1, 2, 3, 4, 4}, MgNodeArray.values(recursive));
    }

    @Test
    @DisplayName("all three routes agree with the value and position reference on random chains")
    void agreeWithReference() {
        Random random = new Random(1413);
        for (int round = 0; round < 200; round++) {
            int[] left = sorted(random, random.nextInt(7));
            int[] right = sorted(random, random.nextInt(7));
            int[] expected = MergeOracle.mergeValues(left, right);
            assertArrayEquals(expected, MgNodeArray.values(merger.mergeTwo(MgNodeArray.of(left), MgNodeArray.of(right))));
            assertArrayEquals(expected, MgNodeArray.values(merger.mergeByHead(MgNodeArray.of(left), MgNodeArray.of(right))));
            assertArrayEquals(expected, MgNodeArray.values(merger.mergeRecursive(MgNodeArray.of(left), MgNodeArray.of(right))));
        }
    }

    private static int[] sorted(Random random, int size) {
        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            values[i] = random.nextInt(10);
        }
        java.util.Arrays.sort(values);
        return values;
    }
}
