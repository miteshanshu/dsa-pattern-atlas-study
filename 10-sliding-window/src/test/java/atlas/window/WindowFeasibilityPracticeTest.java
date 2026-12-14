package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class WindowFeasibilityPracticeTest {
    private static int equalBrute(String s, String t, int maxCost) {
        int best = 0;
        for (int a = 0; a < s.length(); a++) {
            int sum = 0;
            for (int b = a; b < s.length(); b++) {
                sum += Math.abs(s.charAt(b) - t.charAt(b));
                if (sum <= maxCost) best = Math.max(best, b - a + 1);
            }
        }
        return best;
    }

    private static int frequencyBrute(int[] nums, int k) {
        int best = 0;
        for (int target : nums) {
            List<Integer> costs = new ArrayList<>();
            for (int v : nums) if (v <= target) costs.add(target - v);
            Collections.sort(costs);
            long spent = 0;
            int count = 0;
            for (int c : costs) {
                if (spent + c > k) break;
                spent += c;
                count++;
            }
            best = Math.max(best, count);
        }
        return best;
    }

    private static long bestMin;

    private static void spread(int[] st, int r, int left, int from) {
        int n = st.length;
        if (left == 0) {
            long lowest = Long.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                long p = 0;
                for (int j = Math.max(0, i - r); j <= Math.min(n - 1, i + r); j++) p += st[j];
                lowest = Math.min(lowest, p);
            }
            bestMin = Math.max(bestMin, lowest);
            return;
        }
        for (int c = from; c < n; c++) {
            st[c]++;
            spread(st, r, left - 1, c);
            st[c]--;
        }
    }

    private static long powerBrute(int[] stations, int r, int k) {
        bestMin = Long.MIN_VALUE;
        spread(stations.clone(), r, k, 0);
        return bestMin;
    }

    @Test void officialExamples() {
        assertEquals(3, new EqualSubstringsBudget().equalSubstring("abcd", "bcdf", 3));
        assertEquals(1, new EqualSubstringsBudget().equalSubstring("abcd", "cdef", 3));
        assertEquals(1, new EqualSubstringsBudget().equalSubstring("abcd", "acde", 0));
        assertEquals(3, new MostFrequentWindow().maxFrequency(new int[] {1, 2, 4}, 5));
        assertEquals(2, new MostFrequentWindow().maxFrequency(new int[] {1, 4, 8, 13}, 5));
        assertEquals(1, new MostFrequentWindow().maxFrequency(new int[] {3, 9, 6}, 2));
        assertEquals(5, new PoweredCityWindow().maxPower(new int[] {1, 2, 4, 5, 0}, 1, 2));
        assertEquals(4, new PoweredCityWindow().maxPower(new int[] {4, 4, 4, 4}, 0, 3));
    }

    @Test void equalSubstringsAgainstBrute() {
        Random r = new Random(31208);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + r.nextInt(14);
            int letters = r.nextBoolean() ? 3 : 26;
            StringBuilder s = new StringBuilder(), t = new StringBuilder();
            for (int i = 0; i < n; i++) { s.append((char) ('a' + r.nextInt(letters))); t.append((char) ('a' + r.nextInt(letters))); }
            int maxCost = r.nextInt(40);
            assertEquals(equalBrute(s.toString(), t.toString(), maxCost), new EqualSubstringsBudget().equalSubstring(s.toString(), t.toString(), maxCost));
        }
    }

    @Test void mostFrequentAgainstBrute() {
        Random r = new Random(31838);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + r.nextInt(12);
            int span = r.nextBoolean() ? 4 : 30;
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + r.nextInt(span);
            int k = 1 + r.nextInt(40);
            int[] copy = a.clone();
            assertEquals(frequencyBrute(a, k), new MostFrequentWindow().maxFrequency(a, k));
            assertArrayEquals(copy, a, "the input must stay unsorted");
        }
    }

    @Test void poweredCityAgainstBrute() {
        Random r = new Random(32528);
        for (int round = 0; round < 1500; round++) {
            int n = 1 + r.nextInt(6);
            int[] st = new int[n];
            for (int i = 0; i < n; i++) st[i] = r.nextInt(5);
            int range = r.nextInt(n);
            int k = r.nextInt(7);
            assertEquals(powerBrute(st, range, k), new PoweredCityWindow().maxPower(st, range, k));
        }
    }

    @Test void largeInputsUseLongAndStayFast() {
        int[] stations = new int[100_000];
        java.util.Arrays.fill(stations, 100_000);
        assertEquals(110_000L, new PoweredCityWindow().maxPower(stations, 0, 1_000_000_000));
        assertEquals(11_000_000_000L, new PoweredCityWindow().maxPower(stations, 99_999, 1_000_000_000));
        char[] a = new char[100_000], z = new char[100_000];
        java.util.Arrays.fill(a, 'a');
        java.util.Arrays.fill(z, 'z');
        assertEquals(40_000, new EqualSubstringsBudget().equalSubstring(new String(a), new String(z), 1_000_000));
        int[] same = new int[100_000];
        java.util.Arrays.fill(same, 100_000);
        assertEquals(100_000, new MostFrequentWindow().maxFrequency(same, 1));
    }
}
