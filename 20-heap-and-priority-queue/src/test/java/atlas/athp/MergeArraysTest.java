package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The twelfth reading: the array merge by a heap of cursors and by a tournament of pairs. */
class MergeArraysTest {

    @Test
    void threeArraysMergeIntoOneRun() {
        int[][] arrays = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9}, MergeArrays.byHeap(arrays).merged());
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9}, MergeArrays.byTournament(arrays).merged());
    }

    @Test
    void theHeapCostsFifteenComparisonsAndNineSteps() {
        MergeArrays.Run run = MergeArrays.byHeap(new int[][] {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}});
        assertEquals(15, run.comparisons());
        assertEquals(9, run.heapSteps());
    }

    @Test
    void theTournamentCostsThirteenComparisons() {
        MergeArrays.Run run = MergeArrays.byTournament(new int[][] {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}});
        assertEquals(13, run.comparisons());
        assertEquals(0, run.heapSteps());
    }

    @Test
    void oneArrayNeedsNoComparison() {
        MergeArrays.Run heap = MergeArrays.byHeap(new int[][] {{1, 2, 3}});
        MergeArrays.Run tournament = MergeArrays.byTournament(new int[][] {{1, 2, 3}});
        assertArrayEquals(new int[] {1, 2, 3}, heap.merged());
        assertEquals(0, heap.comparisons());
        assertEquals(3, heap.heapSteps());
        assertEquals(0, tournament.comparisons());
    }

    @Test
    void emptyArraysAreSkippedByBothReadings() {
        int[][] arrays = {{}, {2, 3}, {}, {1, 4}};
        assertArrayEquals(new int[] {1, 2, 3, 4}, MergeArrays.byHeap(arrays).merged());
        assertArrayEquals(new int[] {1, 2, 3, 4}, MergeArrays.byTournament(arrays).merged());
        assertArrayEquals(new int[0], MergeArrays.byHeap(new int[][] {{}, {}}).merged());
        assertArrayEquals(new int[0], MergeArrays.byTournament(new int[][] {{}, {}}).merged());
    }

    @Test
    void duplicatesFromDifferentArraysAllSurvive() {
        int[][] arrays = {{1, 1, 3}, {1, 2, 2}};
        assertArrayEquals(new int[] {1, 1, 1, 2, 2, 3}, MergeArrays.byHeap(arrays).merged());
        assertArrayEquals(new int[] {1, 1, 1, 2, 2, 3}, MergeArrays.byTournament(arrays).merged());
    }

    @Test
    void bothReadingsAgreeOnRandomInput() {
        Random random = new Random(2012);
        for (int trial = 0; trial < 300; trial++) {
            int count = 1 + random.nextInt(7);
            int[][] arrays = new int[count][];
            int total = 0;
            for (int i = 0; i < count; i++) {
                arrays[i] = new int[random.nextInt(6)];
                for (int j = 0; j < arrays[i].length; j++) {
                    arrays[i][j] = random.nextInt(40) - 20;
                }
                Arrays.sort(arrays[i]);
                total += arrays[i].length;
            }
            MergeArrays.Run heap = MergeArrays.byHeap(arrays);
            MergeArrays.Run tournament = MergeArrays.byTournament(arrays);
            int[] expected = new int[total];
            int at = 0;
            for (int[] array : arrays) {
                for (int value : array) {
                    expected[at++] = value;
                }
            }
            Arrays.sort(expected);
            assertArrayEquals(expected, heap.merged());
            assertArrayEquals(expected, tournament.merged());
            assertEquals(total, heap.heapSteps());
        }
    }

    @Test
    void theTournamentMergesAnOddCountOfArrays() {
        int[][] arrays = {{5}, {1}, {9}, {3}, {7}};
        assertArrayEquals(new int[] {1, 3, 5, 7, 9}, MergeArrays.byTournament(arrays).merged());
        assertArrayEquals(new int[] {1, 3, 5, 7, 9}, MergeArrays.byHeap(arrays).merged());
    }

    @Test
    void theTwoReadingsDifferOnAThousandValues() {
        int arrays = 8;
        int each = 125;
        int[][] data = new int[arrays][each];
        Random random = new Random(2012);
        for (int[] array : data) {
            for (int i = 0; i < each; i++) {
                array[i] = random.nextInt(10000);
            }
            Arrays.sort(array);
        }
        MergeArrays.Run heap = MergeArrays.byHeap(data);
        MergeArrays.Run tournament = MergeArrays.byTournament(data);
        assertEquals(3948, heap.comparisons());
        assertEquals(1000, heap.heapSteps());
        assertEquals(2985, tournament.comparisons());
        assertArrayEquals(heap.merged(), tournament.merged());
        assertTrue(tournament.comparisons() < heap.comparisons());
    }

    @Test
    void anArrayWithNoArraysIsRefused() {
        assertThrows(NullPointerException.class, () -> MergeArrays.byHeap(null));
    }
}
