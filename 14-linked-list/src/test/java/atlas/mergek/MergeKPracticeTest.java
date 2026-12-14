package atlas.mergek;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MergeKPracticeTest {
    @Test
    @DisplayName("632 answers 20 to 24 on the first official example")
    void smallestRangeFirstExample() {
        List<int[]> lists = new ArrayList<>();
        lists.add(new int[]{4, 10, 15, 24, 26});
        lists.add(new int[]{0, 9, 12, 20});
        lists.add(new int[]{5, 18, 22, 30});
        assertArrayEquals(new int[]{20, 24}, SmallestRange632.smallestRange(lists));
    }

    @Test
    @DisplayName("632 answers one to one when every list starts with one")
    void smallestRangeSecondExample() {
        List<int[]> lists = new ArrayList<>();
        lists.add(new int[]{1, 2, 3});
        lists.add(new int[]{1, 2, 3});
        lists.add(new int[]{1, 2, 3});
        assertArrayEquals(new int[]{1, 1}, SmallestRange632.smallestRange(lists));
    }

    @Test
    @DisplayName("632 answers a single value when only one list arrives")
    void smallestRangeOneList() {
        List<int[]> lists = new ArrayList<>();
        lists.add(new int[]{5, 9, 12});
        assertArrayEquals(new int[]{5, 5}, SmallestRange632.smallestRange(lists));
    }

    @Test
    @DisplayName("632 keeps negative values in range")
    void smallestRangeNegatives() {
        List<int[]> lists = new ArrayList<>();
        lists.add(new int[]{-8, -3, 5});
        lists.add(new int[]{-4, 1, 9});
        assertArrayEquals(new int[]{-4, -3}, SmallestRange632.smallestRange(lists));
    }

    @Test
    @DisplayName("632 agrees with a scan of every candidate range on random lists")
    void smallestRangeAgreesWithScan() {
        Random random = new Random(1414);
        for (int round = 0; round < 100; round++) {
            int count = 1 + random.nextInt(3);
            List<int[]> lists = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                int[] values = new int[1 + random.nextInt(4)];
                for (int j = 0; j < values.length; j++) {
                    values[j] = random.nextInt(11) - 5;
                }
                Arrays.sort(values);
                lists.add(values);
            }
            assertArrayEquals(referenceRange(lists), SmallestRange632.smallestRange(lists));
        }
    }

    @Test
    @DisplayName("1439 answers seven for the fifth smallest sum")
    void kthSumFirstExample() {
        assertEquals(7, KthSmallestSum1439.kthSmallest(new int[][]{{1, 3, 11}, {2, 4, 6}}, 5));
    }

    @Test
    @DisplayName("1439 answers seventeen for the ninth smallest sum")
    void kthSumSecondExample() {
        assertEquals(17, KthSmallestSum1439.kthSmallest(new int[][]{{1, 3, 11}, {2, 4, 6}}, 9));
    }

    @Test
    @DisplayName("1439 answers nine on the three row example")
    void kthSumThirdExample() {
        assertEquals(9, KthSmallestSum1439.kthSmallest(new int[][]{{1, 10, 10}, {1, 4, 5}, {2, 3, 6}}, 7));
    }

    @Test
    @DisplayName("1439 answers the sum of the first column for the smallest sum")
    void kthSumSmallest() {
        assertEquals(3, KthSmallestSum1439.kthSmallest(new int[][]{{1, 3, 11}, {2, 4, 6}}, 1));
    }

    @Test
    @DisplayName("1439 agrees with every combination on random small matrices")
    void kthSumAgreesWithCombinations() {
        Random random = new Random(1414);
        for (int round = 0; round < 100; round++) {
            int rows = 1 + random.nextInt(3);
            int[][] matrix = new int[rows][];
            for (int i = 0; i < rows; i++) {
                int[] row = new int[1 + random.nextInt(3)];
                for (int j = 0; j < row.length; j++) {
                    row[j] = 1 + random.nextInt(9);
                }
                Arrays.sort(row);
                matrix[i] = row;
            }
            int[] all = new int[1];
            all[0] = 0;
            for (int[] row : matrix) {
                int[] next = new int[all.length * row.length];
                int at = 0;
                for (int base : all) {
                    for (int value : row) {
                        next[at++] = base + value;
                    }
                }
                all = next;
            }
            Arrays.sort(all);
            int k = 1 + random.nextInt(all.length);
            assertEquals(all[k - 1], KthSmallestSum1439.kthSmallest(matrix, k));
        }
    }

    private static int[] referenceRange(List<int[]> lists) {
        int bestLow = 0;
        int bestHigh = 0;
        boolean found = false;
        for (int[] from : lists) {
            for (int low : from) {
                for (int[] to : lists) {
                    for (int high : to) {
                        if (high < low) {
                            continue;
                        }
                        boolean covers = true;
                        for (int[] values : lists) {
                            boolean inside = false;
                            for (int value : values) {
                                if (value >= low && value <= high) {
                                    inside = true;
                                    break;
                                }
                            }
                            if (!inside) {
                                covers = false;
                                break;
                            }
                        }
                        if (covers && (!found || high - low < bestHigh - bestLow
                                || (high - low == bestHigh - bestLow && low < bestLow))) {
                            bestLow = low;
                            bestHigh = high;
                            found = true;
                        }
                    }
                }
            }
        }
        return new int[]{bestLow, bestHigh};
    }
}
