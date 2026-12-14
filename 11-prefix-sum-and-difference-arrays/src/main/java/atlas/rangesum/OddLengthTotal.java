package atlas.rangesum;

/** Standalone solution: every window sum comes from one prefix array, one subtraction per window. */
public final class OddLengthTotal {
    public int sumOddLengthSubarrays(int[] arr) {
        int n = arr.length;
        int[] pre = new int[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + arr[i];
        int total = 0;
        for (int len = 1; len <= n; len += 2) {
            for (int start = 0; start + len <= n; start++) total += pre[start + len] - pre[start];
        }
        return total;
    }
}
