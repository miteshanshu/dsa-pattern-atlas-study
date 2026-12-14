package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.ToIntFunction;
import org.junit.jupiter.api.Test;

class BoundedDuplicatesPracticeTest {
  private static final List<ToIntFunction<int[]>> METHODS =
      List.of(
          BoundedDuplicatesPractice::byDeleting,
          BoundedDuplicatesPractice::byRunCount,
          BoundedDuplicatesPractice::atMostTwo);

  private static int[] expected(int[] a) {
    List<Integer> out = new ArrayList<>();
    for (int value : a) {
      int seen = 0;
      for (int kept : out) if (kept == value) seen++;
      if (seen < 2) out.add(value);
    }
    return out.stream().mapToInt(Integer::intValue).toArray();
  }

  private static void check(int[] a) {
    int[] answer = expected(a);
    for (ToIntFunction<int[]> method : METHODS) {
      int[] copy = a.clone();
      int k = method.applyAsInt(copy);
      assertEquals(answer.length, k);
      assertArrayEquals(answer, Arrays.copyOf(copy, k));
    }
  }

  @Test
  void allSortedFiveValueMultiplicityCombinationsThroughLengthTwelve() {
    enumerate(new int[12], 0, 0);
  }

  private static void enumerate(int[] storage, int used, int minimum) {
    check(Arrays.copyOf(storage, used));
    if (used == storage.length) return;
    for (int next = minimum; next < 5; next++) {
      storage[used] = next - 2;
      enumerate(storage, used + 1, next);
    }
  }

  @Test
  void bothOfficialExamples() {
    check(new int[] {1, 1, 1, 2, 2, 3});
    check(new int[] {0, 0, 1, 1, 1, 1, 2, 3, 3});
  }

  @Test
  void fullIntBoundariesAndAllEqual() {
    check(
        new int[] {
          Integer.MIN_VALUE,
          Integer.MIN_VALUE,
          Integer.MIN_VALUE,
          0,
          0,
          Integer.MAX_VALUE,
          Integer.MAX_VALUE,
          Integer.MAX_VALUE
        });
    check(new int[] {4, 4, 4, 4, 4});
  }

  @Test
  void emptySingletonAndFirstTwoCopies() {
    check(new int[] {});
    check(new int[] {1});
    check(new int[] {1, 1});
    check(new int[] {1, 2});
    check(new int[] {1, 1, 2, 2, 2, 3});
  }

  @Test
  void seededSortedInputs() {
    Random r = new Random(80408);
    for (int t = 0; t < 1000; t++) {
      int[] a = new int[r.nextInt(100)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextBoolean() ? r.nextInt(9) - 4 : r.nextInt();
      Arrays.sort(a);
      check(a);
    }
  }

  @Test
  void allMethodsRejectNullAndLateDescendingBeforeWrites() {
    for (ToIntFunction<int[]> m : METHODS) {
      assertThrows(NullPointerException.class, () -> m.applyAsInt(null));
      int[] a = {1, 1, 1, 2, 2, 0}, before = a.clone();
      assertThrows(IllegalArgumentException.class, () -> m.applyAsInt(a));
      assertArrayEquals(before, a);
    }
  }

  @Test
  void retainedPrefixNotOriginalReadMinusTwo() {
    check(new int[] {1, 1, 1, 2, 2, 2, 3, 3, 3});
    assertEquals(6, BoundedDuplicatesPractice.atMostTwo(new int[] {1, 1, 1, 2, 2, 2, 3, 3, 3}));
  }

  @Test
  void maximumOfficialFixtures() {
    int[] all = new int[30000];
    for (ToIntFunction<int[]> m : METHODS) {
      int[] a = all.clone();
      assertEquals(2, m.applyAsInt(a));
    }
    int[] runs = new int[30000];
    for (int i = 0; i < runs.length; i++) runs[i] = i / 3 - 5000;
    assertEquals(20000, BoundedDuplicatesPractice.atMostTwo(runs));
  }

  @Test
  void largeLinearCourseExtension() {
    int[] a = new int[200000];
    for (int i = 0; i < a.length; i++) a[i] = i / 4;
    assertEquals(100000, BoundedDuplicatesPractice.atMostTwo(a));
    for (int i = 0; i < 100000; i++) assertEquals(i / 2, a[i]);
  }
}
