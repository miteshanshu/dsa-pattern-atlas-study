package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class AtMostDifferencePracticeTest {
    private static boolean vowel(char c) {
        return "aeiou".indexOf(c) >= 0;
    }

    private static int vowelBrute(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            boolean[] seen = new boolean[26];
            int distinct = 0;
            for (int j = i; j < s.length() && vowel(s.charAt(j)); j++) {
                if (!seen[s.charAt(j) - 'a']) { seen[s.charAt(j) - 'a'] = true; distinct++; }
                if (distinct == 5) count++;
            }
        }
        return count;
    }

    private static int boundedBrute(int[] a, int lo, int hi) {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            int max = Integer.MIN_VALUE;
            for (int j = i; j < a.length; j++) {
                max = Math.max(max, a[j]);
                if (max >= lo && max <= hi) count++;
            }
        }
        return count;
    }

    private static long vowelConsonantBrute(String s, int k) {
        long count = 0;
        for (int i = 0; i < s.length(); i++) {
            boolean[] seen = new boolean[26];
            int distinct = 0, consonants = 0;
            for (int j = i; j < s.length(); j++) {
                char c = s.charAt(j);
                if (vowel(c)) { if (!seen[c - 'a']) { seen[c - 'a'] = true; distinct++; } } else consonants++;
                if (distinct == 5 && consonants == k) count++;
            }
        }
        return count;
    }

    private static String randomWord(Random r, int n, String alphabet) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < n; i++) b.append(alphabet.charAt(r.nextInt(alphabet.length())));
        return b.toString();
    }

    @Test void officialExamples() {
        assertEquals(2, new VowelSubstringsWindow().countVowelSubstrings("aeiouu"));
        assertEquals(0, new VowelSubstringsWindow().countVowelSubstrings("unicornarihan"));
        assertEquals(7, new VowelSubstringsWindow().countVowelSubstrings("cuaieuouac"));
        assertEquals(3, new BoundedMaximumWindow().numSubarrayBoundedMax(new int[] {2, 1, 4, 3}, 2, 3));
        assertEquals(7, new BoundedMaximumWindow().numSubarrayBoundedMax(new int[] {2, 9, 2, 5, 6}, 2, 8));
        assertEquals(0, new VowelConsonantWindow().countOfSubstrings("aeioqq", 1));
        assertEquals(1, new VowelConsonantWindow().countOfSubstrings("aeiou", 0));
        assertEquals(3, new VowelConsonantWindow().countOfSubstrings("ieaouqqieaouqq", 1));
    }

    @Test void vowelSubstringsAgainstBrute() {
        Random r = new Random(32062);
        for (int round = 0; round < 2000; round++) {
            String s = randomWord(r, 1 + r.nextInt(30), r.nextBoolean() ? "aeioub" : "aeiou");
            assertEquals(vowelBrute(s), new VowelSubstringsWindow().countVowelSubstrings(s));
        }
    }

    @Test void boundedMaximumAgainstBrute() {
        Random r = new Random(30795);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + r.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(8);
            int lo = r.nextInt(8), hi = lo + r.nextInt(8 - lo);
            assertEquals(boundedBrute(a, lo, hi), new BoundedMaximumWindow().numSubarrayBoundedMax(a, lo, hi));
        }
    }

    @Test void vowelConsonantAgainstBrute() {
        Random r = new Random(33306);
        for (int round = 0; round < 2000; round++) {
            String s = randomWord(r, 5 + r.nextInt(26), r.nextInt(3) == 0 ? "aeioubc" : "aeioub");
            int k = r.nextInt(s.length() - 4);
            assertEquals(vowelConsonantBrute(s, k), new VowelConsonantWindow().countOfSubstrings(s, k));
        }
    }

    @Test void largeInputsUseLongAndStayLinear() {
        int n = 200_000;
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < n / 5; i++) b.append("aeiou");
        long m = n;
        long expected = (m - 4) * (m - 3) / 2;
        assertEquals(expected, new VowelConsonantWindow().countOfSubstrings(b.toString(), 0));
        assertTrue(expected > Integer.MAX_VALUE, "the count is larger than an int holds");
    }
}
