package atlas.rangesum;

/** Standalone solution: prefix counts of adjacent pairs with equal parity, then a range with zero such pairs is special. */
public final class SpecialArrayQueries {
    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        int[] bad = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            boolean clash = i > 0 && (nums[i] & 1) == (nums[i - 1] & 1);
            bad[i + 1] = bad[i] + (clash ? 1 : 0);
        }
        boolean[] ans = new boolean[queries.length];
        for (int q = 0; q < queries.length; q++) ans[q] = bad[queries[q][1] + 1] - bad[queries[q][0] + 1] == 0;
        return ans;
    }
}
