package atlas.twopointers;

import java.util.Arrays;

public final class RunningRainWaterDemo {
    private RunningRainWaterDemo() {}
    public static void main(String[] args) {
        int[] height = {4, 2, 0, 3, 2, 5};
        System.out.println("rescan " + RunningRainWater.rescan(height));
        System.out.println("prefix " + RunningRainWater.prefixSuffix(height));
        System.out.println("pointers " + RunningRainWater.twoPointers(height));
        System.out.println("peak " + RunningRainWater.splitAtPeak(height));
        System.out.println("depths " + Arrays.toString(RunningRainWater.depths(height)));
        System.out.println("unchanged " + Arrays.toString(height));
        System.out.println("wide " + RunningRainWater.twoPointers(new int[] {Integer.MAX_VALUE, 0, 0, Integer.MAX_VALUE}).volume());
        trace(height);
    }
    private static void trace(int[] height) {
        int left = 0, right = height.length - 1, lm = 0, rm = 0;
        long total = 0;
        while (left <= right) {
            lm = Math.max(lm, height[left]); rm = Math.max(rm, height[right]);
            boolean fromLeft = lm <= rm;
            int index = fromLeft ? left : right;
            int depth = (fromLeft ? lm : rm) - height[index];
            total += depth;
            System.out.printf("l=%d r=%d L=%d R=%d settle=%d depth=%d total=%d%n", left, right, lm, rm, index, depth, total);
            if (fromLeft) left++; else right--;
        }
    }
}
