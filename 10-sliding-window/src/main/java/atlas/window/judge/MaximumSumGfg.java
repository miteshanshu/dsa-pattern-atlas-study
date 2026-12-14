package atlas.window.judge;

public class MaximumSumGfg {
    public int maxSubarraySum(int[] arr, int k) {
        long sum = 0;
        for (int i = 0; i < k; i++) sum += arr[i];
        long best = sum;
        for (int right = k; right < arr.length; right++) {
            sum -= arr[right - k];
            sum += arr[right];
            if (sum > best) best = sum;
        }
        // The displayed judge constraints can exceed its int return type.
        // This adapter fails visibly rather than returning a wrapped answer.
        return Math.toIntExact(best);
    }
}
