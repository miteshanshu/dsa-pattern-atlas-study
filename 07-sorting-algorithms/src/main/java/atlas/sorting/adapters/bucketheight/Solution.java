package atlas.sorting.adapters.bucketheight;
public class Solution {
    public int heightChecker(int[] heights) {
        int n = heights.length, buckets = 10;
        int[] starts = new int[buckets + 1];
        for (int height : heights) starts[(height - 1) / 10 + 1]++;
        for (int b = 1; b <= buckets; b++) starts[b] += starts[b - 1];
        int[] next = starts.clone(), expected = new int[n];
        for (int height : heights) expected[next[(height - 1) / 10]++] = height;
        for (int b = 0; b < buckets; b++) {
            for (int i = starts[b] + 1; i < starts[b + 1]; i++) {
                int key = expected[i], j = i;
                while (j > starts[b] && expected[j - 1] > key) {
                    expected[j] = expected[j - 1]; j--;
                }
                expected[j] = key;
            }
        }
        int mismatches = 0;
        for (int i = 0; i < n; i++) if (heights[i] != expected[i]) mismatches++;
        return mismatches;
    }
}
