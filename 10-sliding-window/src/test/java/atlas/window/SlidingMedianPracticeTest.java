package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SlidingMedianPracticeTest {
    private static long[] xSumBrute(int[] nums, int k, int x) {
        long[] out = new long[nums.length - k + 1];
        for (int s = 0; s < out.length; s++) {
            Map<Integer, Integer> count = new HashMap<>();
            for (int i = s; i < s + k; i++) count.merge(nums[i], 1, Integer::sum);
            List<long[]> list = new ArrayList<>();
            for (Map.Entry<Integer, Integer> e : count.entrySet()) list.add(new long[] {e.getValue(), e.getKey()});
            list.sort((p, q) -> p[0] != q[0] ? Long.compare(q[0], p[0]) : Long.compare(q[1], p[1]));
            long sum = 0;
            for (int i = 0; i < Math.min(x, list.size()); i++) sum += list.get(i)[0] * list.get(i)[1];
            out[s] = sum;
        }
        return out;
    }

    private static int mkBrute(List<Integer> stream, int m, int k) {
        if (stream.size() < m) return -1;
        List<Integer> last = new ArrayList<>(stream.subList(stream.size() - m, stream.size()));
        Collections.sort(last);
        long sum = 0;
        for (int i = k; i < m - k; i++) sum += last.get(i);
        return (int) (sum / (m - 2 * k));
    }

    @Test void officialExamples() {
        assertArrayEquals(new int[] {6, 10, 12}, new XSumWindow().findXSum(new int[] {1, 1, 2, 2, 3, 4, 2, 3}, 6, 2));
        assertArrayEquals(new int[] {11, 15, 15, 15, 12}, new XSumWindow().findXSum(new int[] {3, 8, 7, 8, 7, 5}, 2, 2));
        assertArrayEquals(new long[] {6, 10, 12}, new XSumLargeWindow().findXSum(new int[] {1, 1, 2, 2, 3, 4, 2, 3}, 6, 2));
        assertArrayEquals(new long[] {11, 15, 15, 15, 12}, new XSumLargeWindow().findXSum(new int[] {3, 8, 7, 8, 7, 5}, 2, 2));
        MKAverageWindow mk = new MKAverageWindow(3, 1);
        mk.addElement(3);
        mk.addElement(1);
        assertEquals(-1, mk.calculateMKAverage());
        mk.addElement(10);
        assertEquals(3, mk.calculateMKAverage());
        mk.addElement(5);
        mk.addElement(5);
        mk.addElement(5);
        assertEquals(5, mk.calculateMKAverage());
    }

    @Test void xSumAgainstBrute() {
        Random r = new Random(33318);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + r.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + r.nextInt(6);
            int k = 1 + r.nextInt(n), x = 1 + r.nextInt(k);
            long[] expected = xSumBrute(a, k, x);
            int[] small = new XSumWindow().findXSum(a, k, x);
            for (int i = 0; i < expected.length; i++) assertEquals(expected[i], small[i]);
        }
    }

    @Test void xSumLargeAgainstBrute() {
        Random r = new Random(33321);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + r.nextInt(16);
            int[] a = new int[n];
            int span = r.nextBoolean() ? 4 : 1_000_000_000;
            for (int i = 0; i < n; i++) a[i] = 1 + r.nextInt(span);
            int k = 1 + r.nextInt(n), x = 1 + r.nextInt(k);
            assertArrayEquals(xSumBrute(a, k, x), new XSumLargeWindow().findXSum(a, k, x));
        }
    }

    @Test void mkAverageAgainstBrute() {
        Random r = new Random(31825);
        for (int round = 0; round < 1500; round++) {
            int m = 3 + r.nextInt(8);
            int k = 1 + r.nextInt((m - 1) / 2);
            MKAverageWindow mk = new MKAverageWindow(m, k);
            List<Integer> stream = new ArrayList<>();
            for (int step = 0; step < 25; step++) {
                int v = 1 + r.nextInt(r.nextBoolean() ? 4 : 100_000);
                mk.addElement(v);
                stream.add(v);
                assertEquals(mkBrute(stream, m, k), mk.calculateMKAverage());
            }
        }
    }

    @Test void largeInputsUseLongAndStayFast() {
        int[] a = new int[100_000];
        java.util.Arrays.fill(a, 1_000_000_000);
        long[] out = new XSumLargeWindow().findXSum(a, 100_000, 1);
        assertEquals(1, out.length);
        assertEquals(100_000L * 1_000_000_000L, out[0]);
        assertTrue(out[0] > Integer.MAX_VALUE, "the sum is larger than an int holds");
        MKAverageWindow mk = new MKAverageWindow(100_000, 1);
        for (int i = 0; i < 100_000; i++) mk.addElement(i % 7 + 1);
        assertEquals(mkBrute(java.util.stream.IntStream.range(0, 100_000).map(i -> i % 7 + 1).boxed().toList(), 100_000, 1), mk.calculateMKAverage());
    }
}
