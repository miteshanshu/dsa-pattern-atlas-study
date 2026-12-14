package atlas.arrays.adapters.foursum;

import atlas.arrays.FourSums;
import java.util.ArrayList;
import java.util.List;

/** Retained ordinary-instance adapter. Requires FourSums on the classpath. */
public class Solution {
  public List<List<Integer>> fourSum(int[] nums, int target) {
    List<List<Integer>> answer = new ArrayList<>();
    for (FourSums.Quadruple q : FourSums.bySortingAndPointers(nums, target)) {
      answer.add(List.of(q.first(), q.second(), q.third(), q.fourth()));
    }
    return answer;
  }
}
