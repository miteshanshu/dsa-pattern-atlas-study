package atlas.sorting.heightmismatch;

public final class Solution {
    public int heightChecker(int[] heights) {
        java.util.Objects.requireNonNull(heights);
        for (int height : heights) if (height < 1 || height > 100)
            throw new IllegalArgumentException("height outside native range");
        int[] frequency = new int[101];
        for (int height : heights) frequency[height]++;
        int position = 0, mismatches = 0;
        for (int height = 1; height <= 100; height++) {
            for (int copy = 0; copy < frequency[height]; copy++)
                if (heights[position++] != height) mismatches++;
        }
        return mismatches;
    }
}
