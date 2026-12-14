package atlas.rangesum;

/** Direct checks with no prefix array, used only by tests and the demo. */
public final class RangeSumOracle {
    private RangeSumOracle() { }

    public static long inclusive(int[] a, int l, int r) {
        long s = 0;
        for (int i = l; i <= r; i++) s += a[i];
        return s;
    }

    public static long sumOddLength(int[] arr) {
        long total = 0;
        for (int start = 0; start < arr.length; start++) {
            for (int end = start; end < arr.length; end += 2) total += inclusive(arr, start, end);
        }
        return total;
    }

    public static int[] vowelStrings(String[] words, int[][] queries) {
        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            for (int i = queries[q][0]; i <= queries[q][1]; i++) if (RangeSum.isVowelWord(words[i])) ans[q]++;
        }
        return ans;
    }

    public static boolean[] specialQueries(int[] nums, int[][] queries) {
        boolean[] ans = new boolean[queries.length];
        for (int q = 0; q < queries.length; q++) {
            boolean ok = true;
            for (int i = queries[q][0]; i < queries[q][1]; i++) if (nums[i] % 2 == nums[i + 1] % 2) ok = false;
            ans[q] = ok;
        }
        return ans;
    }
}
