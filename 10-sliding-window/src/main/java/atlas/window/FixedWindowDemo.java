package atlas.window;

import java.util.Arrays;

public final class FixedWindowDemo {
    private FixedWindowDemo() { }
    public static void main(String[] args) {
        int[] values = {1, 2, 1, 3, -2, 3};
        System.out.println(Arrays.toString(FixedWindow.sums(values, 3)));
        for (FixedWindow.Window window : FixedWindow.statistics(values, 3)) {
            System.out.println(window);
        }
        System.out.println("Best distinct sum: " + FixedWindow.maximumDistinctSum(values, 3));
    }
}
