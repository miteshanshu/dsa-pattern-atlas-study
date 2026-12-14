package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The eleventh reading: one cursor per list, all of them in one min heap. */
class MergeKTest {

    @Test
    void threeListsMergeIntoOneRun() {
        int[][] lists = {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}};
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9}, MergeK.merge(lists).merged());
    }

    @Test
    void theThreeListsCostFifteenComparisonsAndNineSteps() {
        MergeK.Run run = MergeK.merge(new int[][] {{1, 4, 7}, {2, 5, 8}, {3, 6, 9}});
        assertEquals(15, run.comparisons());
        assertEquals(9, run.heapSteps());
    }

    @Test
    void oneListNeedsNoComparison() {
        MergeK.Run run = MergeK.merge(new int[][] {{1, 2, 3}});
        assertArrayEquals(new int[] {1, 2, 3}, run.merged());
        assertEquals(0, run.comparisons());
        assertEquals(3, run.heapSteps());
    }

    @Test
    void emptyListsAreSkipped() {
        assertArrayEquals(new int[] {1, 2, 3, 4}, MergeK.merge(new int[][] {{}, {2, 3}, {}, {1, 4}}).merged());
        assertArrayEquals(new int[0], MergeK.merge(new int[][] {{}, {}}).merged());
    }

    @Test
    void duplicatesFromDifferentListsAllSurvive() {
        assertArrayEquals(new int[] {1, 1, 1, 2, 2, 3}, MergeK.merge(new int[][] {{1, 1, 3}, {1, 2, 2}}).merged());
    }

    @Test
    void twoListsMergeByWalkingBoth() {
        assertArrayEquals(new int[] {1, 1, 2, 3, 4, 4}, MergeK.mergeTwo(new int[] {1, 2, 4}, new int[] {1, 3, 4}));
        assertArrayEquals(new int[] {1, 2, 3}, MergeK.mergeTwo(new int[] {1, 2, 3}, new int[0]));
    }

    @Test
    void theMergedRunIsSortedOnRandomInput() {
        Random random = new Random(2011);
        for (int trial = 0; trial < 200; trial++) {
            int count = 1 + random.nextInt(6);
            int[][] lists = new int[count][];
            int total = 0;
            for (int i = 0; i < count; i++) {
                int length = random.nextInt(6);
                lists[i] = new int[length];
                for (int j = 0; j < length; j++) {
                    lists[i][j] = random.nextInt(30);
                }
                Arrays.sort(lists[i]);
                total += length;
            }
            int[] merged = MergeK.merge(lists).merged();
            assertEquals(total, merged.length);
            int[] expected = new int[total];
            int at = 0;
            for (int[] list : lists) {
                for (int value : list) {
                    expected[at++] = value;
                }
            }
            Arrays.sort(expected);
            assertArrayEquals(expected, merged);
        }
    }

    @Test
    void theHeapStepsEqualTheNumberOfValues() {
        Random random = new Random(2011);
        for (int trial = 0; trial < 100; trial++) {
            int[][] lists = new int[1 + random.nextInt(5)][];
            int total = 0;
            for (int i = 0; i < lists.length; i++) {
                lists[i] = new int[random.nextInt(4)];
                for (int j = 0; j < lists[i].length; j++) {
                    lists[i][j] = random.nextInt(20);
                }
                Arrays.sort(lists[i]);
                total += lists[i].length;
            }
            assertEquals(total, MergeK.merge(lists).heapSteps());
        }
    }

    @Test
    void anArrayWithNoListsIsRefused() {
        assertThrows(NullPointerException.class, () -> MergeK.merge(null));
    }
}
