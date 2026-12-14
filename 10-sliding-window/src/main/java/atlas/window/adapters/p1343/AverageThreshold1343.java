package atlas.window.adapters.p1343;

public final class AverageThreshold1343 {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        java.util.Objects.requireNonNull(arr, "arr");
        if (k <= 0 || k > arr.length) throw new IllegalArgumentException("invalid width");
        long required = (long) k * threshold;
        long sum = 0;
        for (int i = 0; i < k; i++) sum += arr[i];
        int count = sum >= required ? 1 : 0;
        for (int right = k; right < arr.length; right++) {
            sum -= arr[right - k];
            sum += arr[right];
            if (sum >= required) count++;
        }
        return count;
    }
}
