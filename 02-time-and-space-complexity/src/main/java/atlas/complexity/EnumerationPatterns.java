package atlas.complexity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/** Materialised output grows quickly. Use small inputs; no claim of bounded output memory. */
public final class EnumerationPatterns {
  private EnumerationPatterns() {}

  /** Distinct input values are required and checked. Empty input has one empty subset. */
  public static List<List<Integer>> subsets(int[] values) {
    requireDistinct(values);
    List<List<Integer>> result = new ArrayList<>();
    chooseSubset(values, 0, new ArrayList<>(), result);
    return result;
  }

  private static void chooseSubset(
      int[] values, int index, List<Integer> path, List<List<Integer>> result) {
    if (index == values.length) {
      result.add(new ArrayList<>(path));
      return;
    }
    chooseSubset(values, index + 1, path, result);
    path.add(values[index]);
    chooseSubset(values, index + 1, path, result);
    path.remove(path.size() - 1);
  }

  /** Distinct input values are required and checked. Empty input has one empty permutation. */
  public static List<List<Integer>> permutations(int[] values) {
    requireDistinct(values);
    List<List<Integer>> result = new ArrayList<>();
    choosePermutation(values, new boolean[values.length], new ArrayList<>(), result);
    return result;
  }

  private static void choosePermutation(
      int[] values, boolean[] used, List<Integer> path, List<List<Integer>> result) {
    if (path.size() == values.length) {
      result.add(new ArrayList<>(path));
      return;
    }
    for (int i = 0; i < values.length; i++) {
      if (used[i]) continue;
      used[i] = true;
      path.add(values[i]);
      choosePermutation(values, used, path, result);
      path.remove(path.size() - 1);
      used[i] = false;
    }
  }

  private static void requireDistinct(int[] values) {
    Objects.requireNonNull(values, "values");
    Set<Integer> seen = new HashSet<>();
    for (int value : values)
      if (!seen.add(value)) throw new IllegalArgumentException("values must be distinct");
  }
}
