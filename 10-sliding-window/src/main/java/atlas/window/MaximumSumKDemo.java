package atlas.window;

public final class MaximumSumKDemo {
    private MaximumSumKDemo() { }
    public static void main(String[] args) {
        int[] values = {-5, 4, -1, 7, -8, 7};
        int width = 3;
        for (int start = 0; start <= values.length - width; start++) {
            long sum = 0;
            for (int offset = 0; offset < width; offset++) sum += values[start + offset];
            System.out.printf("[%d,%d) sum=%d%n", start, start + width, sum);
        }
        System.out.println("rolling=" + MaximumSumK.maximum(values, width).orElseThrow());
        System.out.println("recomputed=" + MaximumSumK.recomputedMaximum(values, width).orElseThrow());
        System.out.println("prefix=" + MaximumSumK.prefixMaximum(values, width).orElseThrow());
        System.out.println("all-negative=" + MaximumSumK.maximum(new int[]{-8, -2, -5}, 2).orElseThrow());
        System.out.println("no-window=" + MaximumSumK.maximum(new int[]{1, 2}, 3));
    }
}
