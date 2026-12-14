package atlas.sorting.nativeadapters;

import java.util.Arrays;
public class Heights1051 {
    public int heightChecker(int[] heights) {
        int[] ordered = heights.clone();
        Arrays.sort(ordered);
        int mismatches = 0;
        for (int i = 0; i < heights.length; i++)
            if (heights[i] != ordered[i]) mismatches++;
        return mismatches;
    }
}
