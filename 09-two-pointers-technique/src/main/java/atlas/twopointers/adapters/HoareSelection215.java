package atlas.twopointers.adapters;

import java.util.concurrent.ThreadLocalRandom;

public final class HoareSelection215 {
    public int findKthLargest(int[] nums, int k) {
        int wanted = nums.length - k;
        int from = 0, to = nums.length;
        while (to - from > 1) {
            int chosen = ThreadLocalRandom.current().nextInt(from, to);
            swap(nums, from, chosen);
            int pivot = nums[from];
            int left = from - 1, right = to;
            while (true) {
                do { left++; } while (nums[left] < pivot);
                do { right--; } while (nums[right] > pivot);
                if (left >= right) break;
                swap(nums, left, right);
            }
            int cut = right + 1;
            if (wanted < cut) to = cut;
            else from = cut;
        }
        return nums[from];
    }
    private void swap(int[] a, int i, int j) {
        int saved = a[i]; a[i] = a[j]; a[j] = saved;
    }
}
