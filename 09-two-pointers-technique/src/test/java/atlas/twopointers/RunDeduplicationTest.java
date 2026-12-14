package atlas.twopointers;

import java.util.*;
import org.junit.jupiter.api.Test;

class RunDeduplicationTest {
  static long cases;

  static int[] expected(int[] a, int allowance, boolean singles) {
    TreeMap<Integer, Integer> counts = new TreeMap<>();
    for (int x : a) counts.merge(x, 1, Integer::sum);
    List<Integer> out = new ArrayList<>();
    for (var e : counts.entrySet())
      for (int k = 0;
          k < (singles ? (e.getValue() == 1 ? 1 : 0) : Math.min(allowance, e.getValue()));
          k++) out.add(e.getKey());
    return out.stream().mapToInt(Integer::intValue).toArray();
  }

  static void eq(int[] a, int n, int[] b) {
    if (n != b.length || !Arrays.equals(Arrays.copyOf(a, n), b))
      throw new AssertionError(
          Arrays.toString(a) + " length " + n + " expected " + Arrays.toString(b));
  }

  static void check(int[] a) {
    int[] before = a.clone(), copy = RunDeduplication.singletonCopy(a);
    eq(copy, copy.length, expected(a, 0, true));
    if (copy == a || !Arrays.equals(a, before)) throw new AssertionError("copy ownership");
    int[] b = a.clone();
    eq(b, RunDeduplication.singletonRuns(b), expected(a, 0, true));
    b = a.clone();
    eq(b, RunDeduplication.onePerRun(b), expected(a, 1, false));
    b = a.clone();
    eq(b, RunDeduplication.oneByShifting(b), expected(a, 1, false));

    for (int k = 0; k <= a.length + 2; k++) {
      b = a.clone();
      eq(b, RunDeduplication.atMost(b, k), expected(a, k, false));
    }
    b = a.clone();
    eq(b, RunDeduplication.atMost(b, Integer.MAX_VALUE), a);
    cases++;
  }

  static void gen(int[] a, int i, int low) {
    if (i == a.length) {
      check(a);
      return;
    }
    for (int x = low; x <= 2; x++) {
      a[i] = x;
      gen(a, i + 1, x);
    }
  }

  interface Action {
    void run();
  }

  static void invalid(Action f, Class<?> type) {
    try {
      f.run();
      throw new AssertionError("accepted bad call");
    } catch (RuntimeException e) {
      if (!type.isInstance(e)) throw e;
    }
  }

  @Test
  void independentFrequencyOracleOnShortAndRandomInputs() {
    for (int n = 0; n <= 12; n++) gen(new int[n], 0, -2);
    Random r = new Random(906);
    for (int q = 0; q < 30000; q++) {
      int[] a = new int[r.nextInt(50)];
      for (int i = 0; i < a.length; i++) a[i] = q % 2 == 0 ? r.nextInt() : r.nextInt(9) - 4;
      if (a.length > 1 && q % 3 == 0) {
        a[0] = Integer.MIN_VALUE;
        a[1] = Integer.MAX_VALUE;
      }
      Arrays.sort(a);
      check(a);
    }
  }

  @Test
  void rejectBeforeMutationAndRejectNulls() {
    int[] bad = {-3, -3, 1, 9, 8}, before = bad.clone();
    invalid(() -> RunDeduplication.atMost(bad, 0), IllegalArgumentException.class);
    invalid(() -> RunDeduplication.atMost(bad, 2), IllegalArgumentException.class);
    invalid(() -> RunDeduplication.singletonRuns(bad), IllegalArgumentException.class);
    invalid(() -> RunDeduplication.singletonCopy(bad), IllegalArgumentException.class);
    invalid(() -> RunDeduplication.oneByShifting(bad), IllegalArgumentException.class);
    if (!Arrays.equals(bad, before)) throw new AssertionError("write before reject");
    invalid(() -> RunDeduplication.atMost(bad, -1), IllegalArgumentException.class);
    invalid(() -> RunDeduplication.atMost(null, 2), NullPointerException.class);
    invalid(() -> RunDeduplication.singletonRuns(null), NullPointerException.class);
    invalid(() -> RunDeduplication.singletonCopy(null), NullPointerException.class);
    invalid(() -> RunDeduplication.oneByShifting(null), NullPointerException.class);
  }

  @Test
  void longArraysAndFullIntegerBoundaries() {
    int[] big = new int[200000];
    for (int i = 0; i < big.length; i++) big[i] = i / 3;
    int[] b = big.clone();
    eq(b, RunDeduplication.atMost(b, 2), expected(big, 2, false));
    b = big.clone();
    eq(b, RunDeduplication.singletonRuns(b), expected(big, 0, true));
    Arrays.fill(big, Integer.MIN_VALUE);
    b = big.clone();
    eq(b, RunDeduplication.atMost(b, 1), new int[] {Integer.MIN_VALUE});
    b = big.clone();
    eq(b, RunDeduplication.singletonRuns(b), new int[0]);
  }
}
