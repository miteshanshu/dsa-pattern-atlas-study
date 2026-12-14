package atlas.arrays.adapters.warmerdays;

/** Ordinary instance judge entry; include the linked core dependency. */
public class Solution {
  public int[] dailyTemperatures(int[] temperatures) {
    return atlas.arrays.WarmerDays.firstWarmer(temperatures);
  }
}
