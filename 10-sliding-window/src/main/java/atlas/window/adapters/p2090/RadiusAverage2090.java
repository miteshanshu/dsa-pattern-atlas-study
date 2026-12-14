package atlas.window.adapters.p2090;

public class RadiusAverage2090 {
    public int[] getAverages(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums, "nums");
        if (k < 0) throw new IllegalArgumentException("radius must be nonnegative");
        int[] result = new int[nums.length];
        java.util.Arrays.fill(result, -1);
        long width = 2L * k + 1;
        if (width > nums.length) return result;
        int length = (int) width;
        long sum = 0;
        for (int i = 0; i < length; i++) sum += nums[i];
        result[k] = (int) (sum / length);
        for (int right = length; right < nums.length; right++) {
            sum -= nums[right - length];
            sum += nums[right];
            result[right - k] = (int) (sum / length);
        }
        return result;
    }
}
