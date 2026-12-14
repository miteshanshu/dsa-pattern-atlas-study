package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

class SortedPairQueriesTest {
    private static long count(int[] a, long lower, long upper) {
        long result = 0;
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++) {
                long sum = (long) a[i] + a[j];
                if (lower <= sum && sum <= upper) result++;
            }
        return result;
    }

    private static OppositeEnds.Pair first(int[] a, long target) {
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                if ((long) a[i] + a[j] == target) return new OppositeEnds.Pair(i, j);
        return null;
    }

    private static void check(int[] a, long target) {
        int[] before = a.clone();
        var expected = first(a, target);
        assertEquals(expected, SortedPairQueries.firstWitnessByBinarySearch(a, target));
        var actual = SortedPairQueries.anyWitness(a, target);
        assertEquals(expected == null, actual == null);
        if (actual != null) {
            assertTrue(
                    0 <= actual.left()
                            && actual.left() < actual.right()
                            && actual.right() < a.length);
            assertEquals(target, (long) a[actual.left()] + a[actual.right()]);
        }
        long less = 0;
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++) if ((long) a[i] + a[j] < target) less++;
        assertEquals(less, SortedPairQueries.countBelow(a, target));
        assertEquals(count(a, target, target), SortedPairQueries.countInRange(a, target, target));
        assertEquals(
                (long) a.length * (a.length - 1) / 2,
                SortedPairQueries.countInRange(a, Long.MIN_VALUE, Long.MAX_VALUE));
        assertArrayEquals(before, a);
    }

    @Test
    void exhaustiveFiveValueArraysAndTargets() {
        for (int n = 0; n <= 7; n++) {
            int combinations = 1;
            for (int i = 0; i < n; i++) combinations *= 5;
            for (int mask = 0; mask < combinations; mask++) {
                int[] a = new int[n];
                int v = mask;
                for (int i = 0; i < n; i++) {
                    a[i] = v % 5 - 2;
                    v /= 5;
                }
                Arrays.sort(a);
                for (long target = -5; target <= 5; target++) check(a, target);
            }
        }
    }

    @Test
    void seededFullIntCasesLongTargetsAndRanges() {
        Random r = new Random(903);
        for (int k = 0; k < 5000; k++) {
            int[] a = r.ints(r.nextInt(24)).toArray();
            Arrays.sort(a);
            long target = k % 3 == 0 && a.length > 1 ? (long) a[0] + a[a.length - 1] : r.nextLong();
            check(a, target);
            long lower = r.nextLong(), upper = r.nextLong();
            if (lower > upper) {
                long old = lower;
                lower = upper;
                upper = old;
            }
            assertEquals(count(a, lower, upper), SortedPairQueries.countInRange(a, lower, upper));
        }
        for (long t : new long[] {Long.MIN_VALUE, Long.MAX_VALUE, -4294967296L, 4294967294L, -1, 0})
            check(
                    new int[] {
                        Integer.MIN_VALUE,
                        Integer.MIN_VALUE,
                        0,
                        Integer.MAX_VALUE,
                        Integer.MAX_VALUE
                    },
                    t);
    }

    @Test
    void completeValidationEvenBeforeEarlyAnswer() {
        assertThrows(NullPointerException.class, () -> SortedPairQueries.countBelow(null, 0));
        assertThrows(NullPointerException.class, () -> SortedPairQueries.anyWitness(null, 0));
        assertThrows(
                NullPointerException.class,
                () -> SortedPairQueries.firstWitnessByBinarySearch(null, 0));
        int[] bad = {1, 5, 2, 7};
        assertThrows(IllegalArgumentException.class, () -> SortedPairQueries.anyWitness(bad, 8));
        assertThrows(
                IllegalArgumentException.class,
                () -> SortedPairQueries.firstWitnessByBinarySearch(bad, Long.MIN_VALUE));
        assertThrows(
                IllegalArgumentException.class,
                () -> SortedPairQueries.countBelow(bad, Long.MAX_VALUE));
        assertThrows(
                IllegalArgumentException.class, () -> SortedPairQueries.countInRange(bad, 4, 3));
        assertThrows(
                IllegalArgumentException.class,
                () -> SortedPairQueries.countInRange(new int[0], 4, 3));
    }

    @Test
    void longMultiplicityAndEndpointTiePolicy() {
        int[] a = new int[200000];
        assertEquals(19999900000L, SortedPairQueries.countBelow(a, 1));
        assertEquals(19999900000L, SortedPairQueries.countInRange(a, 0, 0));
        assertEquals(0, SortedPairQueries.countBelow(a, 0));
        assertEquals(
                new OppositeEnds.Pair(0, 1), SortedPairQueries.firstWitnessByBinarySearch(a, 0));
        assertEquals(new OppositeEnds.Pair(0, a.length - 1), SortedPairQueries.anyWitness(a, 0));
    }
}
