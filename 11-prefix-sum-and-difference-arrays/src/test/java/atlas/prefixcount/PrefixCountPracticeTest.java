package atlas.prefixcount;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefixCountPracticeTest {
    private static String randomString(Random rnd, int n, String alphabet) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(alphabet.charAt(rnd.nextInt(alphabet.length())));
        return sb.toString();
    }

    private static int brutePlates(String s, int l, int r) {
        int count = 0;
        for (int i = l; i <= r; i++) {
            if (s.charAt(i) != '*') continue;
            boolean left = false, right = false;
            for (int j = l; j < i; j++) left |= s.charAt(j) == '|';
            for (int j = i + 1; j <= r; j++) right |= s.charAt(j) == '|';
            if (left && right) count++;
        }
        return count;
    }

    /** Tries every palindrome over a..d of the same length and keeps the fewest replacements any of them needs. */
    private static boolean bruteCanMake(String sub, int k) {
        int n = sub.length(), half = n / 2;
        int[] have = new int[4];
        for (char ch : sub.toCharArray()) have[ch - 'a']++;
        int combos = 1;
        for (int i = 0; i < half; i++) combos *= 4;
        for (int code = 0; code < combos; code++) {
            for (int mid = 0; mid < (n % 2 == 1 ? 4 : 1); mid++) {
                int[] want = new int[4];
                int rest = code;
                for (int i = 0; i < half; i++) {
                    want[rest % 4] += 2;
                    rest /= 4;
                }
                if (n % 2 == 1) want[mid]++;
                int overlap = 0;
                for (int c = 0; c < 4; c++) overlap += Math.min(have[c], want[c]);
                if (n - overlap <= k) return true;
            }
        }
        return false;
    }

    private static int smallestFrequency(String w) {
        char min = 'z';
        for (char ch : w.toCharArray()) if (ch < min) min = ch;
        int f = 0;
        for (char ch : w.toCharArray()) if (ch == min) f++;
        return f;
    }

    @Test
    void platesBetweenCandlesMatchesBruteAndOfficialExamples() {
        PlatesBetweenCandles solver = new PlatesBetweenCandles();
        assertArrayEquals(new int[] {2, 3}, solver.platesBetweenCandles("**|**|***|", new int[][] {{2, 5}, {5, 9}}));
        assertArrayEquals(new int[] {9, 0, 0, 0, 0}, solver.platesBetweenCandles(
                "***|**|*****|**||**|*", new int[][] {{1, 17}, {4, 5}, {14, 17}, {5, 11}, {15, 16}}));
        Random rnd = new Random(3604);
        for (int t = 0; t < 1000; t++) {
            String s = randomString(rnd, 3 + rnd.nextInt(18), "*|");
            int[][] queries = new int[8][];
            for (int q = 0; q < 8; q++) {
                int l = rnd.nextInt(s.length());
                queries[q] = new int[] {l, l + rnd.nextInt(s.length() - l)};
            }
            int[] got = solver.platesBetweenCandles(s, queries);
            for (int q = 0; q < 8; q++) assertEquals(brutePlates(s, queries[q][0], queries[q][1]), got[q]);
        }
    }

    @Test
    void canMakePalindromeMatchesBruteAndOfficialExamples() {
        CanMakePalindrome solver = new CanMakePalindrome();
        assertEquals(List.of(true, false, false, true, true), solver.canMakePaliQueries(
                "abcda", new int[][] {{3, 3, 0}, {1, 2, 0}, {0, 3, 1}, {0, 3, 2}, {0, 4, 1}}));
        assertEquals(List.of(false, true), solver.canMakePaliQueries("lyb", new int[][] {{0, 1, 0}, {2, 2, 1}}));
        Random rnd = new Random(3605);
        for (int t = 0; t < 1000; t++) {
            String s = randomString(rnd, 1 + rnd.nextInt(8), "abcd");
            int[][] queries = new int[6][];
            for (int q = 0; q < 6; q++) {
                int l = rnd.nextInt(s.length());
                queries[q] = new int[] {l, l + rnd.nextInt(s.length() - l), rnd.nextInt(4)};
            }
            List<Boolean> got = solver.canMakePaliQueries(s, queries);
            List<Boolean> want = new ArrayList<>();
            for (int[] q : queries) {
                // Independent check: try every palindrome of that length, no odd-letter rule involved.
                want.add(bruteCanMake(s.substring(q[0], q[1] + 1), q[2]));
            }
            assertEquals(want, got);
        }
    }

    @Test
    void compareFrequenciesMatchesBruteAndOfficialExamples() {
        CompareFrequencies solver = new CompareFrequencies();
        assertArrayEquals(new int[] {1}, solver.numSmallerByFrequency(new String[] {"cbd"}, new String[] {"zaaaz"}));
        assertArrayEquals(new int[] {1, 2}, solver.numSmallerByFrequency(
                new String[] {"bbb", "cc"}, new String[] {"a", "aa", "aaa", "aaaa"}));
        Random rnd = new Random(3606);
        for (int t = 0; t < 1000; t++) {
            String[] queries = new String[1 + rnd.nextInt(6)], words = new String[1 + rnd.nextInt(6)];
            for (int i = 0; i < queries.length; i++) queries[i] = randomString(rnd, 1 + rnd.nextInt(10), "abc");
            for (int i = 0; i < words.length; i++) words[i] = randomString(rnd, 1 + rnd.nextInt(10), "abc");
            int[] got = solver.numSmallerByFrequency(queries, words);
            for (int i = 0; i < queries.length; i++) {
                int want = 0;
                for (String w : words) if (smallestFrequency(queries[i]) < smallestFrequency(w)) want++;
                assertEquals(want, got[i]);
            }
        }
    }

    @Test
    void nativesHandleFullLimitInputs() {
        Random rnd = new Random(3607);
        int n = 100000;
        String candles = randomString(rnd, n, "*|");
        int[][] queries = new int[n][];
        for (int q = 0; q < n; q++) {
            int l = rnd.nextInt(n);
            queries[q] = new int[] {l, l + rnd.nextInt(n - l)};
        }
        int[] plates = new PlatesBetweenCandles().platesBetweenCandles(candles, queries);
        assertEquals(n, plates.length);
        String letters = randomString(rnd, n, "abcdefghijklmnopqrstuvwxyz");
        int[][] pal = new int[n][];
        for (int q = 0; q < n; q++) {
            int l = rnd.nextInt(n);
            pal[q] = new int[] {l, l + rnd.nextInt(n - l), rnd.nextInt(n + 1)};
        }
        assertEquals(n, new CanMakePalindrome().canMakePaliQueries(letters, pal).size());
        String[] qs = new String[2000], ws = new String[2000];
        for (int i = 0; i < 2000; i++) {
            qs[i] = randomString(rnd, 10, "ab");
            ws[i] = randomString(rnd, 10, "ab");
        }
        int[] counts = new CompareFrequencies().numSmallerByFrequency(qs, ws);
        for (int c : counts) assertTrue(0 <= c && c <= 2000);
    }
}
