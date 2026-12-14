package atlas.imos;

import java.util.Arrays;

/** Walks the ledger example and the three practice examples, checking each against the direct oracle. */
public final class ImosDemo {
    private ImosDemo() { }

    public static void main(String[] args) {
        int[][] ledger = {{1, 4, 2}, {3, 6, 3}, {6, 8, 1}};
        long[] values = Imos.applyUpdates(10, ledger);
        long[] oracle = ImosOracle.applyUpdates(10, ledger);
        System.out.println("line=0..9 updates=[[1,4,+2], [3,6,+3], [6,8,+1]]");
        System.out.println("values=" + Arrays.toString(values) + " oracle=" + Arrays.toString(oracle));
        System.out.println("covered=" + Imos.countPositive(values) + " max=" + Imos.maxValue(values) + " firstMaxAt=" + Imos.argmaxFirst(values));

        int[][] cars1 = {{3, 6}, {1, 5}, {4, 7}};
        int[][] cars2 = {{1, 3}, {5, 8}};
        int p1 = new PointsIntersectCars().numberOfPoints(cars1);
        int p2 = new PointsIntersectCars().numberOfPoints(cars2);
        System.out.println("2848 nums=[[3,6],[1,5],[4,7]] points=" + p1 + " oracle=" + ImosOracle.coveredCount(101, cars1));
        System.out.println("2848 nums=[[1,3],[5,8]] points=" + p2 + " oracle=" + ImosOracle.coveredCount(101, cars2));

        int m1 = new MinimumMovesComplementary().minMoves(new int[] {1, 2, 4, 3}, 4);
        int m2 = new MinimumMovesComplementary().minMoves(new int[] {1, 2, 2, 1}, 2);
        System.out.println("1674 nums=[1,2,4,3] limit=4 moves=" + m1 + " oracle=" + bruteMoves(new int[] {1, 2, 4, 3}, 4));
        System.out.println("1674 nums=[1,2,2,1] limit=2 moves=" + m2 + " oracle=" + bruteMoves(new int[] {1, 2, 2, 1}, 2));

        int r1 = new SmallestRotation().bestRotation(new int[] {2, 3, 1, 4, 0});
        System.out.println("798 nums=[2,3,1,4,0] bestRotation=" + r1 + " oracle=" + bruteRotation(new int[] {2, 3, 1, 4, 0}));
    }

    private static int bruteMoves(int[] nums, int limit) {
        int n = nums.length, best = Integer.MAX_VALUE;
        for (int s = 2; s <= 2 * limit; s++) {
            int moves = 0;
            for (int i = 0; i < n / 2; i++) {
                int a = nums[i], b = nums[n - 1 - i];
                if (a + b == s) continue;
                if (Math.min(a, b) + 1 <= s && s <= Math.max(a, b) + limit) moves += 1;
                else moves += 2;
            }
            best = Math.min(best, moves);
        }
        return best;
    }

    private static int bruteRotation(int[] nums) {
        int n = nums.length, best = 0;
        long bestScore = -1;
        for (int k = 0; k < n; k++) {
            long score = 0;
            for (int i = 0; i < n; i++) {
                int j = (i - k + n) % n;
                if (nums[i] <= j) score++;
            }
            if (score > bestScore) { bestScore = score; best = k; }
        }
        return best;
    }
}
