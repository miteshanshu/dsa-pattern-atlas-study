package atlas.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Values occurring strictly more than floor(n/3) times, returned once in ascending order. */
public final class ThirdMajorities {
  private ThirdMajorities() {}

  /** O(n squared) time, O(1) auxiliary storage apart from at most two returned values. */
  public static List<Integer> byRescanning(int[] values) {
    Objects.requireNonNull(values, "values");
    List<Integer> result = new ArrayList<>(2);
    for (int value : values) {
      if (result.contains(value)) continue;
      int copies = 0;
      for (int item : values) if (item == value) copies++;
      if (copies > values.length / 3) result.add(value);
    }
    result.sort(Integer::compare);
    return result;
  }

  /** Expected O(n) time under suitable hash dispersion; O(d) auxiliary storage. */
  public static List<Integer> byFrequency(int[] values) {
    Objects.requireNonNull(values, "values");
    Map<Integer, Integer> counts = new HashMap<>();
    for (int value : values) counts.put(value, counts.getOrDefault(value, 0) + 1);
    List<Integer> result = new ArrayList<>(2);
    for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
      if (entry.getValue() > values.length / 3) result.add(entry.getKey());
    }
    result.sort(Integer::compare);
    return result;
  }

  /** O(n) time, O(1) auxiliary storage; unequal triples cancel, then candidates verify. */
  public static List<Integer> majorityElement(int[] values) {
    Objects.requireNonNull(values, "values");
    int first = 0;
    int second = 0;
    int firstBalance = 0;
    int secondBalance = 0;
    for (int value : values) {
      // Match live candidates before filling vacancies, or the two slots can duplicate.
      if (firstBalance > 0 && value == first) {
        firstBalance++;
      } else if (secondBalance > 0 && value == second) {
        secondBalance++;
      } else if (firstBalance == 0) {
        first = value;
        firstBalance = 1;
      } else if (secondBalance == 0) {
        second = value;
        secondBalance = 1;
      } else {
        firstBalance--;
        secondBalance--;
      }
    }
    int firstCopies = 0;
    int secondCopies = 0;
    for (int value : values) {
      if (firstBalance > 0 && value == first) firstCopies++;
      else if (secondBalance > 0 && value == second) secondCopies++;
    }
    List<Integer> result = new ArrayList<>(2);
    if (firstBalance > 0 && firstCopies > values.length / 3) result.add(first);
    if (secondBalance > 0 && secondCopies > values.length / 3) result.add(second);
    result.sort(Integer::compare);
    return result;
  }
}
