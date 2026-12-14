package atlas.xorequalsk;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class XorEqualsKPracticeTest {
    @Test
    void officialExamples() {
        assertEquals(4, new WonderfulSubstrings().wonderfulSubstrings("aba"));
        assertEquals(9, new WonderfulSubstrings().wonderfulSubstrings("aabb"));
        assertEquals(2, new WonderfulSubstrings().wonderfulSubstrings("he"));
        assertEquals(13, new EvenVowelSubstring().findTheLongestSubstring("eleetminicoworoep"));
        assertEquals(5, new EvenVowelSubstring().findTheLongestSubstring("leetcodeisgreat"));
        assertEquals(6, new EvenVowelSubstring().findTheLongestSubstring("bcbcbc"));
        assertArrayEquals(new int[] {0, 3, 2, 3}, new MaxXorQueries().getMaximumXor(new int[] {0, 1, 1, 3}, 2));
        assertArrayEquals(new int[] {5, 2, 6, 5}, new MaxXorQueries().getMaximumXor(new int[] {2, 3, 4, 7}, 3));
        assertArrayEquals(new int[] {4, 3, 6, 4, 6, 7}, new MaxXorQueries().getMaximumXor(new int[] {0, 1, 2, 2, 5, 7}, 3));
    }

    @Test
    void wonderfulMatchTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(3105);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(12);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('a' + rnd.nextInt(6)));
            String word = sb.toString();
            long want = SubarrayXorKOracle.countWonderful(word);
            assertEquals(want, SubarrayXorK.countWonderful(word));
            assertEquals(want, new WonderfulSubstrings().wonderfulSubstrings(word));
        }
        StringBuilder big = new StringBuilder();
        Random rnd2 = new Random(31051);
        for (int i = 0; i < 100000; i++) big.append((char) ('a' + rnd2.nextInt(10)));
        assertEquals(SubarrayXorK.countWonderful(big.toString()), new WonderfulSubstrings().wonderfulSubstrings(big.toString()));
    }

    @Test
    void longestMatchTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(3106);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(12);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('a' + rnd.nextInt(8)));
            String s = sb.toString();
            int want = SubarrayXorKOracle.longestEvenVowels(s);
            assertEquals(want, SubarrayXorK.longestEvenVowels(s));
            assertEquals(want, new EvenVowelSubstring().findTheLongestSubstring(s));
        }
        StringBuilder big = new StringBuilder();
        Random rnd2 = new Random(31061);
        for (int i = 0; i < 500000; i++) big.append((char) ('a' + rnd2.nextInt(26)));
        assertEquals(SubarrayXorK.longestEvenVowels(big.toString()), new EvenVowelSubstring().findTheLongestSubstring(big.toString()));
    }

    @Test
    void maxXorMatchTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(3107);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(8);
            int mb = 1 + rnd.nextInt(4);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = rnd.nextInt(1 << mb);
            Arrays.sort(nums);
            int[] want = SubarrayXorKOracle.maxXorQueries(nums, mb);
            assertArrayEquals(want, SubarrayXorK.maxXorQueries(nums, mb));
            assertArrayEquals(want, new MaxXorQueries().getMaximumXor(nums, mb));
        }
        int n = 100000;
        int[] big = new int[n];
        Random rnd2 = new Random(31071);
        for (int i = 0; i < n; i++) big[i] = rnd2.nextInt(1 << 20);
        Arrays.sort(big);
        assertArrayEquals(SubarrayXorK.maxXorQueries(big, 20), new MaxXorQueries().getMaximumXor(big, 20));
    }
}
