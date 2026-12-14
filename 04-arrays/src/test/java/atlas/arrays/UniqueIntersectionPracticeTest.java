package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.BiFunction;
import org.junit.jupiter.api.Test;

class UniqueIntersectionPracticeTest {
  private static final List<BiFunction<int[], int[], int[]>> METHODS =
      List.of(UniqueIntersectionPractice::byScanning, UniqueIntersectionPractice::intersection);

  private static int[] expected(int[] first, int[] second) {
    List<Integer> out = new ArrayList<>();
    for (int value : second) {
      boolean in = false, old = false;
      for (int x : first) if (x == value) in = true;
      for (int x : out) if (x == value) old = true;
      if (in && !old) out.add(value);
    }
    return out.stream().mapToInt(Integer::intValue).toArray();
  }

  private static void check(int[] a, int[] b) {
    int[] answer = expected(a, b);
    for (BiFunction<int[], int[], int[]> m : METHODS) {
      int[] x = a.clone(), y = b.clone(), out = m.apply(x, y);
      assertArrayEquals(answer, out);
      assertArrayEquals(a, x);
      assertArrayEquals(b, y);
      assertNotSame(x, out);
      assertNotSame(y, out);
    }
  }

  @Test
  void allBinaryPairsThroughLengthFive() {
    List<int[]> arrays = new ArrayList<>();
    for (int n = 0; n <= 5; n++)
      for (int c = 0; c < (1 << n); c++) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = (c >> i) & 1;
        arrays.add(a);
      }
    for (int[] a : arrays) for (int[] b : arrays) check(a, b);
    assertEquals(63, arrays.size());
  }

  @Test
  void bothOfficialExamplesInSecondEncounterOrder() {
    check(new int[] {1, 2, 2, 1}, new int[] {2, 2});
    check(new int[] {4, 9, 5}, new int[] {9, 4, 9, 8, 4});
    assertArrayEquals(
        new int[] {9, 4},
        UniqueIntersectionPractice.intersection(new int[] {4, 9, 5}, new int[] {9, 4, 9, 8, 4}));
  }

  @Test
  void seededFullIntAndRepeatedValues() {
    Random r = new Random(349408);
    for (int t = 0; t < 2000; t++) {
      int[] a = new int[r.nextInt(70)], b = new int[r.nextInt(70)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextBoolean() ? r.nextInt(11) - 5 : r.nextInt();
      for (int i = 0; i < b.length; i++) b[i] = r.nextBoolean() ? r.nextInt(11) - 5 : r.nextInt();
      check(a, b);
    }
  }

  @Test
  void emptyDisjointAndEveryValueRepeated() {
    check(new int[] {}, new int[] {});
    check(new int[] {1}, new int[] {});
    check(new int[] {1, 2}, new int[] {3, 4});
    check(new int[] {2, 2, 2}, new int[] {2, 2});
  }

  @Test
  void signedExtremesAndZero() {
    check(
        new int[] {Integer.MIN_VALUE, 0, Integer.MAX_VALUE},
        new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, 0});
  }

  @Test
  void sameArrayMayBeBothReadOnlyInputs() {
    int[] a = {2, 1, 2, 3, 1};
    for (BiFunction<int[], int[], int[]> m : METHODS) {
      assertArrayEquals(new int[] {2, 1, 3}, m.apply(a, a));
      assertArrayEquals(new int[] {2, 1, 2, 3, 1}, a);
    }
  }

  @Test
  void nullEitherInputRejectsWithoutChangingOther() {
    for (BiFunction<int[], int[], int[]> m : METHODS) {
      int[] a = {2, 1, 2};
      assertThrows(NullPointerException.class, () -> m.apply(null, a));
      assertThrows(NullPointerException.class, () -> m.apply(a, null));
      assertArrayEquals(new int[] {2, 1, 2}, a);
    }
  }

  @Test
  void allEmptyResultsAndNonemptyResultsAreFresh() {
    for (BiFunction<int[], int[], int[]> m : METHODS) {
      assertNotSame(m.apply(new int[] {1}, new int[] {2}), m.apply(new int[] {1}, new int[] {2}));
      int[] a = {1};
      int[] x = m.apply(a, a), y = m.apply(a, a);
      assertNotSame(x, y);
      x[0] = 3;
      assertArrayEquals(new int[] {1}, y);
    }
  }

  @Test
  void maximumOfficialAndLargeLinearFixtures() {
    int[] a = new int[1000], b = new int[1000];
    for (int i = 0; i < 1000; i++) {
      a[i] = i;
      b[i] = 999 - i;
    }
    check(a, b);
    int[] large = new int[200000];
    for (int i = 0; i < large.length; i++) large[i] = i;
    int[] result = UniqueIntersectionPractice.intersection(large, large);
    assertArrayEquals(large, result);
    assertNotSame(large, result);
  }
}
