class Solution {
    public int heightChecker(int[] heights) {
        int[] expected = heights.clone();
        for (int i = 0; i < expected.length - 1; i++) {
            int minimum = i;
            for (int j = i + 1; j < expected.length; j++)
                if (expected[j] < expected[minimum]) minimum = j;
            if (minimum != i) {
                int old = expected[i]; expected[i] = expected[minimum]; expected[minimum] = old;
            }
        }
        int different = 0;
        for (int i = 0; i < heights.length; i++) if (heights[i] != expected[i]) different++;
        return different;
    }
}
