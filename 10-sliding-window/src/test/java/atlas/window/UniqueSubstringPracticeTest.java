package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Random;
import atlas.window.practice.uniquesubstring.Unique3;
import atlas.window.practice.uniquesubstring.Nearby219;
import atlas.window.practice.uniquesubstring.Exact992;

class UniqueSubstringPracticeTest {
    private int unique(String s) {
        int best = 0;
        for (int i = 0; i < s.length(); i++) for (int e = i + 1; e <= s.length(); e++) {
            boolean ok = true;
            for (int a = i; a < e; a++) for (int b = a + 1; b < e; b++) if (s.charAt(a) == s.charAt(b)) ok = false;
            if (ok) best = Math.max(best, e - i);
        }
        return best;
    }
    private boolean nearby(int[] a, int k) {
        for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) if (a[i] == a[j] && j - i <= k) return true;
        return false;
    }
    private int exact(int[] a, int k) {
        int result = 0;
        for (int i = 0; i < a.length; i++) for (int e = i + 1; e <= a.length; e++) {
            int distinct = 0;
            for (int p = i; p < e; p++) {
                boolean first = true;
                for (int q = i; q < p; q++) if (a[q] == a[p]) first = false;
                if (first) distinct++;
            }
            if (distinct == k) result++;
        }
        return result;
    }
    @Test void allCurrentOfficialExamples() {
        Unique3 u = new Unique3();
        assertEquals(3, u.lengthOfLongestSubstring("abcabcbb"));
        assertEquals(1, u.lengthOfLongestSubstring("bbbbb"));
        assertEquals(3, u.lengthOfLongestSubstring("pwwkew"));
        Nearby219 n = new Nearby219();
        assertTrue(n.containsNearbyDuplicate(new int[]{1, 2, 3, 1}, 3));
        assertTrue(n.containsNearbyDuplicate(new int[]{1, 0, 1, 1}, 1));
        assertFalse(n.containsNearbyDuplicate(new int[]{1, 2, 3, 1, 2, 3}, 2));
        Exact992 e = new Exact992();
        assertEquals(7, e.subarraysWithKDistinct(new int[]{1, 2, 1, 2, 3}, 2));
        assertEquals(3, e.subarraysWithKDistinct(new int[]{1, 2, 1, 3, 4}, 3));
    }
    @Test void nativeAdaptersMatchIndependentPairAndDistinctReferences() {
        Unique3 u = new Unique3(); Nearby219 n = new Nearby219(); Exact992 e = new Exact992();
        Random random = new Random(219992);
        for (int t = 0; t < 2000; t++) {
            int size = 1 + random.nextInt(10); int[] a = new int[size]; StringBuilder s = new StringBuilder();
            for (int i = 0; i < size; i++) { a[i] = 1 + random.nextInt(size); s.append((char) ('a' + a[i] % 5)); }
            int[] before = a.clone(); int k = 1 + random.nextInt(size);
            assertEquals(unique(s.toString()), u.lengthOfLongestSubstring(s.toString()));
            assertEquals(nearby(a, k), n.containsNearbyDuplicate(a, k));
            assertEquals(exact(a, k), e.subarraysWithKDistinct(a, k));
            assertArrayEquals(before, a);
        }
    }
    @Test void constraintExtremesZeroDistanceAndFreshCalls() {
        Unique3 u = new Unique3(); assertEquals(0, u.lengthOfLongestSubstring(""));
        assertEquals(2, u.lengthOfLongestSubstring("abba")); assertEquals(1, u.lengthOfLongestSubstring(" "));
        assertEquals(1, u.lengthOfLongestSubstring("x".repeat(100_000)));
        Nearby219 n = new Nearby219(); assertFalse(n.containsNearbyDuplicate(new int[]{1, 1}, 0));
        assertTrue(n.containsNearbyDuplicate(new int[]{-1_000_000_000, 1_000_000_000, -1_000_000_000}, 2));
        int[] same = new int[20_000]; java.util.Arrays.fill(same, 1);
        Exact992 e = new Exact992(); assertEquals(200_010_000, e.subarraysWithKDistinct(same, 1));
        assertEquals(0, e.subarraysWithKDistinct(same, 2));
    }
}
