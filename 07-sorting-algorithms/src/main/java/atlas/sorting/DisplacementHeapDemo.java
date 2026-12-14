package atlas.sorting;

import java.util.Arrays;

public final class DisplacementHeapDemo {
    private DisplacementHeapDemo() { }
    public static void main(String[] args) {
        int[] input = {6, 5, 3, 2, 8, 10, 9};
        System.out.println("Stable displacement promise: " + DisplacementHeap.hasStableDisplacementAtMost(input, 3));
        for (var step : DisplacementHeap.trace(input, 3).steps()) System.out.println(step);
        System.out.println("Sorted copy: " + Arrays.toString(DisplacementHeap.sortedCopy(input, 3)));
        System.out.println("Original: " + Arrays.toString(input));
    }
}
