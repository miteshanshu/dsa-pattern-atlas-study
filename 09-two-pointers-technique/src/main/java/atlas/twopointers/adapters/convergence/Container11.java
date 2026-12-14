package atlas.twopointers.adapters.convergence;

public final class Container11 {
    public int maxArea(int[] height) {
        java.util.Objects.requireNonNull(height, "height");
        for (int value : height) if (value < 0) throw new IllegalArgumentException("negative height");
        int left = 0, right = height.length - 1;
        long best = 0;
        while (left < right) {
            best = Math.max(best, (long) Math.min(height[left], height[right]) * (right - left));
            if (height[left] <= height[right]) left++;
            else right--;
        }
        return Math.toIntExact(best);
    }
}
