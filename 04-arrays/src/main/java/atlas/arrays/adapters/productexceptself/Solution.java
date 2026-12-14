package atlas.arrays.adapters.productexceptself;

import atlas.arrays.ExcludingProducts;

/** Ordinary-instance official entry. Requires the retained atlas.arrays helper. */
public class Solution {
  public int[] productExceptSelf(int[] nums) {
    return ExcludingProducts.checkedInt(nums);
  }
}
