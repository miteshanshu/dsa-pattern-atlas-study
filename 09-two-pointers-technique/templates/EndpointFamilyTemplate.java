public final class EndpointFamilyTemplate {
    private EndpointFamilyTemplate() {}

    /** Unit-spaced nonnegative int heights, no mutation, zero for fewer than two walls. */
    public static long maximumArea(int[] heights) {
        java.util.Objects.requireNonNull(heights, "heights");
        for (int height : heights)
            if (height < 0) throw new IllegalArgumentException("negative height");
        int left = 0, right = heights.length - 1;
        long best = 0;
        while (left < right) {
            long current = ((long) right - left) * Math.min(heights[left], heights[right]);
            if (current > best) best = current;
            // Record the widest remaining partner before retiring its shorter endpoint.
            if (heights[left] <= heights[right]) left++;
            else right--;
        }
        return best;
    }
}
