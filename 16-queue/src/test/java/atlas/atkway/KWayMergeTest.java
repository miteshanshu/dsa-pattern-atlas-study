package atlas.atkway;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class KWayMergeTest {

    private static SortedRun[] lesson() {
        return new SortedRun[] {
            new SortedRun(new int[] {1, 4, 7}),
            new SortedRun(new int[] {2, 5, 8}),
            new SortedRun(new int[] {3, 6, 9}),
            new SortedRun(new int[] {0, 10}),
        };
    }

    @Test
    @DisplayName("the lesson merges to every number once, in order")
    void lessonMerges() {
        int[] merged = KWayMerge.merge(lesson(), new MergeStats());
        assertArrayEquals(new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, merged);
    }

    @Test
    @DisplayName("the lesson reads eleven offers, eleven polls and a heap of four")
    void lessonCounters() {
        MergeStats stats = new MergeStats();
        KWayMerge.merge(lesson(), stats);
        assertEquals("offers 11 polls 11 comparisons 29 peak 4", stats.toString());
    }

    @Test
    @DisplayName("no runs merge to nothing, and an empty run inside the set changes nothing")
    void emptyCases() {
        assertArrayEquals(new int[0], KWayMerge.merge(new SortedRun[0], new MergeStats()));
        SortedRun[] withEmpty = {new SortedRun(new int[] {1}), new SortedRun(new int[0]), new SortedRun(new int[] {0})};
        assertArrayEquals(new int[] {0, 1}, KWayMerge.merge(withEmpty, new MergeStats()));
    }

    @Test
    @DisplayName("one run merges to itself, duplicates and all")
    void singleRun() {
        SortedRun[] one = {new SortedRun(new int[] {5, 5, 6})};
        assertArrayEquals(new int[] {5, 5, 6}, KWayMerge.merge(one, new MergeStats()));
    }

    @Test
    @DisplayName("equal values across runs come out in run order, which keeps the merge stable")
    void duplicatesAcrossRuns() {
        SortedRun[] tied = {new SortedRun(new int[] {1, 1}), new SortedRun(new int[] {1, 2})};
        assertArrayEquals(new int[] {1, 1, 1, 2}, KWayMerge.merge(tied, new MergeStats()));
    }

    @Test
    @DisplayName("the merge agrees with collecting every value and sorting, on five hundred random sets")
    void randomSets() {
        Random random = new Random(1620);
        for (int trial = 0; trial < 500; trial++) {
            int count = random.nextInt(6);
            SortedRun[] runs = new SortedRun[count];
            for (int run = 0; run < count; run++) {
                int length = random.nextInt(5);
                int[] values = new int[length];
                int value = random.nextInt(4);
                for (int i = 0; i < length; i++) {
                    value += random.nextInt(3);
                    values[i] = value;
                }
                runs[run] = new SortedRun(values);
            }
            SortedRun[] forOracle = new SortedRun[runs.length];
            for (int run = 0; run < runs.length; run++) {
                int[] values = new int[runs[run].size()];
                for (int i = 0; i < values.length; i++) {
                    values[i] = runs[run].head();
                    runs[run].advance();
                }
                forOracle[run] = new SortedRun(values);
                runs[run] = new SortedRun(values);
            }
            assertArrayEquals(MergeOracle.merge(forOracle), KWayMerge.merge(runs, new MergeStats()), "trial " + trial);
        }
    }

    @Test
    @DisplayName("a run that is not sorted, a null run and a spent cursor are refused")
    void runRefusals() {
        assertThrows(IllegalArgumentException.class, () -> new SortedRun(null));
        assertThrows(IllegalArgumentException.class, () -> new SortedRun(new int[] {3, 2}));
        SortedRun spent = new SortedRun(new int[] {1});
        assertEquals(1, spent.advance());
        assertTrue(!spent.hasNext());
        assertEquals(Integer.MAX_VALUE, spent.head());
        assertThrows(IllegalStateException.class, spent::advance);
    }

    @Test
    @DisplayName("the heap refuses an empty poll, an empty peek and a run out of range")
    void heapRefusals() {
        RunHeap heap = new RunHeap(lesson(), new MergeStats());
        assertTrue(heap.isEmpty());
        assertThrows(IllegalStateException.class, heap::poll);
        assertThrows(IllegalStateException.class, heap::peek);
        assertThrows(IllegalArgumentException.class, () -> heap.offer(4));
        assertThrows(IllegalArgumentException.class, () -> new RunHeap(null, new MergeStats()));
        assertThrows(IllegalArgumentException.class, () -> new RunHeap(lesson(), null));
    }

    @Test
    @DisplayName("the heap grows past its first size and keeps the smallest head on top")
    void heapGrows() {
        SortedRun[] many = new SortedRun[9];
        for (int run = 0; run < many.length; run++) {
            many[run] = new SortedRun(new int[] {9 - run});
        }
        MergeStats stats = new MergeStats();
        RunHeap heap = new RunHeap(many, stats);
        for (int run = 0; run < many.length; run++) {
            heap.offer(run);
        }
        assertEquals(9, heap.size());
        assertEquals(8, heap.peek());
        assertEquals(8, heap.poll());
        assertEquals(7, heap.peek());
        assertEquals(9, stats.peak());
    }

    @Test
    @DisplayName("a null set of runs and a null counter are refused")
    void argumentRefusals() {
        assertThrows(IllegalArgumentException.class, () -> KWayMerge.merge(null, new MergeStats()));
        assertThrows(IllegalArgumentException.class, () -> KWayMerge.merge(lesson(), null));
        assertThrows(IllegalArgumentException.class, () -> KWayMerge.merge(new SortedRun[] {null}, new MergeStats()));
        assertThrows(IllegalArgumentException.class, () -> MergeOracle.merge(null));
        assertThrows(IllegalArgumentException.class, () -> MergeOracle.merge(new SortedRun[] {null}));
    }
}
