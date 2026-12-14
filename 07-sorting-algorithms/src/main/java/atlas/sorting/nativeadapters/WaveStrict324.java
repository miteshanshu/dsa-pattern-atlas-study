package atlas.sorting.nativeadapters;

import java.util.Arrays;

public class WaveStrict324 {
    public void wiggleSort(int[] nums) {
        int[] ordered = nums.clone();
        Arrays.sort(ordered);
        int low = (nums.length - 1) / 2, high = nums.length - 1;
        for (int i = 0; i < nums.length; i++) {
            nums[i] = ordered[(i & 1) == 0 ? low-- : high--];
        }
    }
}
