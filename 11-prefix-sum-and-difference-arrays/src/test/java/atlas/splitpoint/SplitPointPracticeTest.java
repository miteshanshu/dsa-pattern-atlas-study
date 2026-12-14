package atlas.splitpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SplitPointPracticeTest {
    private static boolean bruteThree(int[] a) {
        for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length - 1; j++) {
            int p = 0, q = 0, r = 0;
            for (int x = 0; x <= i; x++) p += a[x];
            for (int x = i + 1; x <= j; x++) q += a[x];
            for (int x = j + 1; x < a.length; x++) r += a[x];
            if (p == q && q == r) return true;
        }
        return false;
    }

    private static List<Integer> bruteDays(int[] s, int time) {
        List<Integer> out = new ArrayList<>();
        for (int i = time; i + time < s.length; i++) {
            boolean ok = true;
            for (int x = i - time; x < i; x++) if (s[x] < s[x + 1]) ok = false;
            for (int x = i; x < i + time; x++) if (s[x] > s[x + 1]) ok = false;
            if (ok) out.add(i);
        }
        return out;
    }

    private static long bruteRemoval(int[] a) {
        int n = a.length / 3;
        long best = Long.MAX_VALUE;
        for (int mask = 0; mask < (1 << a.length); mask++) {
            if (Integer.bitCount(mask) != n) continue;
            List<Integer> kept = new ArrayList<>();
            for (int i = 0; i < a.length; i++) if ((mask >> i & 1) == 0) kept.add(a[i]);
            long first = 0, second = 0;
            for (int i = 0; i < n; i++) first += kept.get(i);
            for (int i = n; i < 2 * n; i++) second += kept.get(i);
            best = Math.min(best, first - second);
        }
        return best;
    }

    @Test
    void threePartSplitMatchesBruteAndOfficialExamples() {
        ThreePartSplit solver = new ThreePartSplit();
        assertTrue(solver.canThreePartsEqualSum(new int[] {0, 2, 1, -6, 6, -7, 9, 1, 2, 0, 1}));
        assertFalse(solver.canThreePartsEqualSum(new int[] {0, 2, 1, -6, 6, 7, 9, -1, 2, 0, 1}));
        assertTrue(solver.canThreePartsEqualSum(new int[] {3, 3, 6, 5, -2, 2, 5, 1, -9, 4}));
        Random rnd = new Random(3804);
        int yes = 0;
        for (int t = 0; t < 4000; t++) {
            int[] a = new int[3 + rnd.nextInt(9)];
            for (int i = 0; i < a.length; i++) a[i] = rnd.nextInt(5) - 2;
            boolean want = bruteThree(a);
            assertEquals(want, solver.canThreePartsEqualSum(a));
            if (want) yes++;
        }
        assertTrue(yes > 300);
    }

    @Test
    void goodDaysMatchesBruteAndOfficialExamples() {
        GoodDaysToRob solver = new GoodDaysToRob();
        assertEquals(List.of(2, 3), solver.goodDaysToRobBank(new int[] {5, 3, 3, 3, 5, 6, 2}, 2));
        assertEquals(List.of(0, 1, 2, 3, 4), solver.goodDaysToRobBank(new int[] {1, 1, 1, 1, 1}, 0));
        assertEquals(List.of(), solver.goodDaysToRobBank(new int[] {1, 2, 3, 4, 5, 6}, 2));
        Random rnd = new Random(3805);
        for (int t = 0; t < 3000; t++) {
            int[] s = new int[1 + rnd.nextInt(12)];
            for (int i = 0; i < s.length; i++) s[i] = rnd.nextInt(4);
            int time = rnd.nextInt(5);
            assertEquals(bruteDays(s, time), solver.goodDaysToRobBank(s, time));
        }
    }

    @Test
    void removalDifferenceMatchesSubsetSearchAndOfficialExamples() {
        RemovalDifference solver = new RemovalDifference();
        assertEquals(-1, solver.minimumDifference(new int[] {3, 1, 2}));
        assertEquals(1, solver.minimumDifference(new int[] {7, 9, 5, 8, 1, 3}));
        Random rnd = new Random(3806);
        for (int t = 0; t < 1500; t++) {
            int n = 1 + rnd.nextInt(3);
            int[] a = new int[3 * n];
            for (int i = 0; i < a.length; i++) a[i] = 1 + rnd.nextInt(9);
            assertEquals(bruteRemoval(a), solver.minimumDifference(a));
        }
    }

    @Test
    void nativesHandleFullLimitInputs() {
        Random rnd = new Random(3807);
        int[] arr = new int[50000];
        for (int i = 0; i < arr.length; i++) arr[i] = rnd.nextInt(20001) - 10000;
        new ThreePartSplit().canThreePartsEqualSum(arr);
        int[] flat = new int[50000];
        assertTrue(new ThreePartSplit().canThreePartsEqualSum(flat));
        int[] security = new int[100000];
        for (int i = 0; i < security.length; i++) security[i] = i < 50000 ? 100000 - i : i;
        List<Integer> days = new GoodDaysToRob().goodDaysToRobBank(security, 100000);
        assertTrue(days.isEmpty());
        assertEquals(100000, new GoodDaysToRob().goodDaysToRobBank(new int[100000], 0).size());
        int[] nums = new int[300000];
        for (int i = 0; i < nums.length; i++) nums[i] = 1 + rnd.nextInt(100000);
        long got = new RemovalDifference().minimumDifference(nums);
        assertTrue(got >= -100000L * 100000L && got <= 100000L * 100000L);
    }
}
