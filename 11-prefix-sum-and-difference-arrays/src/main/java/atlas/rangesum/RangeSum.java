package atlas.rangesum;

import java.util.Objects;

/** Range sum queries: build a prefix array once, then answer every inclusive range by one subtraction. */
public final class RangeSum {
    private RangeSum() { }

    /** pre[i] is the sum of the first i values, so pre has length n + 1 and pre[0] is 0. */
    public static long[] build(int[] a) {
        Objects.requireNonNull(a, "a");
        long[] pre = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) pre[i + 1] = pre[i] + a[i];
        return pre;
    }

    /** The sum of a[l..r], both ends included, from a prefix array built by build. */
    public static long inclusive(long[] pre, int l, int r) {
        Objects.requireNonNull(pre, "pre");
        if (l < 0 || r < l || r + 1 >= pre.length) throw new IllegalArgumentException("bad range " + l + ".." + r);
        return pre[r + 1] - pre[l];
    }

    /** Prefix counts of a yes/no flag per position: count[i] is how many of the first i flags are true. */
    public static int[] countFlags(boolean[] flags) {
        Objects.requireNonNull(flags, "flags");
        int[] count = new int[flags.length + 1];
        for (int i = 0; i < flags.length; i++) count[i + 1] = count[i] + (flags[i] ? 1 : 0);
        return count;
    }

    /** The sum of all odd-length subarrays, taking every window sum from the prefix array. */
    public static long sumOddLengthWindows(int[] arr) {
        long[] pre = build(arr);
        long total = 0;
        for (int len = 1; len <= arr.length; len += 2) {
            for (int start = 0; start + len <= arr.length; start++) total += pre[start + len] - pre[start];
        }
        return total;
    }

    /** The same total in O(n): arr[i] sits in ((i + 1) * (n - i) + 1) / 2 odd-length subarrays. */
    public static long sumOddLengthLinear(int[] arr) {
        Objects.requireNonNull(arr, "arr");
        long n = arr.length, total = 0;
        for (int i = 0; i < arr.length; i++) total += arr[i] * (((i + 1) * (n - i) + 1) / 2);
        return total;
    }

    /** For each query [l, r], how many words in l..r start and end with a vowel. */
    public static int[] vowelStrings(String[] words, int[][] queries) {
        Objects.requireNonNull(words, "words");
        boolean[] flags = new boolean[words.length];
        for (int i = 0; i < words.length; i++) flags[i] = isVowelWord(words[i]);
        int[] count = countFlags(flags);
        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int l = queries[q][0], r = queries[q][1];
            if (l < 0 || r < l || r >= words.length) throw new IllegalArgumentException("bad query " + l + ".." + r);
            ans[q] = count[r + 1] - count[l];
        }
        return ans;
    }

    static boolean isVowelWord(String w) {
        if (w.isEmpty()) return false;
        return isVowel(w.charAt(0)) && isVowel(w.charAt(w.length() - 1));
    }

    private static boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    /** For each query [from, to], whether every adjacent pair in nums[from..to] has different parity. */
    public static boolean[] specialQueries(int[] nums, int[][] queries) {
        Objects.requireNonNull(nums, "nums");
        boolean[] clash = new boolean[nums.length];
        for (int i = 1; i < nums.length; i++) clash[i] = (nums[i] & 1) == (nums[i - 1] & 1);
        int[] count = countFlags(clash);
        boolean[] ans = new boolean[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int from = queries[q][0], to = queries[q][1];
            if (from < 0 || to < from || to >= nums.length) throw new IllegalArgumentException("bad query " + from + ".." + to);
            ans[q] = count[to + 1] - count[from + 1] == 0;
        }
        return ans;
    }
}
