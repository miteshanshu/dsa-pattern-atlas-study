package atlas.arrays;

import java.util.ArrayList;
import java.util.Objects;

/** Merge unique ascending id rows, combining equal ids without mutating or aliasing input rows. */
public final class IdValueMerge {
  private IdValueMerge() {}

  public static int[][] combine(int[][] left, int[][] right) {
    validate(left);
    validate(right);
    ArrayList<int[]> output = new ArrayList<>();
    int i = 0, j = 0;
    while (i < left.length && j < right.length) {
      if (left[i][0] < right[j][0]) output.add(left[i++].clone());
      else if (left[i][0] > right[j][0]) output.add(right[j++].clone());
      else {
        output.add(new int[] {left[i][0], Math.addExact(left[i][1], right[j][1])});
        i++;
        j++;
      }
    }
    while (i < left.length) output.add(left[i++].clone());
    while (j < right.length) output.add(right[j++].clone());
    return output.toArray(int[][]::new);
  }

  private static void validate(int[][] rows) {
    Objects.requireNonNull(rows, "rows");
    for (int i = 0; i < rows.length; i++) {
      Objects.requireNonNull(rows[i], "row");
      if (rows[i].length != 2) throw new IllegalArgumentException("id/value pair required");
      if (i > 0 && rows[i - 1][0] >= rows[i][0]) {
        throw new IllegalArgumentException("unique ascending ids required");
      }
    }
  }
}
