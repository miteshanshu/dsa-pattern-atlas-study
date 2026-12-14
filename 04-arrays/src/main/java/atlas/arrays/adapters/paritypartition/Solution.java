package atlas.arrays.adapters.paritypartition;

public class Solution {
  public int[] sortArrayByParity(int[] nums) {
    int nextEven = 0;
    for (int read = 0; read < nums.length; read++) {
      if ((nums[read] & 1) == 0) {
        int held = nums[nextEven];
        nums[nextEven++] = nums[read];
        nums[read] = held;
      }
    }
    return nums;
  }
}
