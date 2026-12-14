package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;

class SortedArrayMergeTest {
  private static void check(int[] left, int[] right) {
    int[] a = left.clone(), b = right.clone();
    int[] expected = new int[left.length + right.length];
    System.arraycopy(left, 0, expected, 0, left.length);
    System.arraycopy(right, 0, expected, left.length, right.length);
    Arrays.sort(expected);
    assertArrayEquals(expected, SortedArrayMerge.forward(left, right));
    assertArrayEquals(expected, SortedArrayMerge.copyAndSort(left, right));
    int[] destination = Arrays.copyOf(left, expected.length + 2);
    Arrays.fill(destination, left.length, destination.length, 847);
    var work = SortedArrayMerge.backward(destination, left.length, right, right.length);
    assertArrayEquals(expected, Arrays.copyOf(destination, expected.length));
    assertEquals(847, destination[expected.length]);
    assertEquals(847, destination[expected.length + 1]);
    assertTrue(work.comparisons() <= Math.max(0, expected.length - 1));
    assertTrue(work.writes() >= right.length && work.writes() <= expected.length);
    assertArrayEquals(a, left);
    assertArrayEquals(b, right);
  }

  @Test
  void exhaustiveSortedTernaryPairsThroughSix() {
    ArrayList<int[]> runs = new ArrayList<>();
    for (int n = 0; n <= 6; n++) {
      for (int minus = 0; minus <= n; minus++) {
        for (int zero = 0; zero <= n - minus; zero++) {
          int[] values = new int[n];
          Arrays.fill(values, 0, minus, -1);
          Arrays.fill(values, minus + zero, n, 1);
          runs.add(values);
        }
      }
    }
    assertEquals(84, runs.size());
    int pairs = 0;
    for (int[] left : runs)
      for (int[] right : runs) {
        check(left, right);
        pairs++;
      }
    assertEquals(7056, pairs);
  }

  @Test
  void seededFullIntInputs() {
    Random random = new Random(421);
    for (int trial = 0; trial < 1000; trial++) {
      int[] left = random.ints(random.nextInt(65)).sorted().toArray();
      int[] right = random.ints(random.nextInt(65)).sorted().toArray();
      check(left, right);
    }
  }

  @Test
  void baselineAcceptsUnsortedInputsWithoutChangingThem() {
    int[] input = {3, 1};
    assertArrayEquals(new int[] {1, 2, 3}, SortedArrayMerge.copyAndSort(input, new int[] {2}));
    assertArrayEquals(new int[] {3, 1}, input);
    assertThrows(NullPointerException.class, () -> SortedArrayMerge.copyAndSort(null, new int[0]));
    assertThrows(NullPointerException.class, () -> SortedArrayMerge.copyAndSort(new int[0], null));
  }

  @Test
  void extremeValuesAndZerosAreData() {
    check(
        new int[] {Integer.MIN_VALUE, 0, Integer.MAX_VALUE},
        new int[] {Integer.MIN_VALUE, 0, 0, Integer.MAX_VALUE});
  }

  @Test
  void actualWorkDoesNotIncludeValidationOrUnmovedPrefix() {
    int[] values = {1, 2, 3, 0, 0, 0};
    assertEquals(
        new SortedArrayMerge.Work(4, 4),
        SortedArrayMerge.backward(values, 3, new int[] {2, 5, 6}, 3));
    assertEquals(
        new SortedArrayMerge.Work(0, 0),
        SortedArrayMerge.backward(new int[] {1, 2}, 2, new int[0], 0));
    assertEquals(
        new SortedArrayMerge.Work(0, 3),
        SortedArrayMerge.backward(new int[3], 0, new int[] {1, 2, 3}, 3));
  }

  @Test
  void sourceAndDestinationTailsAreIgnored() {
    int[] values = {1, 3, -999, -999, 918};
    SortedArrayMerge.backward(values, 2, new int[] {2, 4, -999}, 2);
    assertArrayEquals(new int[] {1, 2, 3, 4, 918}, values);
  }

  @Test
  void invalidMetadataAndAliasingBeforeMutation() {
    int[] a = {2, 1, 44};
    int[] before = a.clone();
    assertThrows(
        IllegalArgumentException.class, () -> SortedArrayMerge.backward(a, 2, new int[] {0}, 1));
    assertArrayEquals(before, a);
    for (int[] bounds : new int[][] {{-1, 1}, {4, 0}, {2, 2}, {1, -1}}) {
      assertThrows(
          IllegalArgumentException.class,
          () -> SortedArrayMerge.backward(a, bounds[0], new int[] {0}, bounds[1]));
      assertArrayEquals(before, a);
    }
    assertThrows(IllegalArgumentException.class, () -> SortedArrayMerge.backward(a, 0, a, 0));
    assertThrows(
        IllegalArgumentException.class, () -> SortedArrayMerge.backward(a, 0, new int[] {2, 1}, 2));
    assertArrayEquals(before, a);
  }

  @Test
  void nullsAndUnorderedForwardInputs() {
    assertThrows(NullPointerException.class, () -> SortedArrayMerge.forward(null, new int[0]));
    assertThrows(NullPointerException.class, () -> SortedArrayMerge.forward(new int[0], null));
    assertThrows(
        NullPointerException.class, () -> SortedArrayMerge.backward(null, 0, new int[0], 0));
    assertThrows(
        NullPointerException.class, () -> SortedArrayMerge.backward(new int[0], 0, null, 0));
    assertThrows(
        IllegalArgumentException.class,
        () -> SortedArrayMerge.forward(new int[] {1, 0}, new int[0]));
  }

  @Test
  void freshForwardCanReadSameInputTwice() {
    int[] input = {1, 2};
    int[] result = SortedArrayMerge.forward(input, input);
    assertArrayEquals(new int[] {1, 1, 2, 2}, result);
    assertNotSame(input, result);
  }

  @Test
  void forwardAndBackwardAgreeOnStableIdentities() {
    Random random = new Random(1421);
    for (int trial = 0; trial < 600; trial++) {
      SortedArrayMerge.Item[] left = tagged(random, "A");
      SortedArrayMerge.Item[] right = tagged(random, "B");
      var expected = new SortedArrayMerge.Item[left.length + right.length];
      System.arraycopy(left, 0, expected, 0, left.length);
      System.arraycopy(right, 0, expected, left.length, right.length);
      Arrays.sort(expected, Comparator.comparingInt(SortedArrayMerge.Item::key));
      var forward = SortedArrayMerge.forwardItems(left, right);
      var destination = Arrays.copyOf(left, expected.length + 1);
      var sentinel = new SortedArrayMerge.Item(-99, "tail");
      destination[expected.length] = sentinel;
      SortedArrayMerge.backwardItems(destination, left.length, right, right.length);
      for (int i = 0; i < expected.length; i++) {
        assertSame(expected[i], forward[i]);
        assertSame(expected[i], destination[i]);
      }
      assertSame(sentinel, destination[expected.length]);
    }
  }

  private static SortedArrayMerge.Item[] tagged(Random r, String prefix) {
    var result = new SortedArrayMerge.Item[r.nextInt(31)];
    for (int i = 0; i < result.length; i++)
      result[i] = new SortedArrayMerge.Item(r.nextInt(7) - 3, prefix + i);
    Arrays.sort(result, Comparator.comparingInt(SortedArrayMerge.Item::key));
    return result;
  }

  @Test
  void taggedValidationBeforeWritingAndTieWitness() {
    var a = new SortedArrayMerge.Item(2, "A");
    var b = new SortedArrayMerge.Item(2, "B");
    var c = new SortedArrayMerge.Item(2, "C");
    SortedArrayMerge.Item[] target = {a, b, null};
    SortedArrayMerge.backwardItems(target, 2, new SortedArrayMerge.Item[] {c}, 1);
    assertArrayEquals(new SortedArrayMerge.Item[] {a, b, c}, target);
    var before = target.clone();
    assertThrows(
        NullPointerException.class,
        () -> SortedArrayMerge.backwardItems(target, 2, new SortedArrayMerge.Item[] {null}, 1));
    assertArrayEquals(before, target);
    assertThrows(
        IllegalArgumentException.class,
        () -> SortedArrayMerge.backwardItems(target, -1, new SortedArrayMerge.Item[0], 0));
    assertThrows(
        IllegalArgumentException.class, () -> SortedArrayMerge.backwardItems(target, 0, target, 0));
    assertThrows(
        NullPointerException.class,
        () -> SortedArrayMerge.forwardItems(null, new SortedArrayMerge.Item[0]));
    assertThrows(
        IllegalArgumentException.class,
        () ->
            SortedArrayMerge.forwardItems(
                new SortedArrayMerge.Item[] {a, new SortedArrayMerge.Item(1, "X")},
                new SortedArrayMerge.Item[0]));
  }

  @Test
  void allOfficialExamplesUseOrdinaryAdapters() {
    var first = new atlas.arrays.adapters.mergesorted.Solution();
    int[] a = {1, 2, 3, 0, 0, 0};
    first.merge(a, 3, new int[] {2, 5, 6}, 3);
    assertArrayEquals(new int[] {1, 2, 2, 3, 5, 6}, a);
    int[] b = {1};
    first.merge(b, 1, new int[0], 0);
    assertArrayEquals(new int[] {1}, b);
    int[] c = {0};
    first.merge(c, 0, new int[] {1}, 1);
    assertArrayEquals(new int[] {1}, c);
    var second = new atlas.arrays.adapters.mergeidvalues.Solution();
    assertTrue(
        Arrays.deepEquals(
            new int[][] {{1, 6}, {2, 3}, {3, 2}, {4, 6}},
            second.mergeArrays(
                new int[][] {{1, 2}, {2, 3}, {4, 5}}, new int[][] {{1, 4}, {3, 2}, {4, 1}})));
    assertTrue(
        Arrays.deepEquals(
            new int[][] {{1, 3}, {2, 4}, {3, 6}, {4, 3}, {5, 5}},
            second.mergeArrays(
                new int[][] {{2, 4}, {3, 6}, {5, 5}}, new int[][] {{1, 3}, {4, 3}})));
  }

  @Test
  void idMergeIndependentMapOracleAndOwnership() {
    Random random = new Random(2421);
    for (int trial = 0; trial < 700; trial++) {
      TreeMap<Integer, Integer> a = randomRows(random),
          b = randomRows(random),
          expected = new TreeMap<>(a);
      b.forEach((k, v) -> expected.merge(k, v, Math::addExact));
      int[][] left = rows(a),
          right = rows(b),
          leftCopy = Arrays.stream(left).map(int[]::clone).toArray(int[][]::new);
      int[][] rightCopy = Arrays.stream(right).map(int[]::clone).toArray(int[][]::new);
      int[][] result = IdValueMerge.combine(left, right);
      assertTrue(Arrays.deepEquals(rows(expected), result));
      assertTrue(Arrays.deepEquals(leftCopy, left));
      assertTrue(Arrays.deepEquals(rightCopy, right));
      for (int[] row : result) {
        for (int[] original : left) assertNotSame(row, original);
        for (int[] original : right) assertNotSame(row, original);
      }
    }
  }

  private static TreeMap<Integer, Integer> randomRows(Random r) {
    TreeMap<Integer, Integer> rows = new TreeMap<>();
    for (int i = 0; i < 30; i++) if (r.nextBoolean()) rows.put(i - 15, r.nextInt(2001) - 1000);
    return rows;
  }

  private static int[][] rows(TreeMap<Integer, Integer> m) {
    return m.entrySet().stream()
        .map(e -> new int[] {e.getKey(), e.getValue()})
        .toArray(int[][]::new);
  }

  @Test
  void idValidationOverflowAndZeroSumRetention() {
    int[][] left = {{Integer.MIN_VALUE, 1}, {Integer.MAX_VALUE, -1}};
    assertTrue(
        Arrays.deepEquals(
            new int[][] {{Integer.MIN_VALUE, 0}, {Integer.MAX_VALUE, -1}},
            IdValueMerge.combine(left, new int[][] {{Integer.MIN_VALUE, -1}})));
    assertThrows(
        ArithmeticException.class,
        () -> IdValueMerge.combine(new int[][] {{1, Integer.MAX_VALUE}}, new int[][] {{1, 1}}));
    assertEquals(
        Integer.MAX_VALUE,
        IdValueMerge.combine(new int[][] {{1, Integer.MAX_VALUE}}, new int[0][])[0][1]);
    assertThrows(NullPointerException.class, () -> IdValueMerge.combine(null, new int[0][]));
    assertThrows(
        NullPointerException.class, () -> IdValueMerge.combine(new int[][] {null}, new int[0][]));
    assertThrows(
        IllegalArgumentException.class,
        () -> IdValueMerge.combine(new int[][] {{1}}, new int[0][]));
    assertThrows(
        IllegalArgumentException.class,
        () -> IdValueMerge.combine(new int[][] {{1, 2}, {1, 3}}, new int[0][]));
    assertThrows(
        IllegalArgumentException.class,
        () -> IdValueMerge.combine(new int[][] {{2, 2}, {1, 3}}, new int[0][]));
    assertEquals(0, IdValueMerge.combine(new int[0][], new int[0][]).length);
  }
}
