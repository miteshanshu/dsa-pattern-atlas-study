package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PlatformEventsPracticeTest {

    @Test
    void q88FirstExample() {
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        Q88.merge(nums1, 3, new int[] {2, 5, 6}, 3);
        assertArrayEquals(new int[] {1, 2, 2, 3, 5, 6}, nums1);
    }

    @Test
    void q88SecondExample() {
        int[] nums1 = {1};
        Q88.merge(nums1, 1, new int[0], 0);
        assertArrayEquals(new int[] {1}, nums1);
    }

    @Test
    void q88WithAnEmptyFirstArray() {
        int[] nums1 = {0};
        Q88.merge(nums1, 0, new int[] {1}, 1);
        assertArrayEquals(new int[] {1}, nums1);
    }

    @Test
    void q88WritesNothingWhenTheSecondArrayIsEmpty() {
        int[] nums1 = {2, 3, 0};
        Q88.merge(nums1, 2, new int[0], 0);
        assertArrayEquals(new int[] {2, 3, 0}, nums1);
    }

    @Test
    void q88MatchesASortOnRandomCases() {
        Random random = new Random(88);
        for (int i = 0; i < 150; i++) {
            int m = random.nextInt(5);
            int n = random.nextInt(5);
            int[] first = sorted(random, m);
            int[] second = sorted(random, n);
            int[] nums1 = new int[m + n];
            System.arraycopy(first, 0, nums1, 0, m);
            int[] expected = new int[m + n];
            System.arraycopy(first, 0, expected, 0, m);
            System.arraycopy(second, 0, expected, m, n);
            Arrays.sort(expected);
            Q88.merge(nums1, m, second, n);
            assertArrayEquals(expected, nums1, Arrays.toString(first) + " " + Arrays.toString(second));
        }
    }

    @Test
    void q977FirstExample() {
        assertArrayEquals(new int[] {0, 1, 9, 16, 100}, Q977.sortedSquares(new int[] {-4, -1, 0, 3, 10}));
    }

    @Test
    void q977SecondExample() {
        assertArrayEquals(new int[] {4, 9, 9, 49, 121}, Q977.sortedSquares(new int[] {-7, -3, 2, 3, 11}));
    }

    @Test
    void q977WithOneValue() {
        assertArrayEquals(new int[] {9}, Q977.sortedSquares(new int[] {-3}));
        assertArrayEquals(new int[] {9}, Q977.sortedSquares(new int[] {3}));
    }

    @Test
    void q977WithEveryValueNegative() {
        assertArrayEquals(new int[] {1, 4, 9}, Q977.sortedSquares(new int[] {-3, -2, -1}));
    }

    @Test
    void q977MatchesSortingTheSquaresOnRandomCases() {
        Random random = new Random(977);
        for (int i = 0; i < 150; i++) {
            int size = 1 + random.nextInt(6);
            int[] nums = new int[size];
            int current = random.nextInt(6) - 3;
            for (int j = 0; j < size; j++) {
                nums[j] = current;
                current += random.nextInt(4);
            }
            int[] expected = new int[size];
            for (int j = 0; j < size; j++) {
                expected[j] = nums[j] * nums[j];
            }
            Arrays.sort(expected);
            assertArrayEquals(expected, Q977.sortedSquares(nums), Arrays.toString(nums));
        }
    }

    private static int[] sorted(Random random, int size) {
        int[] values = new int[size];
        int current = random.nextInt(4);
        for (int i = 0; i < size; i++) {
            values[i] = current;
            current += random.nextInt(3);
        }
        return values;
    }
}
