package atlas.rangesum;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RangeSumPracticeTest {
    @Test
    void officialExamples() {
        assertEquals(58, new OddLengthTotal().sumOddLengthSubarrays(new int[] {1, 4, 2, 5, 3}));
        assertEquals(3, new OddLengthTotal().sumOddLengthSubarrays(new int[] {1, 2}));
        assertEquals(66, new OddLengthTotal().sumOddLengthSubarrays(new int[] {10, 11, 12}));
        String[] w1 = {"aba", "bcb", "ece", "aa", "e"};
        assertArrayEquals(new int[] {2, 3, 0}, RangeSum.vowelStrings(w1, new int[][] {{0, 2}, {1, 4}, {1, 1}}));
        assertArrayEquals(new int[] {2, 3, 0}, new VowelStringRanges().vowelStrings(w1, new int[][] {{0, 2}, {1, 4}, {1, 1}}));
        String[] w2 = {"a", "e", "i"};
        assertArrayEquals(new int[] {3, 2, 1}, RangeSum.vowelStrings(w2, new int[][] {{0, 2}, {0, 1}, {2, 2}}));
        assertArrayEquals(new boolean[] {false}, RangeSum.specialQueries(new int[] {3, 4, 1, 2, 6}, new int[][] {{0, 4}}));
        assertArrayEquals(new boolean[] {false, true}, RangeSum.specialQueries(new int[] {4, 3, 1, 6}, new int[][] {{0, 2}, {2, 3}}));
        assertArrayEquals(new boolean[] {false, true}, new SpecialArrayQueries().isArraySpecial(new int[] {4, 3, 1, 6}, new int[][] {{0, 2}, {2, 3}}));
    }

    @Test
    void vowelQueriesMatchTheOracleAndTheStandaloneClass() {
        Random rnd = new Random(2203);
        String letters = "abcdeiou";
        for (int round = 0; round < 1500; round++) {
            int n = 1 + rnd.nextInt(12);
            String[] words = new String[n];
            for (int i = 0; i < n; i++) {
                StringBuilder sb = new StringBuilder();
                int len = 1 + rnd.nextInt(4);
                for (int k = 0; k < len; k++) sb.append(letters.charAt(rnd.nextInt(letters.length())));
                words[i] = sb.toString();
            }
            int[][] qs = new int[8][2];
            for (int[] q : qs) { q[0] = rnd.nextInt(n); q[1] = q[0] + rnd.nextInt(n - q[0]); }
            int[] expected = RangeSumOracle.vowelStrings(words, qs);
            assertArrayEquals(expected, RangeSum.vowelStrings(words, qs));
            assertArrayEquals(expected, new VowelStringRanges().vowelStrings(words, qs));
        }
    }

    @Test
    void specialQueriesMatchTheOracleAndTheStandaloneClass() {
        Random rnd = new Random(2204);
        for (int round = 0; round < 1500; round++) {
            int n = 1 + rnd.nextInt(14);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = 1 + rnd.nextInt(9);
            int[][] qs = new int[8][2];
            for (int[] q : qs) { q[0] = rnd.nextInt(n); q[1] = q[0] + rnd.nextInt(n - q[0]); }
            boolean[] expected = RangeSumOracle.specialQueries(nums, qs);
            assertArrayEquals(expected, RangeSum.specialQueries(nums, qs));
            assertArrayEquals(expected, new SpecialArrayQueries().isArraySpecial(nums, qs));
        }
        assertArrayEquals(new boolean[] {true}, RangeSum.specialQueries(new int[] {7}, new int[][] {{0, 0}}));
    }

    @Test
    void largeInputsStayWithinRangeAndRejectBadQueries() {
        int[] big = new int[100000];
        java.util.Arrays.fill(big, 100000);
        assertEquals(10_000_000_000L, RangeSum.inclusive(RangeSum.build(big), 0, 99999));
        String[] words = new String[100000];
        java.util.Arrays.fill(words, "a");
        int[] ans = RangeSum.vowelStrings(words, new int[][] {{0, 99999}});
        assertEquals(100000, ans[0]);
        int[] hundred = new int[100];
        java.util.Arrays.fill(hundred, 1000);
        assertEquals(RangeSumOracle.sumOddLength(hundred), new OddLengthTotal().sumOddLengthSubarrays(hundred));
        assertThrows(IllegalArgumentException.class, () -> RangeSum.vowelStrings(new String[] {"a"}, new int[][] {{0, 1}}));
        assertThrows(IllegalArgumentException.class, () -> RangeSum.specialQueries(new int[] {1, 2}, new int[][] {{1, 0}}));
    }
}
