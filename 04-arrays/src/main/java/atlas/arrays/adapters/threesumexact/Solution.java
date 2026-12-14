package atlas.arrays.adapters.threesumexact;

import atlas.arrays.ThreeSums;
import java.util.List;

public class Solution {
  public List<List<Integer>> threeSum(int[] nums) {
    return ThreeSums.bySortingAndPointers(nums, 0).stream()
        .map(t -> List.of(t.first(), t.second(), t.third()))
        .toList();
  }
}
