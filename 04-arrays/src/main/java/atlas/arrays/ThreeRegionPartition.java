package atlas.arrays;

import java.util.Objects;

/** Three-class ordering, not a general sort of the outer regions. */
public final class ThreeRegionPartition {
  private ThreeRegionPartition() {}

  /** Equal keys occupy [equalStart,equalEnd); classification count excludes validation. */
  public record Result(int equalStart, int equalEnd, int classifications, int swapCalls) {}

  /** Checks all categories before any write. Two linear scans, constant auxiliary words. */
  public static Result sortColorsChecked(int[] values) {
    validateColors(values);
    return sortColorsPromised(values);
  }

  /**
   * Requires only 0,1,2. One classification loop, exactly n classifications. Null is rejected. A
   * violated domain may throw after earlier writes. Swap calls include self swaps. No stability
   * promise for associated records.
   */
  public static Result sortColorsPromised(int[] values) {
    Objects.requireNonNull(values, "values");
    int low = 0, scan = 0, high = values.length - 1;
    int inspections = 0, swaps = 0;
    while (scan <= high) {
      int color = values[scan];
      inspections++;
      switch (color) {
        case 0 -> {
          swap(values, low++, scan++);
          swaps++;
        }
        case 1 -> scan++;
        case 2 -> {
          // The incoming high item is unknown, so scan must stay here.
          swap(values, scan, high--);
          swaps++;
        }
        default -> throw new IllegalArgumentException("requires categories 0,1,2");
      }
    }
    return new Result(low, high + 1, inspections, swaps);
  }

  /** Linear count then rewrite. Invalid input leaves the whole array unchanged. */
  public static void sortColorsByCounts(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] counts = new int[3];
    for (int value : values) {
      if (value < 0 || value > 2) throw new IllegalArgumentException("requires categories 0,1,2");
      counts[value]++;
    }
    int out = 0;
    for (int color = 0; color < 3; color++) {
      for (int remaining = counts[color]; remaining > 0; remaining--) values[out++] = color;
    }
  }

  /** Adjacent insertion baseline: O(n squared) worst, O(n) best, O(1) extra. */
  public static void sortColorsByAdjacentInsertion(int[] values) {
    validateColors(values);
    for (int next = 1; next < values.length; next++) {
      int position = next;
      while (position > 0 && values[position] < values[position - 1]) {
        swap(values, position, position - 1);
        position--;
      }
    }
  }

  /**
   * Full signed-int pivot partition. Mutates the same array; pivot need not occur. Exactly n
   * classifications; O(n) time/O(1) extra. Outer regions are not sorted.
   */
  public static Result aroundPivot(int[] values, int pivot) {
    Objects.requireNonNull(values, "values");
    int low = 0, scan = 0, high = values.length - 1, inspections = 0, swaps = 0;
    while (scan <= high) {
      int order = Integer.compare(values[scan], pivot);
      inspections++;
      if (order < 0) {
        swap(values, low++, scan++);
        swaps++;
      } else if (order > 0) {
        swap(values, scan, high--);
        swaps++;
      } else scan++;
    }
    return new Result(low, high + 1, inspections, swaps);
  }

  /** One forward binary partition. Same returned reference, no within-group order guarantee. */
  public static int[] evensFirst(int[] values) {
    Objects.requireNonNull(values, "values");
    int firstOdd = 0;
    for (int scan = 0; scan < values.length; scan++) {
      // Works for negative odd numbers too; remainder == 1 would not.
      if ((values[scan] & 1) == 0) swap(values, firstOdd++, scan);
    }
    return values;
  }

  private static void validateColors(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int value : values) {
      if (value < 0 || value > 2) throw new IllegalArgumentException("requires categories 0,1,2");
    }
  }

  private static void swap(int[] values, int a, int b) {
    int saved = values[a];
    values[a] = values[b];
    values[b] = saved;
  }
}
