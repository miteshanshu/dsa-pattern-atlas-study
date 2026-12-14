package atlas.sorting.nativeadapters;

public class QuickRank215 {
    public int findKthLargest(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums, "nums");
        if (k < 1 || k > nums.length) throw new IllegalArgumentException("invalid rank");
        int target = nums.length - k, lo = 0, hi = nums.length;
        while (lo < hi) {
            int pivot = nums[java.util.concurrent.ThreadLocalRandom.current().nextInt(lo, hi)];
            int lt = lo, i = lo, gt = hi;
            while (i < gt) {
                if (nums[i] < pivot) swap(nums, lt++, i++);
                else if (nums[i] > pivot) swap(nums, i, --gt);
                else i++;
            }
            if (target < lt) hi = lt;
            else if (target >= gt) lo = gt;
            else return nums[target];
        }
        throw new AssertionError();
    }
    private static void swap(int[] a, int i, int j) {
        int value = a[i]; a[i] = a[j]; a[j] = value;
    }
}
