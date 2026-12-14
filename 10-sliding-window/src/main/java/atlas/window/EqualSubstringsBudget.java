package atlas.window;

/** Standalone solution: the longest substring that can be changed within the budget, by binary search on the length. */
public final class EqualSubstringsBudget {
    public int equalSubstring(String s, String t, int maxCost) {
        int n = s.length();
        int[] pre = new int[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + Math.abs(s.charAt(i) - t.charAt(i));
        int lo = 0, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            boolean fits = false;
            for (int start = 0; start + mid <= n && !fits; start++) fits = pre[start + mid] - pre[start] <= maxCost;
            if (fits) lo = mid; else hi = mid - 1;
        }
        return lo;
    }
}
