package atlas.sorting;

import java.util.Arrays;

public final class MinimumSelectionDemo {
    private MinimumSelectionDemo() { }
    public static void main(String[] args) {
        int[] values = {4, 2, 3, 1};
        MinimumSelection.Trace trace = MinimumSelection.trace(values);
        for (MinimumSelection.Pass pass : trace.passes()) System.out.println(pass);
        System.out.println(Arrays.toString(values));
        System.out.println(trace.stats());
        var a = new MinimumSelection.Item(2, "a");
        var b = new MinimumSelection.Item(2, "b");
        var c = new MinimumSelection.Item(1, "c");
        var unstable = new MinimumSelection.Item[]{a, b, c};
        var stable = unstable.clone();
        MinimumSelection.swapItems(unstable);
        MinimumSelection.stableItems(stable);
        System.out.println("Distant swap: " + Arrays.toString(unstable));
        System.out.println("Stable shift: " + Arrays.toString(stable));
    }
}
