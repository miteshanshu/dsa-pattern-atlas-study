package atlas.strings;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Legal operations are part of each method's contract. */
public final class StringTransformation {
    private StringTransformation() { }

    private static void lr(String value) {
        Objects.requireNonNull(value, "value");
        if (value.length() > 10_000) throw new IllegalArgumentException("length exceeds 10000");
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c != 'L' && c != 'R' && c != 'X')
                throw new IllegalArgumentException("expected L, R or X");
        }
    }

    /** Empty strings are allowed. Length mismatch is false after full validation. */
    public static boolean canMoveLR(String start, String target) {
        lr(start);
        lr(target);
        if (start.length() != target.length()) return false;
        int n = start.length(), i = 0, j = 0;
        while (true) {
            while (i < n && start.charAt(i) == 'X') i++;
            while (j < n && target.charAt(j) == 'X') j++;
            if (i == n || j == n) return i == n && j == n;
            char token = start.charAt(i);
            if (token != target.charAt(j)) return false;
            if (token == 'L' && i < j) return false;
            if (token == 'R' && i > j) return false;
            i++;
            j++;
        }
    }

    public record Swap(int leftIndex) { }
    public record LRPlan(boolean possible, List<Swap> swaps) {
        public LRPlan { swaps = List.copyOf(swaps); }
    }

    /** Bounded witness: settle L from left to right, then R from right to left. */
    public static LRPlan planLR(String start, String target) {
        boolean possible = canMoveLR(start, target);
        if (start.length() > 200 || target.length() > 200)
            throw new IllegalArgumentException("witness length budget is 200");
        if (!possible) return new LRPlan(false, List.of());
        char[] current = start.toCharArray();
        List<Swap> swaps = new ArrayList<>();
        int from = 0;
        for (int to = 0; to < current.length; to++) {
            if (target.charAt(to) != 'L') continue;
            while (current[from] != 'L') from++;
            for (int p = from; p > to; p--) swap(current, p - 1, swaps);
            from++;
        }
        from = current.length - 1;
        for (int to = current.length - 1; to >= 0; to--) {
            if (target.charAt(to) != 'R') continue;
            while (current[from] != 'R') from--;
            for (int p = from; p < to; p++) swap(current, p, swaps);
            from--;
        }
        if (!new String(current).equals(target)) throw new IllegalStateException("witness mismatch");
        return new LRPlan(true, swaps);
    }

    private static void swap(char[] current, int left, List<Swap> swaps) {
        char a = current[left], b = current[left + 1];
        if (!((a == 'X' && b == 'L') || (a == 'R' && b == 'X')))
            throw new IllegalStateException("nonlegal swap");
        current[left] = b;
        current[left + 1] = a;
        swaps.add(new Swap(left));
    }

    private static void deletionDomain(String left, String right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");
        if (left.length() > 500 || right.length() > 500)
            throw new IllegalArgumentException("each length must be at most 500 UTF16 units");
    }

    /** Demonstration baseline, total input length at most 18 UTF16 units. */
    public static int minimumDeletionsDirect(String left, String right) {
        deletionDomain(left, right);
        if (left.length() + right.length() > 18)
            throw new IllegalArgumentException("direct work budget is 18 units");
        return direct(left, right, left.length(), right.length());
    }

    private static int direct(String a, String b, int i, int j) {
        if (i == 0 || j == 0) return i + j;
        if (a.charAt(i - 1) == b.charAt(j - 1)) return direct(a, b, i - 1, j - 1);
        return 1 + Math.min(direct(a, b, i - 1, j), direct(a, b, i, j - 1));
    }

    private static int[][] deletionTable(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++) dp[i][0] = i;
        for (int j = 0; j <= b.length(); j++) dp[0][j] = j;
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                dp[i][j] = a.charAt(i - 1) == b.charAt(j - 1) ? dp[i - 1][j - 1]
                        : 1 + Math.min(dp[i - 1][j], dp[i][j - 1]);
            }
        }
        return dp;
    }

    public record DeletionPlan(int operations, String retained) { }

    /** Original inputs are unchanged. The retained value is a UTF16-unit subsequence. */
    public static DeletionPlan planDeletions(String left, String right) {
        deletionDomain(left, right);
        int[][] dp = deletionTable(left, right);
        int i = left.length(), j = right.length();
        char[] backwards = new char[Math.min(i, j)];
        int size = 0;
        while (i > 0 && j > 0) {
            if (left.charAt(i - 1) == right.charAt(j - 1)) {
                backwards[size++] = left.charAt(i - 1);
                i--;
                j--;
            } else if (dp[i - 1][j] <= dp[i][j - 1]) i--;
            else j--;
        }
        // Reverse units explicitly. StringBuilder.reverse repairs surrogate pairs instead.
        char[] retained = new char[size];
        for (int k = 0; k < size; k++) retained[k] = backwards[size - 1 - k];
        return new DeletionPlan(dp[left.length()][right.length()], new String(retained));
    }

    /** O(min(m,n)) words, no reconstruction table and no recursive frames. */
    public static int minimumDeletionsRolling(String left, String right) {
        deletionDomain(left, right);
        if (left.length() < right.length()) {
            String temp = left;
            left = right;
            right = temp;
        }
        int[] dp = new int[right.length() + 1];
        for (int j = 0; j < dp.length; j++) dp[j] = j;
        for (int i = 1; i <= left.length(); i++) {
            int diagonal = dp[0];
            dp[0] = i;
            for (int j = 1; j <= right.length(); j++) {
                int oldAbove = dp[j];
                dp[j] = left.charAt(i - 1) == right.charAt(j - 1) ? diagonal
                        : 1 + Math.min(oldAbove, dp[j - 1]);
                diagonal = oldAbove;
            }
        }
        return dp[right.length()];
    }
}
