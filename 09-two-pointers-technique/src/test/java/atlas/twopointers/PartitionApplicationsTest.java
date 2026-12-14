package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import atlas.twopointers.adapters.BinaryParity905;
import atlas.twopointers.adapters.HoareSelection215;
import atlas.twopointers.adapters.PositivePrefix41;
import java.util.*;
import org.junit.jupiter.api.Test;

class PartitionApplicationsTest {
    @Test void officialExamplesAndOrdinaryInstanceMethods() {
        var parity = new BinaryParity905(); int[] a = {3, 1, 2, 4}; assertSame(a, parity.sortArrayByParity(a));
        checkParity(a); assertArrayEquals(new int[]{0}, parity.sortArrayByParity(new int[]{0}));
        var select = new HoareSelection215();
        assertEquals(5, select.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
        assertEquals(4, select.findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
        var missing = new PositivePrefix41();
        assertEquals(3, missing.firstMissingPositive(new int[]{1, 2, 0}));
        assertEquals(2, missing.firstMissingPositive(new int[]{3, 4, -1, 1}));
        assertEquals(1, missing.firstMissingPositive(new int[]{7, 8, 9, 11, 12}));
    }

    @Test void exhaustiveMissingPositiveWithIndependentSetAndIntegerExtremes() {
        int[] domain = {Integer.MIN_VALUE, -1, 0, 1, 2, 3, Integer.MAX_VALUE};
        for (int n = 0, count = 1; n <= 6; n++, count *= domain.length) for (int code = 0; code < count; code++) {
            int[] a = new int[n]; int bits = code; Set<Integer> set = new HashSet<>();
            for (int i = 0; i < n; i++, bits /= domain.length) { a[i] = domain[bits % domain.length]; set.add(a[i]); }
            int expected = 1; while (set.contains(expected)) expected++;
            assertEquals(expected, new PositivePrefix41().firstMissingPositive(a));
        }
    }

    @Test void seededApplicationsAndAllRanks() {
        Random random = new Random(21541905);
        for (int trial = 0; trial < 3000; trial++) {
            int[] original = random.ints(1 + random.nextInt(50), -10000, 10001).toArray();
            int[] sorted = original.clone(); Arrays.sort(sorted);
            for (int k = 1; k <= original.length; k++) {
                int[] a = original.clone();
                assertEquals(sorted[sorted.length - k], new HoareSelection215().findKthLargest(a, k));
                PartitionContractsTest.preserve(original, a, 0, a.length);
            }
            int[] parity = original.clone(); new BinaryParity905().sortArrayByParity(parity);
            checkParity(parity); PartitionContractsTest.preserve(original, parity, 0, parity.length);
        }
    }

    @Test void positivePrefixMarkingLargeDomainsAndDuplicates() {
        int[] a = new int[100000]; for (int i = 0; i < a.length; i++) a[i] = i + 1;
        assertEquals(100001, new PositivePrefix41().firstMissingPositive(a));
        Arrays.fill(a, 1); assertEquals(2, new PositivePrefix41().firstMissingPositive(a));
        assertEquals(1, new PositivePrefix41().firstMissingPositive(new int[]{Integer.MIN_VALUE, 0, -3}));
        assertEquals(2, new PositivePrefix41().firstMissingPositive(new int[]{Integer.MAX_VALUE, 1, 1}));
    }

    private static void checkParity(int[] a) {
        boolean sawOdd = false;
        for (int x : a) {
            if ((x & 1) != 0) sawOdd = true;
            else assertFalse(sawOdd);
        }
    }
}
