package atlas.window;

import java.util.Arrays;

public final class MaximumAverageDemo {
    private MaximumAverageDemo() { }
    public static void main(String[] args) {
        int[] values = {8, -4, 9, 3, -2, 7};
        var best = MaximumAverageWindow.maximum(values, 3).orElseThrow();
        System.out.println("range = [" + best.start() + ", " + best.endExclusive() + ")");
        System.out.println("exact mean = " + best.sum() + "/" + best.length());
        System.out.println("display mean = " + best.asDouble());
        System.out.println("windows averaging at least 4 = "
                + MaximumAverageWindow.countAtLeast(values, 3, 4));
        System.out.println("centered truncated = "
                + Arrays.toString(MaximumAverageWindow.centeredTruncated(values, 1)));
    }
}
