package atlas.states;

import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Other ways to get the same answers, used only by tests: BigInteger products, a queue of states, generation in order, every path of a triangle, and every order of bursting. */
public final class StatesOracle {
    private StatesOracle() { }

    /** C(n, k) as a product of fractions with BigInteger. */
    public static long binomialProduct(int n, int k) {
        BigInteger r = BigInteger.ONE;
        for (int i = 1; i <= k; i++) r = r.multiply(BigInteger.valueOf(n - k + i)).divide(BigInteger.valueOf(i));
        return r.longValueExact();
    }

    /** The pairs (n, k) that the recursion asks for, found with a queue and not a recursion. */
    public static int distinctStates(int n, int k) {
        Set<Long> seen = new HashSet<>();
        Deque<int[]> q = new ArrayDeque<>();
        q.add(new int[] {n, k});
        seen.add(n * 100L + k);
        while (!q.isEmpty()) {
            int[] s = q.poll();
            if (s[1] == 0 || s[1] == s[0]) continue;
            for (int[] next : new int[][] {{s[0] - 1, s[1] - 1}, {s[0] - 1, s[1]}}) {
                if (seen.add(next[0] * 100L + next[1])) q.add(next);
            }
        }
        return seen.size();
    }

    /** The pairs among them that are not base cases, which the memo solves with two calls each. */
    public static int innerStates(int n, int k) {
        Set<Long> seen = new HashSet<>();
        Deque<int[]> q = new ArrayDeque<>();
        q.add(new int[] {n, k});
        seen.add(n * 100L + k);
        int inner = 0;
        while (!q.isEmpty()) {
            int[] s = q.poll();
            if (s[1] == 0 || s[1] == s[0]) continue;
            inner++;
            for (int[] next : new int[][] {{s[0] - 1, s[1] - 1}, {s[0] - 1, s[1]}}) {
                if (seen.add(next[0] * 100L + next[1])) q.add(next);
            }
        }
        return inner;
    }

    /** Builds the array of problem 1646 from the left with a loop and returns its maximum. */
    public static int generatedMaxByLoop(int n) {
        int[] a = new int[Math.max(n + 1, 2)];
        a[1] = 1;
        for (int i = 2; i <= n; i++) a[i] = i % 2 == 0 ? a[i / 2] : a[i / 2] + a[i / 2 + 1];
        int best = 0;
        for (int i = 0; i <= n; i++) best = Math.max(best, a[i]);
        return best;
    }

    /** The smallest path sum by trying every path: each bit of a mask chooses the left or the right cell below. */
    public static int triangleByEveryPath(List<List<Integer>> t) {
        int steps = t.size() - 1;
        int best = Integer.MAX_VALUE;
        for (int mask = 0; mask < (1 << steps); mask++) {
            int c = 0, sum = t.get(0).get(0);
            for (int r = 1; r <= steps; r++) {
                c += (mask >> (r - 1)) & 1;
                sum += t.get(r).get(c);
            }
            best = Math.min(best, sum);
        }
        return best;
    }

    /** The most coins over every order in which the balloons can be burst. */
    public static int balloonsByEveryOrder(int[] nums) {
        List<Integer> left = new ArrayList<>();
        for (int x : nums) left.add(x);
        return everyOrder(left);
    }

    private static int everyOrder(List<Integer> b) {
        if (b.isEmpty()) return 0;
        int best = 0;
        for (int i = 0; i < b.size(); i++) {
            int l = i == 0 ? 1 : b.get(i - 1);
            int r = i == b.size() - 1 ? 1 : b.get(i + 1);
            int gain = l * b.get(i) * r;
            int v = b.remove(i);
            best = Math.max(best, gain + everyOrder(b));
            b.add(i, v);
        }
        return best;
    }

    /** The same interval recurrence as a bottom-up table. It shares the idea of the solution and is used only for the largest input. */
    public static int balloonsBottomUp(int[] nums) {
        int n = nums.length;
        int[] a = new int[n + 2];
        a[0] = 1;
        a[n + 1] = 1;
        System.arraycopy(nums, 0, a, 1, n);
        int[][] dp = new int[n + 2][n + 2];
        for (int len = 2; len <= n + 1; len++) {
            for (int l = 0; l + len <= n + 1; l++) {
                int r = l + len;
                for (int k = l + 1; k < r; k++) dp[l][r] = Math.max(dp[l][r], a[l] * a[k] * a[r] + dp[l][k] + dp[k][r]);
            }
        }
        return dp[0][n + 1];
    }
}
