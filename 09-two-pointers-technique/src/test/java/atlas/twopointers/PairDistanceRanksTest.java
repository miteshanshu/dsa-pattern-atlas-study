package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;
import atlas.twopointers.adapters.magnitudes.ClosestWindowSolution;
import atlas.twopointers.adapters.magnitudes.PairDistanceSolution;

class PairDistanceRanksTest {
    private long[] distances(int[] values) {
        long[] all = new long[values.length * (values.length - 1) / 2];
        int p = 0;
        for (int i = 0; i < values.length; i++) for (int j = i + 1; j < values.length; j++) {
            all[p++] = Math.abs((long) values[i] - values[j]);
        }
        Arrays.sort(all);
        return all;
    }

    @Test void everyTinyRankMatchesIndependentPairEnumeration() {
        Random random = new Random(719913);
        for (int t = 0; t < 3000; t++) {
            int[] a = new int[2 + random.nextInt(10)];
            for (int i = 0; i < a.length; i++) a[i] = t % 2 == 0 ? random.nextInt(9) - 4 : random.nextInt();
            int[] before = a.clone(); long[] all = distances(a);
            for (int k = 1; k <= all.length; k++) assertEquals(all[k - 1], PairDistanceRanks.kth(a, k));
            Arrays.sort(a);
            for (long d : new long[] {-1, 0, 1, 4, Integer.MAX_VALUE, 4294967295L, Long.MAX_VALUE}) {
                long expected = 0;
                for (long x : all) if (x <= d) expected++;
                assertEquals(expected, PairDistanceRanks.countAtMost(a, d));
            }
            assertArrayEquals(distances(before), distances(a));
        }
        int[] extreme = {Integer.MAX_VALUE, Integer.MIN_VALUE};
        assertEquals(4294967295L, PairDistanceRanks.kth(extreme, 1));
        assertArrayEquals(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE}, extreme);
    }

    @Test void nativeAdaptersMatchOfficialExamplesAndRandomOracles() {
        var hard = new PairDistanceSolution(); var medium = new ClosestWindowSolution();
        assertEquals(0, hard.smallestDistancePair(new int[] {1, 3, 1}, 1));
        assertEquals(0, hard.smallestDistancePair(new int[] {1, 1, 1}, 2));
        assertEquals(5, hard.smallestDistancePair(new int[] {1, 6, 1}, 3));
        assertEquals(List.of(1, 2, 3, 4), medium.findClosestElements(new int[] {1, 2, 3, 4, 5}, 4, 3));
        assertEquals(List.of(1, 1, 2, 3), medium.findClosestElements(new int[] {1, 1, 2, 3, 4, 5}, 4, -1));
        Random random = new Random(977);
        for (int t = 0; t < 1000; t++) {
            int[] a = new int[2 + random.nextInt(12)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt(1000001);
            int[] before = a.clone(); long[] all = distances(a); int k = 1 + random.nextInt(all.length);
            assertEquals(all[k - 1], hard.smallestDistancePair(a, k));
            assertArrayEquals(before, a);
            Arrays.sort(a); int take = 1 + random.nextInt(a.length); int target = random.nextInt(1000001);
            assertArrayEquals(MagnitudeFrontiers.closest(a, take, target), medium.findClosestElements(a, take, target).stream().mapToInt(Integer::intValue).toArray());
        }
    }

    @Test void pairMultiplicityUsesLongCountAndConstantRangeTerminates() {
        int[] a = new int[100000]; long pairs = (long) a.length * (a.length - 1) / 2;
        assertEquals(4999950000L, pairs);
        assertEquals(pairs, PairDistanceRanks.countAtMost(a, 0));
        assertEquals(0, PairDistanceRanks.kth(a, pairs));
        assertEquals(0, PairDistanceRanks.countAtMost(new int[0], 4));
    }

    @Test void pairContractsAreCheckedBeforeSortingCopy() {
        int[] a = {7, 1};
        assertThrows(NullPointerException.class, () -> PairDistanceRanks.kth(null, 1));
        assertThrows(IllegalArgumentException.class, () -> PairDistanceRanks.kth(new int[0], 1));
        assertThrows(IllegalArgumentException.class, () -> PairDistanceRanks.kth(new int[] {1}, 1));
        assertThrows(IllegalArgumentException.class, () -> PairDistanceRanks.kth(a, 0));
        assertThrows(IllegalArgumentException.class, () -> PairDistanceRanks.kth(a, 2));
        assertThrows(IllegalArgumentException.class, () -> PairDistanceRanks.countAtMost(a, 3));
        assertArrayEquals(new int[] {7, 1}, a);
    }
}
