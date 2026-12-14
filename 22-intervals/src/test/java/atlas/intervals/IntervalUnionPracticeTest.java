package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class IntervalUnionPracticeTest {

    @Test
    void q2570FirstExample() {
        assertArrayEquals(new int[][] {{1, 5}, {2, 3}, {3, 4}, {4, 6}},
                Q2570.mergeArrays(new int[][] {{1, 2}, {2, 3}, {4, 5}}, new int[][] {{1, 3}, {3, 4}, {4, 1}}));
    }

    @Test
    void q2570SecondExample() {
        assertArrayEquals(new int[][] {{1, 3}, {2, 4}, {3, 6}, {4, 3}, {5, 5}},
                Q2570.mergeArrays(new int[][] {{2, 4}, {3, 6}, {5, 5}}, new int[][] {{1, 3}, {4, 3}}));
    }

    @Test
    void q2570WithOneEmptyList() {
        assertArrayEquals(new int[][] {{1, 2}, {3, 4}},
                Q2570.mergeArrays(new int[][] {{1, 2}, {3, 4}}, new int[0][]));
        assertArrayEquals(new int[][] {{1, 2}, {3, 4}},
                Q2570.mergeArrays(new int[0][], new int[][] {{1, 2}, {3, 4}}));
    }

    @Test
    void q2570WithBothListsEmpty() {
        assertEquals(0, Q2570.mergeArrays(new int[0][], new int[0][]).length);
    }

    @Test
    void q2570SumsEverySharedKey() {
        assertArrayEquals(new int[][] {{5, 7}}, Q2570.mergeArrays(new int[][] {{5, 3}}, new int[][] {{5, 4}}));
    }

    @Test
    void q2570MatchesATreeMapOnRandomCases() {
        Random random = new Random(2570);
        for (int i = 0; i < 150; i++) {
            int[][] first = sortedPairs(random);
            int[][] second = sortedPairs(random);
            TreeMap<Integer, Integer> expected = new TreeMap<>();
            for (int[] pair : first) {
                expected.merge(pair[0], pair[1], Integer::sum);
            }
            for (int[] pair : second) {
                expected.merge(pair[0], pair[1], Integer::sum);
            }
            int[][] want = new int[expected.size()][];
            int at = 0;
            for (var entry : expected.entrySet()) {
                want[at++] = new int[] {entry.getKey(), entry.getValue()};
            }
            assertArrayEquals(want, Q2570.mergeArrays(first, second),
                    Arrays.deepToString(first) + " " + Arrays.deepToString(second));
        }
    }

    @Test
    void q26FirstExample() {
        int[] nums = {1, 1, 2};
        assertEquals(2, Q26.removeDuplicates(nums));
        assertArrayEquals(new int[] {1, 2}, Arrays.copyOf(nums, 2));
    }

    @Test
    void q26SecondExample() {
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        assertEquals(5, Q26.removeDuplicates(nums));
        assertArrayEquals(new int[] {0, 1, 2, 3, 4}, Arrays.copyOf(nums, 5));
    }

    @Test
    void q26WithOneValue() {
        int[] nums = {7};
        assertEquals(1, Q26.removeDuplicates(nums));
        assertArrayEquals(new int[] {7}, Arrays.copyOf(nums, 1));
    }

    @Test
    void q26WithEveryValueEqual() {
        int[] nums = {4, 4, 4, 4};
        assertEquals(1, Q26.removeDuplicates(nums));
        assertArrayEquals(new int[] {4}, Arrays.copyOf(nums, 1));
    }

    @Test
    void q26MatchesDistinctCountOnRandomCases() {
        Random random = new Random(26);
        for (int i = 0; i < 150; i++) {
            int size = random.nextInt(8);
            int[] nums = new int[size];
            int current = random.nextInt(3);
            for (int j = 0; j < size; j++) {
                nums[j] = current;
                current += random.nextInt(3);
            }
            int[] sorted = nums.clone();
            int expected = 0;
            for (int j = 0; j < sorted.length; j++) {
                if (j == 0 || sorted[j] != sorted[j - 1]) {
                    expected++;
                }
            }
            int kept = Q26.removeDuplicates(nums);
            assertEquals(expected, kept, Arrays.toString(sorted));
            int[] prefix = Arrays.copyOf(nums, kept);
            for (int j = 1; j < prefix.length; j++) {
                assertEquals(true, prefix[j - 1] < prefix[j], Arrays.toString(prefix));
            }
        }
    }

    private static int[][] sortedPairs(Random random) {
        int size = random.nextInt(4);
        int[][] pairs = new int[size][];
        int key = random.nextInt(4);
        for (int i = 0; i < size; i++) {
            pairs[i] = new int[] {key, 1 + random.nextInt(5)};
            key += 1 + random.nextInt(3);
        }
        return pairs;
    }
}
