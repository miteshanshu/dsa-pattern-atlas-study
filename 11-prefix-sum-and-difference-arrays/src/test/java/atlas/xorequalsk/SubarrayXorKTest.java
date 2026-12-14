package atlas.xorequalsk;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SubarrayXorKTest {
    @Test
    void countOnTheRowSampleAndSmallCases() {
        assertEquals(4, SubarrayXorK.countSubarraysXorK(new int[] {4, 2, 2, 6, 4}, 6));
        assertEquals(0, SubarrayXorK.countSubarraysXorK(new int[] {}, 0));
        assertEquals(1, SubarrayXorK.countSubarraysXorK(new int[] {7}, 7));
        assertEquals(0, SubarrayXorK.countSubarraysXorK(new int[] {7}, 6));
        assertEquals(6L, SubarrayXorK.countSubarraysXorK(new int[] {0, 0, 0}, 0));
    }

    @Test
    void nullChecksAndBadInputs() {
        assertThrows(NullPointerException.class, () -> SubarrayXorK.countSubarraysXorK(null, 0));
        assertThrows(NullPointerException.class, () -> SubarrayXorK.countWonderful(null));
        assertThrows(NullPointerException.class, () -> SubarrayXorK.longestEvenVowels(null));
        assertThrows(NullPointerException.class, () -> SubarrayXorK.maxXorQueries(null, 2));
        assertThrows(IllegalArgumentException.class, () -> SubarrayXorK.maxXorQueries(new int[] {1}, 0));
        assertThrows(IllegalArgumentException.class, () -> SubarrayXorK.maxXorQueries(new int[] {1}, 21));
        assertThrows(IllegalArgumentException.class, () -> SubarrayXorK.maxXorQueries(new int[] {4}, 2));
        assertThrows(IllegalArgumentException.class, () -> SubarrayXorK.maxXorQueries(new int[] {-1}, 2));
    }

    @Test
    void countMatchesDirectWalks() {
        Random rnd = new Random(3101);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(10);
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) arr[i] = rnd.nextInt(16);
            int k = rnd.nextInt(16);
            assertEquals(SubarrayXorKOracle.countSubarraysXorK(arr, k), SubarrayXorK.countSubarraysXorK(arr, k));
        }
    }

    @Test
    void wonderfulMatchesDirectCounts() {
        Random rnd = new Random(3102);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(12);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('a' + rnd.nextInt(5)));
            String word = sb.toString();
            assertEquals(SubarrayXorKOracle.countWonderful(word), SubarrayXorK.countWonderful(word));
        }
    }

    @Test
    void longestMatchesDirectChecks() {
        Random rnd = new Random(3103);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(12);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('a' + rnd.nextInt(8)));
            String s = sb.toString();
            assertEquals(SubarrayXorKOracle.longestEvenVowels(s), SubarrayXorK.longestEvenVowels(s));
        }
    }

    @Test
    void maxXorQueriesMatchBruteForce() {
        Random rnd = new Random(3104);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(8);
            int mb = 1 + rnd.nextInt(4);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = rnd.nextInt(1 << mb);
            Arrays.sort(nums);
            assertArrayEquals(SubarrayXorKOracle.maxXorQueries(nums, mb), SubarrayXorK.maxXorQueries(nums, mb));
        }
    }

    @Test
    void longCountsOnFullLengthInputs() {
        int n = 100000;
        int[] zeros = new int[n];
        assertEquals(5000050000L, SubarrayXorK.countSubarraysXorK(zeros, 0));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append('a');
        assertEquals(5000050000L, SubarrayXorK.countWonderful(sb.toString()));
        for (int len = 1; len <= 20; len++) {
            StringBuilder same = new StringBuilder();
            for (int i = 0; i < len; i++) same.append('c');
            assertEquals(SubarrayXorKOracle.countWonderful(same.toString()), SubarrayXorK.countWonderful(same.toString()));
        }
    }
}
