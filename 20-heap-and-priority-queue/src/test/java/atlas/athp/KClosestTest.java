package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The tenth reading: a bounded max heap over distances, or a partition that keeps the near side. */
class KClosestTest {

    private static final int[][] LESSON = {{1, 3}, {-2, 2}, {5, 5}};

    @Test
    void bothReadingsFindTheNearestPoint() {
        assertArrayEquals(new int[] {1}, KClosest.byBoundedHeap(LESSON, 1).indices());
        assertArrayEquals(new int[] {1}, KClosest.byQuickselect(LESSON, 1).indices());
    }

    @Test
    void theTwoNearestPointsAreTheFirstTwo() {
        assertArrayEquals(new int[] {0, 1}, KClosest.byBoundedHeap(LESSON, 2).indices());
        assertArrayEquals(new int[] {0, 1}, KClosest.byQuickselect(LESSON, 2).indices());
    }

    @Test
    void theHeapCostsFewerComparisonsThanThePartitionOnThreePoints() {
        KClosest.Run heap = KClosest.byBoundedHeap(LESSON, 1);
        KClosest.Run quick = KClosest.byQuickselect(LESSON, 1);
        assertEquals(2, heap.comparisons());
        assertEquals(2, heap.swaps());
        assertEquals(4, quick.comparisons());
        assertEquals(3, quick.swaps());
    }

    @Test
    void equalDistancesKeepTheEarlierPoint() {
        int[][] points = {{1, 1}, {-1, 1}, {1, -1}, {0, 5}};
        assertArrayEquals(new int[] {0, 1}, KClosest.byBoundedHeap(points, 2).indices());
        assertArrayEquals(new int[] {0, 1}, KClosest.byQuickselect(points, 2).indices());
    }

    @Test
    void askingForEveryPointReturnsEveryPoint() {
        int[][] points = {{1, 1}, {-1, 1}, {1, -1}, {0, 5}};
        assertArrayEquals(new int[] {0, 1, 2, 3}, KClosest.byBoundedHeap(points, 4).indices());
        assertArrayEquals(new int[] {0, 1, 2, 3}, KClosest.byQuickselect(points, 4).indices());
    }

    @Test
    void kOutsideTheCountIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> KClosest.byBoundedHeap(LESSON, 0));
        assertThrows(IllegalArgumentException.class, () -> KClosest.byQuickselect(LESSON, 4));
        assertThrows(IllegalArgumentException.class, () -> KClosest.byBoundedHeap(new int[0][], 1));
    }

    @Test
    void theTwoReadingsAgreeOnRandomInput() {
        Random random = new Random(2010);
        for (int trial = 0; trial < 200; trial++) {
            int[][] points = new int[1 + random.nextInt(30)][2];
            for (int[] point : points) {
                point[0] = random.nextInt(21) - 10;
                point[1] = random.nextInt(21) - 10;
            }
            int k = 1 + random.nextInt(points.length);
            long[] heapDistances = distancesOf(points, KClosest.byBoundedHeap(points, k).indices());
            long[] quickDistances = distancesOf(points, KClosest.byQuickselect(points, k).indices());
            assertArrayEquals(heapDistances, quickDistances);
        }
    }

    private static long[] distancesOf(int[][] points, int[] indices) {
        long[] out = new long[indices.length];
        for (int i = 0; i < indices.length; i++) {
            out[i] = (long) points[indices[i]][0] * points[indices[i]][0]
                    + (long) points[indices[i]][1] * points[indices[i]][1];
        }
        Arrays.sort(out);
        return out;
    }

    @Test
    void theAnswerHoldsTheKNearestDistances() {
        Random random = new Random(2010);
        for (int trial = 0; trial < 200; trial++) {
            int[][] points = new int[1 + random.nextInt(25)][2];
            for (int[] point : points) {
                point[0] = random.nextInt(41) - 20;
                point[1] = random.nextInt(41) - 20;
            }
            int k = 1 + random.nextInt(points.length);
            long[] distances = new long[points.length];
            for (int i = 0; i < points.length; i++) {
                distances[i] = (long) points[i][0] * points[i][0] + (long) points[i][1] * points[i][1];
            }
            long[] sorted = distances.clone();
            Arrays.sort(sorted);
            int[] got = KClosest.byBoundedHeap(points, k).indices();
            long[] gotDistances = new long[k];
            for (int i = 0; i < k; i++) {
                gotDistances[i] = distances[got[i]];
            }
            Arrays.sort(gotDistances);
            for (int i = 0; i < k; i++) {
                assertEquals(sorted[i], gotDistances[i]);
            }
        }
    }

    @Test
    void aThousandPointsWithATinyKCostaFewerComparisonsInTheHeap() {
        int[][] points = new int[1000][2];
        Random random = new Random(2010);
        for (int[] point : points) {
            point[0] = random.nextInt(2001) - 1000;
            point[1] = random.nextInt(2001) - 1000;
        }
        KClosest.Run heap = KClosest.byBoundedHeap(points, 10);
        KClosest.Run quick = KClosest.byQuickselect(points, 10);
        assertArrayEquals(quick.indices(), heap.indices());
        assertEquals(1270, heap.comparisons());
        assertEquals(1451, quick.comparisons());
    }
}
