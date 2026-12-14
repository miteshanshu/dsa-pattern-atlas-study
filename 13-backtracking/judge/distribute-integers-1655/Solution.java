import java.util.Arrays;

/** Exact judge adapter: serve the largest customer first, and skip a value whose remaining count equals one already tried at the same step. */
class Solution {
    public boolean canDistribute(int[] nums, int[] quantity) {
        int[] counts = new int[1001];
        for (int value : nums) counts[value]++;
        int[] bins = new int[1000];
        int size = 0;
        for (int value = 1; value <= 1000; value++) if (counts[value] > 0) bins[size++] = counts[value];
        int[] need = quantity.clone();
        Arrays.sort(need);
        for (int i = 0; i < need.length / 2; i++) {
            int swap = need[i];
            need[i] = need[need.length - 1 - i];
            need[need.length - 1 - i] = swap;
        }
        return assign(bins, size, need, 0);
    }

    private boolean assign(int[] bins, int size, int[] need, int index) {
        if (index == need.length) return true;
        int previous = -1;
        for (int b = 0; b < size; b++) {
            if (bins[b] < need[index]) continue;
            if (bins[b] == previous) continue;
            previous = bins[b];
            bins[b] -= need[index];
            if (assign(bins, size, need, index + 1)) {
                bins[b] += need[index];
                return true;
            }
            bins[b] += need[index];
        }
        return false;
    }
}
