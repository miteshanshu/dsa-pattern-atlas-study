/** Official valid inputs: 1..100 heights, length 1..100. */
class Solution {
    public int heightChecker(int[] heights) {
        int[] expected = heights.clone();
        int bound = expected.length - 1;
        while (bound > 0) {
            int lastExchange = 0;
            for (int j = 0; j < bound; j++) {
                if (expected[j] > expected[j + 1]) {
                    int value = expected[j];
                    expected[j] = expected[j + 1];
                    expected[j + 1] = value;
                    lastExchange = j;
                }
            }
            bound = lastExchange;
        }
        int mismatches = 0;
        for (int i = 0; i < heights.length; i++) {
            if (heights[i] != expected[i]) mismatches++;
        }
        return mismatches;
    }
}
