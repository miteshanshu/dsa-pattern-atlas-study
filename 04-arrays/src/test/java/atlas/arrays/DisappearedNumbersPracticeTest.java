package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DisappearedNumbersPracticeTest {
  private static List<Integer> oracle(int[] a) {
    List<Integer> result = new ArrayList<>();
    for (int x = 1; x <= a.length; x++) {
      boolean found = false;
      for (int v : a) if (v == x) found = true;
      if (!found) result.add(x);
    }
    return result;
  }

  private static void check(int[] a, List<Integer> expected, boolean baseline) {
    int[] saved = a.clone();
    if (baseline) assertEquals(expected, DisappearedNumbersPractice.byScanning(a));
    assertEquals(expected, DisappearedNumbersPractice.byPresence(a));
    assertArrayEquals(saved, a);
    int[] work = a.clone();
    assertEquals(expected, DisappearedNumbersPractice.findDisappearedNumbers(work));
    int[] sorted = a.clone();
    Arrays.sort(sorted);
    int[] after = work.clone();
    Arrays.sort(after);
    assertArrayEquals(sorted, after);
    for (int value : a) assertEquals(value, work[value - 1]);
  }

  @Test
  void officialExamples() {
    check(new int[] {4, 3, 2, 7, 8, 2, 3, 1}, List.of(5, 6), true);
    check(new int[] {1, 1}, List.of(2), true);
  }

  @Test
  void emptyCourseExtension() {
    check(new int[0], List.of(), true);
  }

  @Test
  void singleton() {
    check(new int[] {1}, List.of(), true);
  }

  @Test
  void allSame() {
    check(new int[] {3, 3, 3, 3, 3}, List.of(1, 2, 4, 5), true);
  }

  @Test
  void reverseCompleteRange() {
    check(new int[] {5, 4, 3, 2, 1}, List.of(), true);
  }

  @Test
  void repeatedResidentTerminates() {
    check(new int[] {2, 2, 2, 2}, List.of(1, 3, 4), true);
  }

  @Test
  void exhaustiveAllDomainsThroughLengthSix() {
    int count = 0;
    check(new int[0], List.of(), true);
    count++;
    for (int n = 1; n <= 6; n++) {
      int total = 1;
      for (int i = 0; i < n; i++) total *= n;
      for (int bits = 0; bits < total; bits++) {
        int[] a = new int[n];
        int rest = bits;
        for (int i = 0; i < n; i++) {
          a[i] = rest % n + 1;
          rest /= n;
        }
        check(a, oracle(a), true);
        count++;
      }
    }
    assertEquals(50070, count);
  }

  @Test
  void seededRepeatedDomains() {
    Random r = new Random(409448);
    for (int t = 0; t < 2000; t++) {
      int n = 1 + r.nextInt(201);
      int[] a = new int[n];
      for (int i = 0; i < n; i++) a[i] = 1 + r.nextInt(n);
      check(a, oracle(a), true);
    }
  }

  @Test
  void officialMaximum() {
    int n = 100000;
    int[] a = new int[n];
    Arrays.fill(a, 1);
    List<Integer> expected = new ArrayList<>();
    for (int i = 2; i <= n; i++) expected.add(i);
    check(a, expected, false);
  }

  @Test
  void invalidDomainRejectedBeforeWrites() {
    for (int[] a : new int[][] {{2, 0}, {1, 4, 2}, {-1}, {Integer.MIN_VALUE}}) {
      int[] saved = a.clone();
      assertThrows(
          IllegalArgumentException.class,
          () -> DisappearedNumbersPractice.findDisappearedNumbers(a));
      assertArrayEquals(saved, a);
      assertThrows(IllegalArgumentException.class, () -> DisappearedNumbersPractice.byPresence(a));
      assertThrows(IllegalArgumentException.class, () -> DisappearedNumbersPractice.byScanning(a));
    }
  }

  @Test
  void nullRejected() {
    assertThrows(NullPointerException.class, () -> DisappearedNumbersPractice.byScanning(null));
    assertThrows(NullPointerException.class, () -> DisappearedNumbersPractice.byPresence(null));
    assertThrows(
        NullPointerException.class, () -> DisappearedNumbersPractice.findDisappearedNumbers(null));
  }

  @Test
  void freshReturnedLists() {
    int[] a = {1, 1};
    List<Integer> first = DisappearedNumbersPractice.byPresence(a);
    first.add(99);
    assertEquals(List.of(2), DisappearedNumbersPractice.byPresence(a));
    List<Integer> second = DisappearedNumbersPractice.findDisappearedNumbers(a.clone());
    second.clear();
    assertEquals(List.of(2), DisappearedNumbersPractice.findDisappearedNumbers(a.clone()));
    assertArrayEquals(new int[] {1, 1}, a);
  }
}
