package atlas.arrays.adapters.signarrange;

public class Solution {
  public int[] rearrangeArray(int[] nums) {
    int[] result = new int[nums.length];
    int positive = 0;
    int negative = 0;
    for (int value : nums) {
      if (value > 0) result[2 * positive++] = value;
      else result[2 * negative++ + 1] = value;
    }
    return result;
  }
}
