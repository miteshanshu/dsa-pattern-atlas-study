package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigInteger;
import java.util.*;
import org.junit.jupiter.api.Test;

class MagnitudeFrontiersTest {
    private long[] oracle(int[] a) {
        long[] out = new long[a.length];
        for (int i = 0; i < a.length; i++) out[i] = BigInteger.valueOf(a[i]).pow(2).longValueExact();
        Arrays.sort(out);
        return out;
    }

    @Test void exhaustiveSignsDuplicatesAndEveryMeetingPoint() {
        int[] alphabet = {-3, -1, 0, 1, 3};
        for (int n = 0; n <= 6; n++) {
            int limit = (int) Math.pow(alphabet.length, n);
            for (int mask = 0; mask < limit; mask++) {
                int[] a = new int[n]; int bits = mask;
                for (int i = 0; i < n; i++) { a[i] = alphabet[bits % alphabet.length]; bits /= alphabet.length; }
                Arrays.sort(a); int[] before = a.clone(); long[] expected = oracle(a);
                var ends = MagnitudeFrontiers.endpoints(a);
                var split = MagnitudeFrontiers.splitMerge(a);
                assertArrayEquals(expected, ends.values());
                assertArrayEquals(expected, split.values());
                assertArrayEquals(expected, MagnitudeFrontiers.squareThenSort(a));
                assertEquals(n, ends.work().writes()); assertEquals(n, ends.work().comparisons());
                assertEquals(n, split.work().writes());
                assertTrue(split.work().comparisons() <= Math.max(0, n - 1));
                assertArrayEquals(before, a);
            }
        }
    }

    @Test void fullIntRangeAndFreshOutputOwnership() {
        int[] a = {Integer.MIN_VALUE, -50000, -46341, -1, 0, 46340, 50000, Integer.MAX_VALUE};
        long[] expected = oracle(a);
        var result = MagnitudeFrontiers.endpoints(a);
        assertArrayEquals(expected, result.values());
        assertEquals(4611686018427387904L, result.values()[result.values().length - 1]);
        result.values()[0] = -9;
        assertArrayEquals(expected, MagnitudeFrontiers.endpoints(a).values());
        assertEquals(Integer.MIN_VALUE, a[0]);
        assertArrayEquals(new long[] {4, 9, 16}, MagnitudeFrontiers.squareThenSort(new int[] {3, -4, 2}));
    }

    @Test void closestMatchesDistanceThenValueRankingIncludingIntLimits() {
        Random random = new Random(658913);
        for (int t = 0; t < 2000; t++) {
            int[] a = new int[random.nextInt(15)];
            for (int i = 0; i < a.length; i++) a[i] = t % 2 == 0 ? random.nextInt(13) - 6 : random.nextInt();
            Arrays.sort(a); int[] before = a.clone(); int target = random.nextInt();
            Integer[] byDistance = Arrays.stream(a).boxed().toArray(Integer[]::new);
            Arrays.sort(byDistance, Comparator.comparingLong((Integer x) -> Math.abs((long) x - target)).thenComparingInt(x -> x));
            for (int k = 0; k <= a.length; k++) {
                int[] expected = new int[k];
                for (int i = 0; i < k; i++) expected[i] = byDistance[i];
                Arrays.sort(expected);
                assertArrayEquals(expected, MagnitudeFrontiers.closest(a, k, target));
            }
            assertArrayEquals(before, a);
        }
        assertArrayEquals(new int[] {1, 2, 3, 4}, MagnitudeFrontiers.closest(new int[] {1, 2, 3, 4, 5}, 4, 3));
        assertArrayEquals(new int[] {1, 1, 2, 3}, MagnitudeFrontiers.closest(new int[] {1, 1, 2, 3, 4, 5}, 4, -1));
    }

    @Test void explicitContractsRejectBadInputsWithoutMutation() {
        int[] unordered = {2, -1}; int[] before = unordered.clone();
        assertThrows(NullPointerException.class, () -> MagnitudeFrontiers.endpoints(null));
        assertThrows(NullPointerException.class, () -> MagnitudeFrontiers.splitMerge(null));
        assertThrows(NullPointerException.class, () -> MagnitudeFrontiers.squareThenSort(null));
        assertThrows(IllegalArgumentException.class, () -> MagnitudeFrontiers.endpoints(unordered));
        assertThrows(IllegalArgumentException.class, () -> MagnitudeFrontiers.splitMerge(unordered));
        assertThrows(IllegalArgumentException.class, () -> MagnitudeFrontiers.closest(unordered, 1, 0));
        assertThrows(IllegalArgumentException.class, () -> MagnitudeFrontiers.closest(new int[] {1}, -1, 0));
        assertThrows(IllegalArgumentException.class, () -> MagnitudeFrontiers.closest(new int[] {1}, 2, 0));
        assertArrayEquals(before, unordered);
        assertArrayEquals(new int[0], MagnitudeFrontiers.closest(new int[0], 0, 0));
    }
}
