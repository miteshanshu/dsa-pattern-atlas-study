package atlas.mergek;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MergeKTest {
    private static final int[][] LESSON = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};

    @Test
    @DisplayName("the three lesson chains merge to one through nine through the heap")
    void heapRoute() {
        KWayMerger merger = new KWayMerger();
        KNode merged = merger.mergeHeap(KNodeArray.chains(LESSON));
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}, KNodeArray.values(merged));
    }

    @Test
    @DisplayName("the heap route pushes and polls one node per value and writes one reference per node")
    void heapCost() {
        KWayMerger merger = new KWayMerger();
        merger.mergeHeap(KNodeArray.chains(LESSON));
        assertEquals(9, merger.polls());
        assertEquals(9, merger.pushes());
        assertEquals(9, merger.writes());
    }

    @Test
    @DisplayName("the divide route returns the same chain and costs twelve comparisons on the lesson chains")
    void divideRoute() {
        KWayMerger merger = new KWayMerger();
        KNode merged = merger.mergeDivide(KNodeArray.chains(LESSON));
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}, KNodeArray.values(merged));
        assertEquals(12, merger.comparisons());
        assertEquals(14, merger.writes());
    }

    @Test
    @DisplayName("the sequential route compares more than the divide route on the lesson chains")
    void sequentialRoute() {
        KWayMerger merger = new KWayMerger();
        KNode merged = merger.mergeSequential(KNodeArray.chains(LESSON));
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9}, KNodeArray.values(merged));
        assertEquals(13, merger.comparisons());
        assertTrue(merger.comparisons() > 12);
    }

    @Test
    @DisplayName("no chains merge to nothing without a poll")
    void noChains() {
        KWayMerger merger = new KWayMerger();
        assertNull(merger.mergeHeap(new ArrayList<>()));
        assertNull(merger.mergeDivide(new ArrayList<>()));
        assertEquals(0, merger.polls());
    }

    @Test
    @DisplayName("a single chain comes back as itself")
    void oneChain() {
        KWayMerger merger = new KWayMerger();
        KNode head = KNodeArray.of(2, 3);
        assertTrue(merger.mergeHeap(List.of(head)) == head);
        assertTrue(merger.mergeDivide(List.of(head)) == head);
    }

    @Test
    @DisplayName("empty chains inside the set are skipped")
    void emptyChainsInside() {
        KWayMerger merger = new KWayMerger();
        KNode merged = merger.mergeHeap(KNodeArray.chains(new int[]{}, new int[]{4, 5}, new int[]{}));
        assertArrayEquals(new int[]{4, 5}, KNodeArray.values(merged));
        assertEquals(2, merger.polls());
    }

    @Test
    @DisplayName("equal values keep the order their chains were pushed in")
    void ties() {
        KWayMerger merger = new KWayMerger();
        KNode merged = merger.mergeHeap(KNodeArray.chains(new int[]{1, 1}, new int[]{1, 2}));
        assertArrayEquals(new int[]{1, 1, 1, 2}, KNodeArray.values(merged));
        assertEquals(4, merger.polls());
    }

    @Test
    @DisplayName("all three routes agree with the sorted value reference on random sets")
    void agreeWithReference() {
        Random random = new Random(1414);
        for (int round = 0; round < 200; round++) {
            List<KNode> heads = KNodeArray.chains(randomChains(random));
            int[] expected = MergeKOracle.mergedValues(KWayMerger.copyOf(heads));
            assertArrayEquals(expected, KNodeArray.values(new KWayMerger().mergeHeap(KWayMerger.copyOf(heads))));
            assertArrayEquals(expected, KNodeArray.values(new KWayMerger().mergeDivide(KWayMerger.copyOf(heads))));
            assertArrayEquals(expected, KNodeArray.values(new KWayMerger().mergeSequential(KWayMerger.copyOf(heads))));
        }
    }

    @Test
    @DisplayName("the heap route relinks the input nodes rather than copying them")
    void relinksInputNodes() {
        KWayMerger merger = new KWayMerger();
        List<KNode> heads = KNodeArray.chains(new int[]{1, 5}, new int[]{2, 6});
        KNode merged = merger.mergeHeap(heads);
        assertTrue(merged == heads.get(0));
        assertEquals(4, KNodeArray.size(merged));
    }

    private static int[][] randomChains(Random random) {
        int count = 1 + random.nextInt(5);
        int[][] groups = new int[count][];
        for (int i = 0; i < count; i++) {
            int[] values = new int[random.nextInt(5)];
            for (int j = 0; j < values.length; j++) {
                values[j] = random.nextInt(10);
            }
            java.util.Arrays.sort(values);
            groups[i] = values;
        }
        return groups;
    }
}
