package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class MoveZeroesPracticeTest {
  @Test
  void officialFirstExample() {
    check(new int[] {0, 1, 0, 3, 12});
  }

  @Test
  void officialSecondExample() {
    check(new int[] {0});
  }

  @Test
  void extensionsEmptyAndNonzeroSingleton() {
    check(new int[] {});
    check(new int[] {-8});
  }

  @Test
  void alreadyCompactedAndNoZeroInputs() {
    for (int[] a : new int[][] {{3, 2, 1}, {3, 2, 0, 0}, {0, 0, 0}, {1, 0}, {0, 1}}) check(a);
  }

  @Test
  void repeatedRetainedValuesAndSigns() {
    check(new int[] {0, 2, 2, 0, -1, -1, 0, 2});
  }

  @Test
  void extremesDoNotNeedPayloadArithmetic() {
    check(new int[] {0, Integer.MIN_VALUE, 0, Integer.MAX_VALUE, -1});
  }

  @Test
  void nullRejectedByEveryAlternative() {
    assertThrows(NullPointerException.class, () -> MoveZeroesPractice.byShifting(null));
    assertThrows(NullPointerException.class, () -> MoveZeroesPractice.byBuffer(null));
    assertThrows(NullPointerException.class, () -> MoveZeroesPractice.bySwapping(null));
    assertThrows(NullPointerException.class, () -> MoveZeroesPractice.moveZeroes(null));
  }

  @Test
  void exhaustiveTernaryArraysThroughNine() {
    int cases = 1, checked = 0;
    for (int n = 0; n <= 9; n++) {
      for (int code = 0; code < cases; code++) {
        int[] a = new int[n];
        int digits = code;
        for (int i = 0; i < n; i++) {
          a[i] = digits % 3 - 1;
          digits /= 3;
        }
        check(a);
        checked++;
      }
      cases *= 3;
    }
    assertEquals(29524, checked);
  }

  @Test
  void seededFullIntArrays() {
    Random r = new Random(2832026);
    for (int turn = 0; turn < 2000; turn++) {
      int[] a = new int[r.nextInt(140)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextBoolean() ? 0 : r.nextInt();
      check(a);
    }
  }

  @Test
  void officialMaximumAndLargerLinearExtension() {
    for (int n : new int[] {10000, 200000}) {
      int[] a = new int[n];
      for (int i = 0; i < n; i++) a[i] = i % 2 == 0 ? 0 : i;
      int[] expected = oracle(a), b = a.clone(), c = a.clone(), d = a.clone();
      MoveZeroesPractice.moveZeroes(b);
      MoveZeroesPractice.bySwapping(c);
      MoveZeroesPractice.byBuffer(d);
      assertArrayEquals(expected, b);
      assertArrayEquals(expected, c);
      assertArrayEquals(expected, d);
    }
  }

  @Test
  void callerAliasRetainsObjectAndFullLength() {
    int[] a = {0, 8, 0, 2}, alias = a;
    MoveZeroesPractice.moveZeroes(a);
    assertSame(a, alias);
    assertEquals(4, alias.length);
    assertArrayEquals(new int[] {8, 2, 0, 0}, alias);
  }

  @Test
  void stabilityAndCompleteTailAreObservableRequirements() {
    int[] a = {0, 5, 7, 0, 3};
    MoveZeroesPractice.moveZeroes(a);
    assertArrayEquals(new int[] {5, 7, 3, 0, 0}, a);
    assertFalse(Arrays.equals(a, new int[] {3, 5, 7, 0, 0}));
    assertFalse(Arrays.equals(a, new int[] {5, 7, 3, 0, 3}));
  }

  private static int[] oracle(int[] a) {
    List<Integer> list = new ArrayList<>();
    for (int x : a) if (x != 0) list.add(x);
    int[] out = new int[a.length];
    for (int i = 0; i < list.size(); i++) out[i] = list.get(i);
    return out;
  }

  private static void check(int[] a) {
    int[] expected = oracle(a), b = a.clone(), c = a.clone(), d = a.clone(), e = a.clone();
    MoveZeroesPractice.byShifting(b);
    MoveZeroesPractice.byBuffer(c);
    MoveZeroesPractice.bySwapping(d);
    MoveZeroesPractice.moveZeroes(e);
    assertArrayEquals(expected, b);
    assertArrayEquals(expected, c);
    assertArrayEquals(expected, d);
    assertArrayEquals(expected, e);
    MoveZeroesPractice.moveZeroes(e);
    assertArrayEquals(expected, e);
  }
}
