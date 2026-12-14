package atlas.imos;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class ImosPracticeTest {
    private static int bruteMoves(int[] nums, int limit) {
        int n = nums.length, best = Integer.MAX_VALUE;
        for (int s = 2; s <= 2 * limit; s++) {
            int moves = 0;
            for (int i = 0; i < n / 2; i++) {
                int a = nums[i], b = nums[n - 1 - i];
                if (a + b == s) continue;
                moves += (Math.min(a, b) + 1 <= s && s <= Math.max(a, b) + limit) ? 1 : 2;
            }
            best = Math.min(best, moves);
        }
        return best;
    }

    private static int bruteRotation(int[] nums) {
        int n = nums.length, best = 0, bestScore = -1;
        for (int k = 0; k < n; k++) {
            int score = 0;
            for (int i = 0; i < n; i++) {
                if (nums[i] <= (i - k + n) % n) score++;
            }
            if (score > bestScore) { bestScore = score; best = k; }
        }
        return best;
    }

    @Test
    void pointsIntersectCarsMatchesOracleAndOfficialExamples() {
        PointsIntersectCars solver = new PointsIntersectCars();
        assertEquals(7, solver.numberOfPoints(new int[][] {{3, 6}, {1, 5}, {4, 7}}));
        assertEquals(7, solver.numberOfPoints(new int[][] {{1, 3}, {5, 8}}));
        Random rnd = new Random(3505);
        for (int t = 0; t < 2000; t++) {
            int m = 1 + rnd.nextInt(12);
            int[][] nums = new int[m][2];
            for (int i = 0; i < m; i++) {
                int a = 1 + rnd.nextInt(100), b = a + rnd.nextInt(101 - a);
                nums[i] = new int[] {a, b};
            }
            assertEquals(ImosOracle.coveredCount(101, nums), solver.numberOfPoints(nums));
        }
    }

    @Test
    void minimumMovesMatchesOracleAndOfficialExamples() {
        MinimumMovesComplementary solver = new MinimumMovesComplementary();
        assertEquals(1, solver.minMoves(new int[] {1, 2, 4, 3}, 4));
        assertEquals(2, solver.minMoves(new int[] {1, 2, 2, 1}, 2));
        Random rnd = new Random(3506);
        for (int t = 0; t < 2000; t++) {
            int n = 2 * (1 + rnd.nextInt(5)), limit = 1 + rnd.nextInt(9);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = 1 + rnd.nextInt(limit);
            assertEquals(bruteMoves(nums, limit), solver.minMoves(nums, limit));
        }
    }

    @Test
    void smallestRotationMatchesOracleAndOfficialExample() {
        SmallestRotation solver = new SmallestRotation();
        assertEquals(3, solver.bestRotation(new int[] {2, 3, 1, 4, 0}));
        Random rnd = new Random(3507);
        for (int t = 0; t < 2000; t++) {
            int n = 1 + rnd.nextInt(10);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = rnd.nextInt(n);
            assertEquals(bruteRotation(nums), solver.bestRotation(nums));
        }
    }

    @Test
    void nativesHandleFullLimitInputs() {
        int[][] cars = new int[100][2];
        for (int i = 0; i < 100; i++) cars[i] = new int[] {1, 100};
        assertEquals(100, new PointsIntersectCars().numberOfPoints(cars));
        int n = 100000, limit = 100000;
        int[] big = new int[n];
        Random rnd = new Random(3507);
        for (int i = 0; i < n; i++) big[i] = 1 + rnd.nextInt(limit);
        int moves = new MinimumMovesComplementary().minMoves(big, limit);
        org.junit.jupiter.api.Assertions.assertTrue(0 <= moves && moves <= n);
        int[] rot = new int[n];
        for (int i = 0; i < n; i++) rot[i] = rnd.nextInt(n);
        int k = new SmallestRotation().bestRotation(rot);
        org.junit.jupiter.api.Assertions.assertTrue(0 <= k && k < n);
    }
}
