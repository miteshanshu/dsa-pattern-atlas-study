package atlas.hashing;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class WindowDistinctTest {
    private static void check(int[] a, int k) {
        int[] before = a.clone();
        int[] expected = WindowDistinct.byPairScan(a, k);
        assertArrayEquals(expected, WindowDistinct.byRebuiltSet(a, k));
        assertArrayEquals(expected, WindowDistinct.byFrequency(a, k));
        assertArrayEquals(expected, WindowDistinct.byOrderedFrequency(a, k));
        assertArrayEquals(before, a);
    }
    @Test void officialAndMultiplicity() {
        assertArrayEquals(new int[] {3, 2, 3, 2, 2, 1},
            WindowDistinct.byFrequency(new int[] {1, 2, 3, 2, 5, 2, 2, 2}, 3));
        assertArrayEquals(new int[] {3, 4, 4, 3},
            WindowDistinct.byFrequency(new int[] {1, 2, 1, 3, 4, 2, 3}, 4));
        check(new int[] {8, 8, 8}, 2);
        check(new int[] {1, 2, 1, 2}, 2);
        check(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE}, 2);
    }
    @Test void exhaustiveEveryWidth() {
        for (int n = 0; n <= 8; n++) {
            int possibilities = 1;
            for (int i = 0; i < n; i++) possibilities *= 3;
            for (int code = 0; code < possibilities; code++) {
                int value = code; int[] a = new int[n];
                for (int i = 0; i < n; i++) { a[i] = value % 3 - 1; value /= 3; }
                for (int k = 1; k <= n + 1; k++) check(a, k);
            }
        }
    }
    @Test void randomWideValues() {
        Random random = new Random(812);
        for (int t = 0; t < 1000; t++) {
            int[] a = new int[random.nextInt(35)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextBoolean() ? random.nextInt(9) : random.nextInt();
            check(a, 1 + random.nextInt(40));
        }
    }
    @Test void validationAndFreshResults() {
        assertThrows(NullPointerException.class, () -> WindowDistinct.byFrequency(null, 2));
        assertThrows(IllegalArgumentException.class, () -> WindowDistinct.byFrequency(new int[0], 0));
        assertThrows(IllegalArgumentException.class, () -> WindowDistinct.byPairScan(new int[0], -1));
        assertThrows(IllegalArgumentException.class, () -> WindowDistinct.byRebuiltSet(new int[0], 0));
        assertThrows(IllegalArgumentException.class, () -> WindowDistinct.byOrderedFrequency(new int[0], 0));
        assertArrayEquals(new int[0], WindowDistinct.byFrequency(new int[0], Integer.MAX_VALUE));
        int[] a = {5, 5, 6}; int[] first = WindowDistinct.byFrequency(a, 2); first[0] = 99;
        assertArrayEquals(new int[] {1, 2}, WindowDistinct.byFrequency(a, 2));
    }
    @Test void largeDomainsAndWindows() {
        int[] a = new int[200000]; Arrays.setAll(a, i -> i);
        int[] all = WindowDistinct.byFrequency(a, 100000);
        assertEquals(100001, all.length);
        assertTrue(Arrays.stream(all).allMatch(x -> x == 100000));
        Arrays.fill(a, -7);
        assertTrue(Arrays.stream(WindowDistinct.byFrequency(a, 100000)).allMatch(x -> x == 1));
        assertArrayEquals(new int[0], WindowDistinct.byFrequency(a, Integer.MAX_VALUE));
    }
}
