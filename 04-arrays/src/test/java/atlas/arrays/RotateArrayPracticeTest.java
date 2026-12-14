package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class RotateArrayPracticeTest {
  private interface Change {
    void apply(int[] a, int k);
  }

  private static final Change[] METHODS = {
    RotateArrayPractice::bySteps,
    RotateArrayPractice::byBuffer,
    RotateArrayPractice::byReversals,
    RotateArrayPractice::rotate
  };

  private static int[] expected(int[] a, int k) {
    List<Integer> list = new ArrayList<>();
    for (int v : a) list.add(v);
    Collections.rotate(list, k);
    return list.stream().mapToInt(Integer::intValue).toArray();
  }

  private static void all(int[] a, int k) {
    int[] answer = expected(a, k);
    for (Change m : METHODS) {
      int[] copy = a.clone();
      m.apply(copy, k);
      assertArrayEquals(answer, copy);
    }
  }

  @Test
  void bothOfficialExamples() {
    all(new int[] {1, 2, 3, 4, 5, 6, 7}, 3);
    all(new int[] {-1, -100, 3, 99}, 2);
  }

  @Test
  void exhaustiveTernaryInputs() {
    int cases = 0;
    for (int n = 1, limit = 3; n <= 7; n++, limit *= 3)
      for (int encoded = 0; encoded < limit; encoded++) {
        int[] a = new int[n];
        int x = encoded;
        for (int i = 0; i < n; i++) {
          a[i] = x % 3 - 1;
          x /= 3;
        }
        for (int k = 0; k <= 2 * n + 1; k++) all(a, k);
        cases++;
      }
    assertEquals(3279, cases);
  }

  @Test
  void seededFullIntPayloads() {
    Random r = new Random(189620);
    for (int i = 0; i < 3000; i++) {
      int[] a = r.ints(1 + r.nextInt(30)).toArray();
      all(a, r.nextInt(100001));
    }
  }

  @Test
  void officialMaximumDimensions() {
    int[] a = new int[100000];
    for (int i = 0; i < a.length; i++) a[i] = i % 2 == 0 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
    for (int k : new int[] {0, 1, 99999, 100000}) {
      int[] answer = expected(a, k);
      for (Change m :
          new Change[] {
            RotateArrayPractice::byBuffer,
            RotateArrayPractice::byReversals,
            RotateArrayPractice::rotate
          }) {
        int[] copy = a.clone();
        m.apply(copy, k);
        assertArrayEquals(answer, copy);
      }
    }
  }

  @Test
  void courseDistanceCanExceedOfficialBound() {
    all(new int[] {1, 2, 3, 4, 5, 6}, Integer.MAX_VALUE);
  }

  @Test
  void zeroDistanceAndMultiplesKeepOrder() {
    for (int k : new int[] {0, 4, 8, 100000}) all(new int[] {4, 3, 2, 1}, k);
  }

  @Test
  void allEqualAndRepeatedPayloads() {
    all(new int[] {7, 7, 7, 7, 7, 7}, 4);
    all(new int[] {2, 2, 1, 1, 2, 2}, 2);
  }

  @Test
  void negativeDistanceRejectsBeforeWrites() {
    for (Change m : METHODS) {
      int[] a = {1, 2, 3};
      assertThrows(IllegalArgumentException.class, () -> m.apply(a, -1));
      assertArrayEquals(new int[] {1, 2, 3}, a);
    }
  }

  @Test
  void nullRejects() {
    for (Change m : METHODS) assertThrows(NullPointerException.class, () -> m.apply(null, 0));
  }

  @Test
  void emptyIsNotAnOfficialInput() {
    for (Change m : METHODS)
      assertThrows(IllegalArgumentException.class, () -> m.apply(new int[0], 0));
  }

  @Test
  void singletonStillHasItsPayload() {
    for (int k : new int[] {0, 1, 100000, Integer.MAX_VALUE}) all(new int[] {Integer.MIN_VALUE}, k);
  }

  @Test
  void callerAliasSeesWrites() {
    for (Change m : METHODS) {
      int[] a = {1, 2, 3, 4, 5, 6};
      int[] alias = a;
      m.apply(a, 2);
      assertSame(a, alias);
      assertArrayEquals(new int[] {5, 6, 1, 2, 3, 4}, alias);
    }
  }
}
