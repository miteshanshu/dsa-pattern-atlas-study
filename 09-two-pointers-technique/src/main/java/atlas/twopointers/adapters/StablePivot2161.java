package atlas.twopointers.adapters;

public final class StablePivot2161 {
    public int[] pivotArray(int[] nums, int pivot) {
        int less = 0, equal = 0;
        for (int value : nums) {
            if (value < pivot) less++;
            else if (value == pivot) equal++;
        }
        int[] out = new int[nums.length];
        int left = 0, middle = less, right = less + equal;
        for (int value : nums) {
            if (value < pivot) out[left++] = value;
            else if (value == pivot) out[middle++] = value;
            else out[right++] = value;
        }
        return out;
    }
}
