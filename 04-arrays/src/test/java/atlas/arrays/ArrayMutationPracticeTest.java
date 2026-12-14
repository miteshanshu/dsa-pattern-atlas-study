package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;
import org.junit.jupiter.api.Test;

class ArrayMutationPracticeTest {
  private List<Consumer<int[]>> zeroMethods() {
    return List.of(
        ArrayMutationPractice::duplicateZerosByShifting,
        ArrayMutationPractice::duplicateZerosWithCopy,
        ArrayMutationPractice::duplicateZerosBackward);
  }

  private List<ToIntFunction<int[]>> uniqueMethods() {
    return List.of(
        ArrayMutationPractice::uniqueByDeleting, ArrayMutationPractice::uniqueByCompaction);
  }

  private int[] zeroOracle(int[] input) {
    List<Integer> expanded = new ArrayList<>();
    for (int value : input) {
      expanded.add(value);
      if (value == 0) expanded.add(0);
    }
    return expanded.stream().limit(input.length).mapToInt(Integer::intValue).toArray();
  }

  private void checkZeros(int[] input) {
    int[] expected = zeroOracle(input);
    for (Consumer<int[]> f : zeroMethods()) {
      int[] actual = input.clone();
      f.accept(actual);
      assertArrayEquals(expected, actual);
    }
  }

  private void checkUnique(int[] sorted) {
    int[] expected = Arrays.stream(sorted).distinct().toArray();
    for (ToIntFunction<int[]> f : uniqueMethods()) {
      int[] actual = sorted.clone();
      int k = f.applyAsInt(actual);
      assertEquals(expected.length, k);
      assertArrayEquals(expected, Arrays.copyOf(actual, k));
    }
  }

  @Test
  void officialZeroExamples() {
    checkZeros(new int[] {1, 0, 2, 3, 0, 4, 5, 0});
    checkZeros(new int[] {1, 2, 3});
  }

  @Test
  void officialUniqueExamples() {
    checkUnique(new int[] {1, 1, 2});
    checkUnique(new int[] {0, 0, 1, 1, 1, 2, 2, 3, 3, 4});
  }

  @Test
  void emptyCourseExtensions() {
    checkZeros(new int[0]);
    checkUnique(new int[0]);
  }

  @Test
  void nullsReject() {
    for (Consumer<int[]> f : zeroMethods())
      assertThrows(NullPointerException.class, () -> f.accept(null));
    for (ToIntFunction<int[]> f : uniqueMethods())
      assertThrows(NullPointerException.class, () -> f.applyAsInt(null));
  }

  @Test
  void zeroAtTruncatedBoundaryAndSingletons() {
    for (int[] a :
        new int[][] {{0}, {7}, {1, 0}, {0, 1}, {1, 2, 0}, {0, 0, 1}, {1, 0, 0}, {0, 1, 0, 2}})
      checkZeros(a);
  }

  @Test
  void allZeroAndZeroFreeLengths() {
    for (int n = 0; n <= 200; n++) {
      checkZeros(new int[n]);
      int[] a = new int[n];
      Arrays.fill(a, 5);
      checkZeros(a);
    }
  }

  @Test
  void allTernaryArraysThroughLengthEight() {
    int count = 0;
    for (int n = 0; n <= 8; n++) {
      int limit = 1;
      for (int i = 0; i < n; i++) limit *= 3;
      for (int code = 0; code < limit; code++) {
        int[] a = new int[n];
        int c = code;
        for (int i = 0; i < n; i++) {
          a[i] = c % 3 - 1;
          c /= 3;
        }
        checkZeros(a);
        count++;
      }
    }
    assertEquals(9841, count);
  }

  @Test
  void seededFullIntZeroExpansion() {
    Random r = new Random(1089402);
    for (int t = 0; t < 5000; t++) {
      int[] a = new int[r.nextInt(90)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextInt(4) == 0 ? 0 : r.nextInt();
      checkZeros(a);
    }
  }

  @Test
  void zeroExpansionOfficialMaximumForEveryMethod() {
    for (int kind = 0; kind < 3; kind++) {
      int[] a = new int[10000];
      for (int i = 0; i < a.length; i++) a[i] = kind == 0 ? 0 : kind == 1 ? 9 : i % 10;
      checkZeros(a);
    }
  }

  @Test
  void sortedRunBoundariesAndExtrema() {
    for (int[] a :
        new int[][] {
          {1},
          {1, 1},
          {1, 2},
          {-1, -1, 0, 0, 1, 1},
          {Integer.MIN_VALUE, Integer.MIN_VALUE, 0, Integer.MAX_VALUE, Integer.MAX_VALUE}
        }) checkUnique(a);
  }

  @Test
  void everySortedTernaryArrayThroughLengthTwenty() {
    int count = 0;
    for (int n = 0; n <= 20; n++)
      for (int negative = 0; negative <= n; negative++)
        for (int zero = 0; zero <= n - negative; zero++) {
          int[] a = new int[n];
          Arrays.fill(a, 0, negative, -1);
          Arrays.fill(a, negative + zero, n, 1);
          checkUnique(a);
          count++;
        }
    assertEquals(1771, count);
  }

  @Test
  void seededSortedFullIntInputs() {
    Random r = new Random(26402);
    for (int t = 0; t < 5000; t++) {
      int[] a = new int[r.nextInt(90)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextInt(3) == 0 ? r.nextInt(5) - 2 : r.nextInt();
      Arrays.sort(a);
      checkUnique(a);
    }
  }

  @Test
  void unsortedInputRejectsBeforeAnyWrite() {
    for (ToIntFunction<int[]> f : uniqueMethods())
      for (int[] a : new int[][] {{2, 1}, {1, 1, 3, 2}, {Integer.MAX_VALUE, Integer.MIN_VALUE}}) {
        int[] before = a.clone();
        assertThrows(IllegalArgumentException.class, () -> f.applyAsInt(a));
        assertArrayEquals(before, a);
      }
  }

  @Test
  void uniquenessOfficialMaximumForEveryMethod() {
    int[] repeated = new int[30000];
    Arrays.fill(repeated, 100);
    checkUnique(repeated);
    int[] runs = new int[30000];
    for (int i = 0; i < runs.length; i++) runs[i] = -100 + i / 150;
    checkUnique(runs);
  }
}
