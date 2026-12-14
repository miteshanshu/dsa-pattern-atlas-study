package atlas.prefixextreme;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefixExtremePracticeTest {
    private static int bruteMountain(int[] a) {
        int best = -1;
        for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) for (int k = j + 1; k < a.length; k++) {
            if (a[i] < a[j] && a[k] < a[j]) {
                int sum = a[i] + a[j] + a[k];
                if (best == -1 || sum < best) best = sum;
            }
        }
        return best;
    }

    private static int bruteSightseeing(int[] v) {
        int best = Integer.MIN_VALUE;
        for (int i = 0; i < v.length; i++) for (int j = i + 1; j < v.length; j++) best = Math.max(best, v[i] + v[j] + i - j);
        return best;
    }

    @Test
    void mountainTripletSumMatchesBruteAndOfficialExamples() {
        MountainTripletSum solver = new MountainTripletSum();
        assertEquals(9, solver.minimumSum(new int[] {8, 6, 1, 5, 3}));
        assertEquals(13, solver.minimumSum(new int[] {5, 4, 8, 7, 10, 2}));
        assertEquals(-1, solver.minimumSum(new int[] {6, 5, 4, 3, 4, 5}));
        Random rnd = new Random(3704);
        for (int t = 0; t < 2000; t++) {
            int[] a = new int[3 + rnd.nextInt(10)];
            for (int i = 0; i < a.length; i++) a[i] = 1 + rnd.nextInt(12);
            assertEquals(bruteMountain(a), solver.minimumSum(a));
        }
    }

    @Test
    void bestSightseeingPairMatchesBruteAndOfficialExamples() {
        BestSightseeingPair solver = new BestSightseeingPair();
        assertEquals(11, solver.maxScoreSightseeingPair(new int[] {8, 1, 5, 2, 6}));
        assertEquals(2, solver.maxScoreSightseeingPair(new int[] {1, 2}));
        Random rnd = new Random(3705);
        for (int t = 0; t < 2000; t++) {
            int[] v = new int[2 + rnd.nextInt(12)];
            for (int i = 0; i < v.length; i++) v[i] = 1 + rnd.nextInt(30);
            assertEquals(bruteSightseeing(v), solver.maxScoreSightseeingPair(v));
        }
    }

    @Test
    void disjointIntervalsMatchesBruteAndOfficialExamples() {
        DisjointIntervals solver = new DisjointIntervals();
        assertEquals(3, solver.partitionDisjoint(new int[] {5, 0, 3, 8, 6}));
        assertEquals(4, solver.partitionDisjoint(new int[] {1, 1, 1, 0, 6, 12}));
        Random rnd = new Random(3706);
        int checked = 0;
        for (int t = 0; t < 4000; t++) {
            int[] a = new int[2 + rnd.nextInt(10)];
            for (int i = 0; i < a.length; i++) a[i] = rnd.nextInt(10);
            int want = PrefixExtremeOracle.smallestSplit(a);
            if (want == -1) continue; // the official statement guarantees a valid split
            assertEquals(want, solver.partitionDisjoint(a));
            checked++;
        }
        assertTrue(checked > 500);
    }

    @Test
    void nativesHandleFullLimitInputs() {
        Random rnd = new Random(3707);
        int[] spots = new int[50000];
        for (int i = 0; i < spots.length; i++) spots[i] = 1 + rnd.nextInt(1000);
        int score = new BestSightseeingPair().maxScoreSightseeingPair(spots);
        assertTrue(score <= 2000);
        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++) big[i] = i < 50000 ? rnd.nextInt(500001) : 500000 + rnd.nextInt(500001);
        big[0] = 0;
        int left = new DisjointIntervals().partitionDisjoint(big);
        assertTrue(1 <= left && left <= big.length);
        int[] tiny = new int[50];
        for (int i = 0; i < tiny.length; i++) tiny[i] = 1 + rnd.nextInt(50);
        int sum = new MountainTripletSum().minimumSum(tiny);
        assertTrue(sum == -1 || (sum >= 3 && sum <= 150));
    }
}
