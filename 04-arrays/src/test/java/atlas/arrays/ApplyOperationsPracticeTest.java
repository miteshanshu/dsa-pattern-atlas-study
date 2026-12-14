package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class ApplyOperationsPracticeTest {
  @Test
  void officialFirstExample() {
    check(new int[] {1, 2, 2, 1, 1, 0});
  }

  @Test
  void officialSecondExample() {
    check(new int[] {0, 1});
  }

  @Test
  void mergingIsSequentialNotSimultaneous() {
    assertArrayEquals(
        new int[] {4, 2, 0}, ApplyOperationsPractice.applyOperations(new int[] {2, 2, 2}));
    check(new int[] {2, 2, 2, 2});
  }

  @Test
  void neverMergeAgainAfterCompaction() {
    assertArrayEquals(
        new int[] {4, 4, 0}, ApplyOperationsPractice.applyOperations(new int[] {2, 2, 4}));
    assertArrayEquals(
        new int[] {2, 2, 0}, ApplyOperationsPractice.applyOperations(new int[] {2, 0, 2}));
  }

  @Test
  void zeroPairsAndThousandPairsAreLegal() {
    check(new int[] {0, 0, 0, 0});
    check(new int[] {1000, 1000, 1000, 1000, 0, 1000});
    assertArrayEquals(
        new int[] {2000, 2000, 1000, 0, 0, 0},
        ApplyOperationsPractice.byBuffer(new int[] {1000, 1000, 1000, 1000, 0, 1000}));
  }

  @Test
  void domainExtensionsEmptyAndSingleton() {
    check(new int[] {});
    check(new int[] {0});
    check(new int[] {1000});
  }

  @Test
  void nullRejectedAtEveryEntry() {
    assertThrows(NullPointerException.class, () -> ApplyOperationsPractice.byBuffer(null));
    assertThrows(NullPointerException.class, () -> ApplyOperationsPractice.byTwoPhases(null));
    assertThrows(NullPointerException.class, () -> ApplyOperationsPractice.applyOperations(null));
  }

  @Test
  void malformedPayloadsRejectBeforeMutation() {
    for (int bad : new int[] {-1, 1001, Integer.MIN_VALUE, Integer.MAX_VALUE}) {
      int[] a = {2, 2, bad}, snapshot = a.clone();
      assertThrows(IllegalArgumentException.class, () -> ApplyOperationsPractice.byBuffer(a));
      assertArrayEquals(snapshot, a);
      assertThrows(IllegalArgumentException.class, () -> ApplyOperationsPractice.byTwoPhases(a));
      assertArrayEquals(snapshot, a);
      assertThrows(
          IllegalArgumentException.class, () -> ApplyOperationsPractice.applyOperations(a));
      assertArrayEquals(snapshot, a);
    }
  }

  @Test
  void bufferIsFreshReadOnlyAndMutationMethodsReturnSameObject() {
    int[] a = {1, 2, 2, 0}, snapshot = a.clone(), out = ApplyOperationsPractice.byBuffer(a);
    assertArrayEquals(snapshot, a);
    assertNotSame(a, out);
    out[0] = 9;
    assertArrayEquals(snapshot, a);
    int[] b = a.clone(), c = a.clone();
    assertSame(b, ApplyOperationsPractice.byTwoPhases(b));
    assertSame(c, ApplyOperationsPractice.applyOperations(c));
    assertNotSame(
        ApplyOperationsPractice.byBuffer(new int[0]), ApplyOperationsPractice.byBuffer(new int[0]));
  }

  @Test
  void exhaustiveFivePayloadArraysThroughSeven() {
    int cases = 1, checked = 0;
    for (int n = 0; n <= 7; n++) {
      for (int code = 0; code < cases; code++) {
        int[] a = new int[n];
        int digits = code;
        for (int i = 0; i < n; i++) {
          a[i] = digits % 5;
          digits /= 5;
        }
        check(a);
        checked++;
      }
      cases *= 5;
    }
    assertEquals(97656, checked);
  }

  @Test
  void seededOfficialPayloadsHaveIndependentListOracle() {
    Random r = new Random(24602026);
    for (int turn = 0; turn < 3000; turn++) {
      int[] a = new int[r.nextInt(250)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextInt(3) == 0 ? 0 : r.nextInt(1001);
      check(a);
    }
  }

  @Test
  void officialMaximumAndLargeExtensionRemainLinearAndBounded() {
    for (int n : new int[] {2000, 200000}) {
      int[] a = new int[n];
      for (int i = 0; i < n; i++) a[i] = i % 3 == 0 ? 0 : 1000;
      check(a);
    }
  }

  private static int[] oracle(int[] a) {
    List<Long> work = new ArrayList<>();
    for (int x : a) work.add((long) x);
    for (int i = 0; i + 1 < work.size(); i++)
      if (work.get(i).equals(work.get(i + 1))) {
        work.set(i, 2L * work.get(i));
        work.set(i + 1, 0L);
      }
    List<Long> kept = new ArrayList<>();
    for (long x : work) if (x != 0) kept.add(x);
    int[] out = new int[a.length];
    for (int i = 0; i < kept.size(); i++) out[i] = Math.toIntExact(kept.get(i));
    return out;
  }

  private static void check(int[] a) {
    int[] snapshot = a.clone(), expected = oracle(a), b = a.clone(), c = a.clone();
    assertArrayEquals(expected, ApplyOperationsPractice.byBuffer(a));
    assertArrayEquals(snapshot, a);
    assertSame(b, ApplyOperationsPractice.byTwoPhases(b));
    assertSame(c, ApplyOperationsPractice.applyOperations(c));
    assertArrayEquals(expected, b);
    assertArrayEquals(expected, c);
    long before = 0, after = 0;
    for (int x : a) before += x;
    for (int x : c) {
      after += x;
      assertTrue(x >= 0 && x <= 2000);
    }
    assertEquals(before, after);
  }
}
