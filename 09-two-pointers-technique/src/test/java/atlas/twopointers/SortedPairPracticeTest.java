package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;

import atlas.twopointers.adapters.sortedpair.*;

import org.junit.jupiter.api.Test;

import java.util.*;

class SortedPairPracticeTest {
    @Test
    void strictCountIndependentPairsAndReadOnlyLists() {
        var solver = new CountBelow2824();
        assertEquals(3, solver.countPairs(List.of(-1, 1, 2, 3, 1), 2));
        assertEquals(10, solver.countPairs(List.of(-6, 2, 5, -2, -7, -1, 3), -2));
        Random r = new Random(2824);
        for (int q = 0; q < 30000; q++) {
            List<Integer> a = new LinkedList<>();
            for (int i = r.nextInt(16) + 1; i > 0; i--) a.add(r.nextInt(101) - 50);
            int target = r.nextInt(101) - 50, expected = 0;
            for (int i = 0; i < a.size(); i++)
                for (int j = i + 1; j < a.size(); j++)
                    if ((long) a.get(i) + a.get(j) < target) expected++;
            List<Integer> before = List.copyOf(a);
            assertEquals(expected, solver.countPairs(Collections.unmodifiableList(a), target));
            assertEquals(before, a);
        }
    }

    @Test
    void oneBasedSortedWitnessExamplesAndUniqueGeneratedPairs() {
        var solver = new SortedTwoSum167();
        assertArrayEquals(new int[] {1, 2}, solver.twoSum(new int[] {2, 7, 11, 15}, 9));
        assertArrayEquals(new int[] {1, 3}, solver.twoSum(new int[] {2, 3, 4}, 6));
        assertArrayEquals(new int[] {1, 2}, solver.twoSum(new int[] {-1, 0}, -1));
        Random r = new Random(167);
        for (int q = 0; q < 30000; q++) {
            TreeSet<Integer> distinct = new TreeSet<>();
            int n = r.nextInt(15) + 2;
            while (distinct.size() < n) distinct.add(r.nextInt(2001) - 1000);
            int[] a = distinct.stream().mapToInt(Integer::intValue).toArray();
            int i = r.nextInt(n - 1), j = i + 1 + r.nextInt(n - i - 1), target = a[i] + a[j];
            if (target < -1000 || target > 1000) {
                q--;
                continue;
            }
            int pairs = 0;
            for (int x = 0; x < n; x++)
                for (int y = x + 1; y < n; y++) if (a[x] + a[y] == target) pairs++;
            if (pairs != 1) {
                q--;
                continue;
            }
            int[] before = a.clone();
            assertArrayEquals(new int[] {i + 1, j + 1}, solver.twoSum(a, target));
            assertArrayEquals(before, a);
        }
        assertArrayEquals(new int[] {1, 2}, solver.twoSum(new int[] {0, 0}, 0));
    }

    private static int bruteSubsets(int[] a, int goal) {
        long best = Math.abs((long) goal);
        for (int mask = 0; mask < (1 << a.length); mask++) {
            long sum = 0;
            for (int i = 0; i < a.length; i++) if ((mask & (1 << i)) != 0) sum += a[i];
            best = Math.min(best, Math.abs(sum - goal));
        }
        return Math.toIntExact(best);
    }

    @Test
    void nearestCrossListUsesEverySubsetIncludingEmpty() {
        var solver = new ClosestSubsequence1755();
        assertEquals(0, solver.minAbsDifference(new int[] {5, -7, 3, 5}, 6));
        assertEquals(1, solver.minAbsDifference(new int[] {7, -9, 15, -2}, -5));
        assertEquals(7, solver.minAbsDifference(new int[] {1, 2, 3}, -7));
        Random r = new Random(1755);
        for (int q = 0; q < 30000; q++) {
            int[] a = new int[r.nextInt(11) + 1];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(20000001) - 10000000;
            int goal = q % 10 == 0 ? 1000000000 : r.nextInt(200000001) - 100000000;
            int[] before = a.clone();
            assertEquals(bruteSubsets(a, goal), solver.minAbsDifference(a, goal));
            assertArrayEquals(before, a);
        }
    }

    @Test
    void maximumFortyElementDomainsAndRepeatedCalls() {
        var solver = new ClosestSubsequence1755();
        int[] a = new int[40];
        Arrays.fill(a, 10000000);
        assertEquals(600000000, solver.minAbsDifference(a, 1000000000));
        assertEquals(1000000000, solver.minAbsDifference(a, -1000000000));
        Arrays.fill(a, -10000000);
        assertEquals(600000000, solver.minAbsDifference(a, -1000000000));
        assertEquals(1000000000, solver.minAbsDifference(a, 1000000000));
        for (int i = 0; i < 40; i++) a[i] = i % 2 == 0 ? 10000000 : -10000000;
        assertEquals(1, solver.minAbsDifference(a, 1));
        assertEquals(0, solver.minAbsDifference(new int[] {0}, 0));
    }
}
