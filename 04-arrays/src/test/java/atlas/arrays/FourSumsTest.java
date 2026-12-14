package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import org.junit.jupiter.api.Test;

class FourSumsTest {
  private static List<FourSums.Quadruple> oracle(int[] a, long target) {
    Set<FourSums.Quadruple> out = new TreeSet<>();
    for (int i = 0; i < a.length; i++)
      for (int j = i + 1; j < a.length; j++)
        for (int k = j + 1; k < a.length; k++)
          for (int l = k + 1; l < a.length; l++) {
            if ((long) a[i] + a[j] + a[k] + a[l] != target) continue;
            int[] q = {a[i], a[j], a[k], a[l]};
            Arrays.sort(q);
            out.add(new FourSums.Quadruple(q[0], q[1], q[2], q[3]));
          }
    return List.copyOf(out);
  }

  private static void check(int[] a, long target) {
    int[] before = a.clone();
    var expected = oracle(a, target);
    assertEquals(expected, FourSums.byQuarticEnumeration(a, target));
    assertEquals(expected, FourSums.bySortingAndPointers(a, target));
    var witness = FourSums.anyIndicesByEarlierPairs(a, target);
    assertEquals(!expected.isEmpty(), witness.isPresent());
    witness.ifPresent(
        q -> {
          assertTrue(q.first() < q.second() && q.second() < q.third() && q.third() < q.fourth());
          assertTrue(q.first() >= 0 && q.fourth() < a.length);
          assertEquals(target, (long) a[q.first()] + a[q.second()] + a[q.third()] + a[q.fourth()]);
        });
    assertArrayEquals(before, a);
  }

  @Test
  void officialUniqueExamples() {
    var adapter = new atlas.arrays.adapters.foursum.Solution();
    assertEquals(
        List.of(List.of(-2, -1, 1, 2), List.of(-2, 0, 0, 2), List.of(-1, 0, 0, 1)),
        adapter.fourSum(new int[] {1, 0, -1, 0, -2, 2}, 0));
    assertEquals(List.of(List.of(2, 2, 2, 2)), adapter.fourSum(new int[] {2, 2, 2, 2, 2}, 8));
  }

  @Test
  void allShortInputs() {
    for (int n = 0; n < 4; n++) check(new int[n], 0);
  }

  @Test
  void repeatedValuesAtEveryAnchorLevel() {
    check(new int[] {-2, -2, -2, -1, -1, 0, 0, 0, 1, 1, 2, 2, 2}, 0);
    assertEquals(1, FourSums.bySortingAndPointers(new int[40], 0).size());
    assertTrue(FourSums.bySortingAndPointers(new int[] {1, 2, 3, 4}, 8).isEmpty());
  }

  @Test
  void fullIntArithmeticAndImpossibleLongTargets() {
    int min = Integer.MIN_VALUE, max = Integer.MAX_VALUE;
    for (long t : new long[] {4L * min, 4L * max, -2, 0, -4, Long.MIN_VALUE, Long.MAX_VALUE}) {
      check(new int[] {min, min, max, max, 0, 1, -1, min, max}, t);
    }
    assertEquals(
        4L * max,
        FourSums.bySortingAndPointers(new int[] {max, max, max, max}, 4L * max).get(0).sum());
    check(new int[] {1_000_000_000, 1_000_000_000, 1_000_000_000, 1_000_000_000}, -294967296);
  }

  @Test
  void exhaustiveFiveValueMultisetsThroughEight() {
    for (int n = 0; n <= 8; n++) enumerate(new int[n], 0, -2);
  }

  private static void enumerate(int[] a, int at, int floor) {
    if (at == a.length) {
      for (long target = -8; target <= 8; target++) check(a, target);
      return;
    }
    for (int v = floor; v <= 2; v++) {
      a[at] = v;
      enumerate(a, at + 1, v);
    }
  }

  @Test
  void seededFullIntUnsortedInputs() {
    Random r = new Random(4172026);
    for (int trial = 0; trial < 1400; trial++) {
      int[] a = new int[r.nextInt(13)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextInt();
      long t = r.nextLong();
      if (a.length >= 4 && trial % 2 == 0) t = (long) a[0] + a[1] + a[2] + a[3];
      check(a, t);
    }
  }

  @Test
  void witnessMustUseEarlierDisjointPairs() {
    assertTrue(FourSums.anyIndicesByEarlierPairs(new int[] {1, 2, 20, 30}, 6).isEmpty());
    assertEquals(
        Optional.of(new FourSums.Indices(0, 1, 2, 3)),
        FourSums.anyIndicesByEarlierPairs(new int[] {1, 1, 1, 1}, 4));
    check(new int[] {3, 2, 5, 8, 1, 3, 2, 3}, 15);
  }

  @Test
  void officialMaxLengthWithoutValueExplosion() {
    int[] a = new int[200];
    Arrays.fill(a, 1_000_000_000);
    assertTrue(FourSums.bySortingAndPointers(a, 0).isEmpty());
    assertEquals(
        List.of(new FourSums.Quadruple(1_000_000_000, 1_000_000_000, 1_000_000_000, 1_000_000_000)),
        FourSums.bySortingAndPointers(a, 4_000_000_000L));
  }

  @Test
  void outputsAndRecordContracts() {
    var out = FourSums.bySortingAndPointers(new int[4], 0);
    assertThrows(UnsupportedOperationException.class, () -> out.add(out.get(0)));
    assertThrows(IllegalArgumentException.class, () -> new FourSums.Quadruple(2, 1, 3, 4));
    assertThrows(IllegalArgumentException.class, () -> new FourSums.Indices(0, 1, 1, 3));
    assertThrows(IllegalArgumentException.class, () -> new FourSums.Indices(-1, 1, 2, 3));
    assertTrue(
        new FourSums.Quadruple(Integer.MIN_VALUE, 0, 0, 0)
                .compareTo(
                    new FourSums.Quadruple(
                        Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE))
            < 0);
  }

  @Test
  void nullContracts() {
    assertThrows(NullPointerException.class, () -> FourSums.byQuarticEnumeration(null, 0));
    assertThrows(NullPointerException.class, () -> FourSums.bySortingAndPointers(null, 0));
    assertThrows(NullPointerException.class, () -> FourSums.anyIndicesByEarlierPairs(null, 0));
    for (int missing = 0; missing < 4; missing++) {
      int[][] a = {new int[0], new int[0], new int[0], new int[0]};
      a[missing] = null;
      assertThrows(
          NullPointerException.class,
          () -> FourSums.countAcrossFourArrays(a[0], a[1], a[2], a[3], Long.MAX_VALUE));
    }
  }

  @Test
  void officialFourArrayExamples() {
    var adapter = new atlas.arrays.adapters.foursumcount.Solution();
    assertEquals(
        2,
        adapter.fourSumCount(
            new int[] {1, 2}, new int[] {-2, -1}, new int[] {-1, 2}, new int[] {0, 2}));
    assertEquals(
        1, adapter.fourSumCount(new int[] {0}, new int[] {0}, new int[] {0}, new int[] {0}));
  }

  @Test
  void tupleMultiplicityNotUniqueValueCount() {
    assertEquals(
        16, FourSums.countAcrossFourArrays(new int[2], new int[2], new int[2], new int[2], 0));
    assertEquals(
        0, FourSums.countAcrossFourArrays(new int[0], new int[2], new int[2], new int[2], 0));
    assertEquals(
        0,
        FourSums.countAcrossFourArrays(
            new int[1], new int[1], new int[1], new int[1], Long.MIN_VALUE));
  }

  @Test
  void independentFourArrayOracle() {
    Random r = new Random(4542026);
    for (int trial = 0; trial < 1200; trial++) {
      int[][] a = new int[4][];
      for (int z = 0; z < 4; z++) {
        a[z] = new int[r.nextInt(6)];
        for (int i = 0; i < a[z].length; i++)
          a[z][i] = trial % 2 == 0 ? r.nextInt(7) - 3 : r.nextInt();
      }
      long target = trial % 2 == 0 ? 0 : r.nextInt();
      if (trial % 3 == 0 && Arrays.stream(a).allMatch(v -> v.length > 0))
        target = (long) a[0][0] + a[1][0] + a[2][0] + a[3][0];
      long count = 0;
      for (int i : a[0])
        for (int j : a[1])
          for (int k : a[2]) for (int l : a[3]) if ((long) i + j + k + l == target) count++;
      int[][] before = Arrays.stream(a).map(int[]::clone).toArray(int[][]::new);
      assertEquals(count, FourSums.countAcrossFourArrays(a[0], a[1], a[2], a[3], target));
      for (int z = 0; z < 4; z++) assertArrayEquals(before[z], a[z]);
    }
  }

  @Test
  void officialFourArrayMaximumAndCheckedAdapterNarrowing() {
    int[] a = new int[200];
    assertEquals(
        1_600_000_000, new atlas.arrays.adapters.foursumcount.Solution().fourSumCount(a, a, a, a));
    int[] b = new int[216];
    assertEquals(2_176_782_336L, FourSums.countAcrossFourArrays(b, b, b, b, 0));
    assertThrows(
        ArithmeticException.class,
        () -> new atlas.arrays.adapters.foursumcount.Solution().fourSumCount(b, b, b, b));
    int[] min = {Integer.MIN_VALUE}, max = {Integer.MAX_VALUE};
    assertEquals(1, FourSums.countAcrossFourArrays(min, min, max, max, -2));
  }
}
