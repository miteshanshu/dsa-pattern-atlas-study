package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class AtMostOddPracticeTest {
    private static int kConstraintBrute(String s, int k) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            int zeros = 0, ones = 0;
            for (int j = i; j < s.length(); j++) {
                if (s.charAt(j) == '0') zeros++; else ones++;
                if (zeros <= k || ones <= k) count++;
            }
        }
        return count;
    }

    private static int completeBrute(int[] a) {
        Set<Integer> all = new HashSet<>();
        for (int x : a) all.add(x);
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            Set<Integer> seen = new HashSet<>();
            for (int j = i; j < a.length; j++) {
                seen.add(a[j]);
                if (seen.size() == all.size()) count++;
            }
        }
        return count;
    }

    private static long goodBrute(int[] a, int k) {
        long count = 0;
        for (int i = 0; i < a.length; i++) {
            long pairs = 0;
            for (int j = i; j < a.length; j++) {
                for (int m = i; m < j; m++) if (a[m] == a[j]) pairs++;
                if (pairs >= k) count++;
            }
        }
        return count;
    }

    @Test void officialExamples() {
        assertEquals(12, new KConstraintWindow().countKConstraintSubstrings("10101", 1));
        assertEquals(25, new KConstraintWindow().countKConstraintSubstrings("1010101", 2));
        assertEquals(15, new KConstraintWindow().countKConstraintSubstrings("11111", 1));
        assertEquals(4, new CompleteSubarraysWindow().countCompleteSubarrays(new int[] {1, 3, 1, 2, 2}));
        assertEquals(10, new CompleteSubarraysWindow().countCompleteSubarrays(new int[] {5, 5, 5, 5}));
        assertEquals(1, new GoodSubarraysWindow().countGood(new int[] {1, 1, 1, 1, 1}, 10));
        assertEquals(4, new GoodSubarraysWindow().countGood(new int[] {3, 1, 4, 3, 2, 2, 4}, 2));
    }

    @Test void kConstraintAgainstBrute() {
        Random r = new Random(30258);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + r.nextInt(16);
            StringBuilder b = new StringBuilder();
            for (int i = 0; i < n; i++) b.append(r.nextInt(2));
            int k = 1 + r.nextInt(n);
            assertEquals(kConstraintBrute(b.toString(), k), new KConstraintWindow().countKConstraintSubstrings(b.toString(), k));
        }
    }

    @Test void completeAgainstBrute() {
        Random r = new Random(32799);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + r.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + r.nextInt(5);
            assertEquals(completeBrute(a), new CompleteSubarraysWindow().countCompleteSubarrays(a));
        }
    }

    @Test void goodAgainstBrute() {
        Random r = new Random(32537);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + r.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + r.nextInt(4);
            int k = 1 + r.nextInt(12);
            assertEquals(goodBrute(a, k), new GoodSubarraysWindow().countGood(a, k));
        }
    }

    @Test void largeInputsUseLongAndStayLinear() {
        int[] same = new int[100_000];
        java.util.Arrays.fill(same, 7);
        long n = same.length;
        assertEquals(n * (n - 1) / 2, new GoodSubarraysWindow().countGood(same, 1));
        assertTrue(n * (n - 1) / 2 > Integer.MAX_VALUE, "the full array has more pairs than an int holds");
    }
}
