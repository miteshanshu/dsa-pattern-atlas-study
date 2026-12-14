package atlas.sorting.adapters.mappedradix;

public class Solution {
    public int[] sortJumbled(int[] mapping, int[] nums) {
        int[] keys = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int remaining = nums[i], place = 1, key = 0;
            // Zero has one decimal digit, not an empty representation.
            do {
                key += mapping[remaining % 10] * place;
                remaining /= 10; place *= 10;
            } while (remaining != 0);
            keys[i] = key;
        }
        int[] indices = order(keys), result = new int[nums.length];
        for (int i = 0; i < result.length; i++) result[i] = nums[indices[i]];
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
