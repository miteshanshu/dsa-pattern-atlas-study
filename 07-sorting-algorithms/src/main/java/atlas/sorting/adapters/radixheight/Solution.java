package atlas.sorting.adapters.radixheight;

public class Solution {
    public int heightChecker(int[] heights) {
        int[] indices = order(heights);
        int count = 0;
        for (int i = 0; i < heights.length; i++) if (heights[i] != heights[indices[i]]) count++;
        return count;
    }
    private int[] order(int[] keys) {
        int[] indices = new int[keys.length], buffer = new int[keys.length];
        for (int i = 0; i < indices.length; i++) indices[i] = i;
        for (int shift = 0; shift < 32; shift += 8) {
            int[] cursor = new int[256];
            for (int i : indices) cursor[((keys[i] ^ Integer.MIN_VALUE) >>> shift) & 255]++;
            int start = 0;
            for (int d = 0; d < 256; d++) { int count = cursor[d]; cursor[d] = start; start += count; }
            for (int i : indices) buffer[cursor[((keys[i] ^ Integer.MIN_VALUE) >>> shift) & 255]++] = i;
            int[] swap = indices; indices = buffer; buffer = swap;
        }
        return indices;
    }
}
