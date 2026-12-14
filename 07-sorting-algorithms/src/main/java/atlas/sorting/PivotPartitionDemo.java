package atlas.sorting;

import java.util.Arrays;

public final class PivotPartitionDemo {
    private PivotPartitionDemo() { }
    public static void main(String[] args) {
        int[] values = {3, 1, 3, 5, 2, 3};
        var trace = PivotPartition.trace(values, PivotPartition.Policy.FIRST, 17);
        for (var step : trace.steps()) {
            System.out.println("range [" + step.lo() + ", " + step.hi() + ") pivot "
                    + step.band().pivot() + " equal [" + step.band().lessEnd() + ", "
                    + step.band().greaterStart() + ") " + step.after());
        }
        System.out.println(Arrays.toString(values));
        System.out.println(trace.work());
        int[] equal = new int[12]; Arrays.fill(equal, 7);
        System.out.println(PivotPartition.sort(equal, PivotPartition.Policy.MEDIAN_OF_THREE, 17));
    }
}
