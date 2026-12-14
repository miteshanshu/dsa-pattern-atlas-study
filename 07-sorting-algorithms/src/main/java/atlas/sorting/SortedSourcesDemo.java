package atlas.sorting;

import java.util.Arrays;

public final class SortedSourcesDemo {
    private SortedSourcesDemo() { }
    public static void main(String[] args) {
        int[][] rows = {{-3, 2, 2}, {}, {-3, 0, 7}, {2}};
        System.out.println(Arrays.toString(SortedSources.heapMerge(rows)));
        for (var step : SortedSources.trace(rows).steps()) System.out.println(step);
        System.out.println("Input unchanged: " + Arrays.deepToString(rows));
    }
}
