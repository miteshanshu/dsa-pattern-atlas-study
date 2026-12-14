package atlas.arrays;

import java.util.HashMap;
import java.util.Map;

/** Counts nonempty contiguous rectangular regions without changing the matrix. */
public final class TargetRectangles {
  private TargetRectangles() {}

  public static long count(int[][] matrix, long target) {
    int columns = RectangleSums.columnsOf(matrix);
    int rows = matrix.length;
    if (rows == 0 || columns == 0) return 0;
    boolean pairRows = rows <= columns;
    int shortSide = Math.min(rows, columns);
    int longSide = Math.max(rows, columns);
    long answer = 0;
    for (int start = 0; start < shortSide; start++) {
      long[] band = new long[longSide];
      for (int end = start; end < shortSide; end++) {
        for (int position = 0; position < longSide; position++) {
          int value = pairRows ? matrix[end][position] : matrix[position][end];
          band[position] = Math.addExact(band[position], value);
        }
        answer = Math.addExact(answer, countBand(band, target));
      }
    }
    return answer;
  }

  private static long countBand(long[] band, long target) {
    Map<Long, Long> frequency = new HashMap<>();
    frequency.put(0L, 1L);
    long prefix = 0;
    long matches = 0;
    for (long value : band) {
      prefix = Math.addExact(prefix, value);
      // An out-of-long-range mathematical difference cannot be a stored key.
      long wanted = prefix - target;
      boolean subtractionOverflow = ((prefix ^ target) & (prefix ^ wanted)) < 0;
      if (!subtractionOverflow) {
        matches = Math.addExact(matches, frequency.getOrDefault(wanted, 0L));
      }
      // Query first, then record. Otherwise target zero counts an empty span.
      frequency.put(prefix, Math.addExact(frequency.getOrDefault(prefix, 0L), 1L));
    }
    return matches;
  }
}
