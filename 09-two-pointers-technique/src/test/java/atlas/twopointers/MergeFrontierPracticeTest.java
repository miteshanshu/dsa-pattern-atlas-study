package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import atlas.twopointers.adapters.merge.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class MergeFrontierPracticeTest {
    @Test void officialExamplesAndClosedEndpointTouching() {
        var intervals = new IntervalOverlap986();
        assertArrayEquals(new int[][] {{1,2},{5,5},{8,10},{15,23},{24,24},{25,25}},
                intervals.intervalIntersection(new int[][] {{0,2},{5,10},{13,23},{24,25}},
                        new int[][] {{1,5},{8,12},{15,24},{25,26}}));
        assertEquals(0, intervals.intervalIntersection(new int[][] {{1,3},{5,9}}, new int[0][]).length);
        assertArrayEquals(new int[][] {{2,2}}, intervals.intervalIntersection(new int[][] {{1,2}}, new int[][] {{2,4}}));
        var score = new RendezvousScore1537();
        assertEquals(30, score.maxSum(new int[] {2,4,5,8,10}, new int[] {4,6,8,9}));
        assertEquals(109, score.maxSum(new int[] {1,3,5,7,9}, new int[] {3,5,100}));
        assertEquals(40, score.maxSum(new int[] {1,2,3,4,5}, new int[] {6,7,8,9,10}));
    }

    @Test void intervalCursorMatchesAllPairsAndKeepsInputs() {
        var random = new Random(98612);
        var solution = new IntervalOverlap986();
        for (int trial = 0; trial < 5000; trial++) {
            int[][] a = intervals(random), b = intervals(random);
            int[][] ac = Arrays.stream(a).map(int[]::clone).toArray(int[][]::new);
            int[][] bc = Arrays.stream(b).map(int[]::clone).toArray(int[][]::new);
            List<int[]> expected = new ArrayList<>();
            for (int[] x : a) for (int[] y : b) {
                int lo = Math.max(x[0], y[0]), hi = Math.min(x[1], y[1]);
                if (lo <= hi) expected.add(new int[] {lo, hi});
            }
            assertArrayEquals(expected.toArray(new int[0][]), solution.intervalIntersection(a, b));
            assertArrayEquals(ac, a); assertArrayEquals(bc, b);
        }
    }
    private int[][] intervals(Random r) {
        int[][] a = new int[r.nextInt(9)][2]; int end = 0;
        for (int i = 0; i < a.length; i++) {
            a[i][0] = end + 1 + r.nextInt(4); a[i][1] = a[i][0] + 1 + r.nextInt(5); end = a[i][1];
        }
        return a;
    }

    @Test void rendezvousMatchesIndependentValueDagAndUnreducedComparison() {
        Random r = new Random(15370912); var solution = new RendezvousScore1537();
        for (int trial = 0; trial < 8000; trial++) {
            int[] a = r.ints(1 + r.nextInt(12), 1, 50).distinct().sorted().toArray();
            int[] b = r.ints(1 + r.nextInt(12), 1, 50).distinct().sorted().toArray();
            assertEquals(dag(a, b), solution.maxSum(a, b));
        }
        int[] a = new int[100000], b = new int[100000];
        long sum = 0;
        for (int i = 0; i < a.length; i++) { a[i] = b[i] = 9900001 + i; sum += a[i]; }
        assertEquals((int) (sum % 1_000_000_007L), solution.maxSum(a, b));
    }
    private int dag(int[] a, int[] b) {
        TreeMap<Integer, Set<Integer>> predecessors = new TreeMap<>();
        Set<Integer> starts = new HashSet<>();
        for (int[] path : new int[][] {a, b}) {
            starts.add(path[0]);
            for (int i = 0; i < path.length; i++) {
                var previous = predecessors.computeIfAbsent(path[i], ignored -> new HashSet<>());
                if (i > 0) previous.add(path[i - 1]);
            }
        }
        Map<Integer, Long> dp = new HashMap<>();
        for (var e : predecessors.entrySet()) {
            long best = starts.contains(e.getKey()) ? 0 : Long.MIN_VALUE / 2;
            for (int p : e.getValue()) best = Math.max(best, dp.get(p));
            dp.put(e.getKey(), best + e.getKey());
        }
        return (int) (Math.max(dp.get(a[a.length - 1]), dp.get(b[b.length - 1])) % 1_000_000_007L);
    }
}
