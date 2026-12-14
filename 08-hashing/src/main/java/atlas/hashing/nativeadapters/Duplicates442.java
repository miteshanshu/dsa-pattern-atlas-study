package atlas.hashing.nativeadapters;

import java.util.ArrayList;
import java.util.List;

public class Duplicates442 {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> answer = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int value = Math.abs(nums[i]);
            int slot = value - 1;
            if (nums[slot] < 0) answer.add(value);
            else nums[slot] = -nums[slot];
        }
        // The official range is positive. Restore it without an extra array.
        for (int i = 0; i < nums.length; i++) nums[i] = Math.abs(nums[i]);
        return answer;
    }
}
