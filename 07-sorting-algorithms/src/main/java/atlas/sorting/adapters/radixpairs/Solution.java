package atlas.sorting.adapters.radixpairs;

public class Solution {
    public int reversePairs(int[] nums) {
        int[] indices = order(nums), sorted = new int[nums.length];
        for (int i = 0; i < sorted.length; i++) sorted[i] = nums[indices[i]];
        int[] tree = new int[nums.length + 1];
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            int low = 0, high = sorted.length;
            long threshold = 2L * nums[i];
            // Upper bound: count sorted coordinates <= twice the current value.
            while (low < high) { int mid = low + (high - low) / 2; if (sorted[mid] <= threshold) low = mid + 1; else high = mid; }
            int atMost = 0;
            for (int p = low; p > 0; p -= p & -p) atMost += tree[p];
            result += i - atMost;
            low = 0; high = sorted.length;
            while (low < high) { int mid = low + (high - low) / 2; if (sorted[mid] < nums[i]) low = mid + 1; else high = mid; }
            for (int p = low + 1; p < tree.length; p += p & -p) tree[p]++;
        }
        return result;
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
