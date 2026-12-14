import java.util.Objects;

/** Independent Java 17 template, not a judge Solution class. */
public final class CertifiedRainColumns {
    private CertifiedRainColumns() {}

    public static long total(int[] height) {
        Objects.requireNonNull(height, "height");
        for (int value : height) if (value < 0) throw new IllegalArgumentException("negative height");
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        long total = 0;
        while (left <= right) {
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
            if (leftMax <= rightMax) {
                total += leftMax - height[left];
                left++;
            } else {
                total += rightMax - height[right];
                right--;
            }
        }
        return total;
    }
}
