package atlas.searching;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTest {
    @Test void exhaustiveSortedArraysMatchScanAndTraceInvariant() {
        int cases = 0;
        for (int n = 0; n <= 8; n++) {
            int limit = (int) Math.pow(3, n);
            for (int mask = 0; mask < limit; mask++) {
                int[] a = new int[n]; int code = mask;
                for (int i = 0; i < n; i++) { a[i] = code % 3 - 1; code /= 3; }
                Arrays.sort(a); int[] before = a.clone();
                for (int target = -2; target <= 2; target++) {
                    boolean exists = false;
                    for (int value : a) if (value == target) exists = true;
                    int answer = BinarySearch.anyIndex(a, target);
                    assertEquals(exists, answer >= 0);
                    if (answer >= 0) assertEquals(target, a[answer]);
                    assertEquals(answer, BinarySearch.checkedIndex(a, target));
                    var trace = BinarySearch.inspect(a, target);
                    assertEquals(answer, trace.index());
                    int low = 0, high = n - 1;
                    for (var p : trace.probes()) {
                        assertEquals(low, p.low()); assertEquals(high, p.high());
                        assertEquals(low + (high - low) / 2, p.middle());
                        assertEquals(a[p.middle()], p.value());
                        if (p.value() < target) low = p.middle() + 1;
                        else if (p.value() > target) high = p.middle() - 1;
                    }
                    if (answer < 0) assertTrue(low > high);
                    assertTrue(trace.probes().size() <= (n == 0 ? 0 : 32 - Integer.numberOfLeadingZeros(n)));
                }
                assertArrayEquals(before, a); cases++;
            }
        }
        assertEquals(9841, cases);
    }

    @Test void actualTraceAndDuplicateContract() {
        int[] a = {-7, -2, 0, 4, 4, 9, 15};
        assertEquals(new BinarySearch.SearchTrace(5, List.of(
            new BinarySearch.Probe(0, 6, 3, 4), new BinarySearch.Probe(4, 6, 5, 9))),
            BinarySearch.inspect(a, 9));
        assertEquals(3, BinarySearch.anyIndex(a, 4));
        assertEquals(-1, BinarySearch.anyIndex(a, 3));
        assertEquals(1, BinarySearch.anyIndex(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, Integer.MAX_VALUE));
        assertEquals(0, BinarySearch.anyIndex(new int[]{Integer.MIN_VALUE}, Integer.MIN_VALUE));
    }

    @Test void validationAndOwnership() {
        assertThrows(NullPointerException.class, () -> BinarySearch.anyIndex(null, 0));
        assertThrows(NullPointerException.class, () -> BinarySearch.checkedIndex(null, 0));
        assertThrows(NullPointerException.class, () -> BinarySearch.inspect(null, 0));
        assertThrows(IllegalArgumentException.class, () -> BinarySearch.checkedIndex(new int[]{2,1}, 1));
        assertEquals(-1, BinarySearch.checkedIndex(new int[0], 0));
        var mutable = new ArrayList<BinarySearch.Probe>();
        var snapshot = new BinarySearch.SearchTrace(-1, mutable); mutable.add(new BinarySearch.Probe(0,0,0,1));
        assertTrue(snapshot.probes().isEmpty());
        assertThrows(UnsupportedOperationException.class, () -> snapshot.probes().clear());
        int[] a = {1,2,3}; var trace = BinarySearch.inspect(a, 2); a[1] = 100;
        assertEquals(2, trace.probes().get(0).value());
    }

    @Test void virtualNumberSearchAndProbeLimits() {
        for (int n = 1; n <= 128; n++) for (int pick = 1; pick <= n; pick++) {
            final int chosen = pick, max = n; AtomicInteger calls = new AtomicInteger();
            assertEquals(pick, BinarySearch.guessNumber(n, guess -> {
                assertTrue(guess >= 1 && guess <= max); calls.incrementAndGet();
                return Integer.compare(chosen, guess);
            }));
            assertTrue(calls.get() <= 32 - Integer.numberOfLeadingZeros(n));
        }
        for (int pick : new int[]{1, 2, 1_073_741_824, Integer.MAX_VALUE - 1, Integer.MAX_VALUE}) {
            AtomicInteger calls = new AtomicInteger();
            assertEquals(pick, BinarySearch.guessNumber(Integer.MAX_VALUE, guess -> {
                calls.incrementAndGet(); return Integer.compare(pick, guess);
            }));
            assertTrue(calls.get() <= 31);
        }
    }

    @Test void oracleFailureIsDetectedWhereObservable() {
        assertThrows(NullPointerException.class, () -> BinarySearch.guessNumber(1, null));
        assertThrows(IllegalArgumentException.class, () -> BinarySearch.guessNumber(0, x -> 0));
        assertThrows(IllegalArgumentException.class, () -> BinarySearch.guessNumber(1, x -> 2));
        assertThrows(IllegalArgumentException.class, () -> BinarySearch.guessNumber(Integer.MAX_VALUE, x -> 1));
        assertThrows(IllegalArgumentException.class, () -> BinarySearch.guessNumber(Integer.MAX_VALUE, x -> -1));
    }
}
