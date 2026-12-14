package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ThreeRegionPartitionTest {
  @Test
  void exhaustiveTernaryInputsMatchIndependentSort() {
    for (int n = 0; n <= 8; n++) {
      int possibilities = (int) Math.pow(3, n);
      for (int encoding = 0; encoding < possibilities; encoding++) {
        int[] source = new int[n];
        int digits = encoding;
        for (int i = 0; i < n; i++) {
          source[i] = digits % 3;
          digits /= 3;
        }
        int[] expected = source.clone();
        Arrays.sort(expected);
        int[] checked = source.clone();
        var result = ThreeRegionPartition.sortColorsChecked(checked);
        assertArrayEquals(expected, checked);
        assertEquals(n, result.classifications());
        assertEquals((int) Arrays.stream(source).filter(x -> x != 1).count(), result.swapCalls());
        assertEquals((int) Arrays.stream(source).filter(x -> x == 0).count(), result.equalStart());
        assertEquals(
            n - (int) Arrays.stream(source).filter(x -> x == 2).count(), result.equalEnd());
        int[] promised = source.clone();
        ThreeRegionPartition.sortColorsPromised(promised);
        int[] counted = source.clone();
        ThreeRegionPartition.sortColorsByCounts(counted);
        int[] adjacent = source.clone();
        ThreeRegionPartition.sortColorsByAdjacentInsertion(adjacent);
        assertArrayEquals(expected, promised);
        assertArrayEquals(expected, counted);
        assertArrayEquals(expected, adjacent);
      }
    }
  }

  @Test
  void highSwapMustNotAdvanceScan() {
    int[] values = {1, 2, 0};
    ThreeRegionPartition.sortColorsPromised(values);
    assertArrayEquals(new int[] {0, 1, 2}, values);
  }

  @Test
  void checkedAndCountingRejectBeforeAnyWrites() {
    for (int bad : new int[] {-1, 3, Integer.MIN_VALUE, Integer.MAX_VALUE}) {
      int[] original = {2, 0, 1, bad};
      int[] a = original.clone();
      int[] b = original.clone();
      int[] c = original.clone();
      assertThrows(IllegalArgumentException.class, () -> ThreeRegionPartition.sortColorsChecked(a));
      assertThrows(
          IllegalArgumentException.class, () -> ThreeRegionPartition.sortColorsByCounts(b));
      assertThrows(
          IllegalArgumentException.class,
          () -> ThreeRegionPartition.sortColorsByAdjacentInsertion(c));
      assertArrayEquals(original, a);
      assertArrayEquals(original, b);
      assertArrayEquals(original, c);
    }
  }

  @Test
  void nullContracts() {
    assertThrows(NullPointerException.class, () -> ThreeRegionPartition.sortColorsChecked(null));
    assertThrows(NullPointerException.class, () -> ThreeRegionPartition.sortColorsPromised(null));
    assertThrows(NullPointerException.class, () -> ThreeRegionPartition.sortColorsByCounts(null));
    assertThrows(
        NullPointerException.class, () -> ThreeRegionPartition.sortColorsByAdjacentInsertion(null));
    assertThrows(NullPointerException.class, () -> ThreeRegionPartition.aroundPivot(null, 0));
    assertThrows(NullPointerException.class, () -> ThreeRegionPartition.evensFirst(null));
    assertThrows(NullPointerException.class, () -> TaggedColorPartition.inPlace(null));
    assertThrows(NullPointerException.class, () -> TaggedColorPartition.stableCopy(null));
  }

  @Test
  void pivotPartitionPreservesMultisetAndAllRegions() {
    Random random = new Random(420);
    for (int trial = 0; trial < 900; trial++) {
      int[] source = new int[random.nextInt(151)];
      int pivot =
          trial % 3 == 0
              ? Integer.MIN_VALUE
              : trial % 3 == 1 ? Integer.MAX_VALUE : random.nextInt();
      for (int i = 0; i < source.length; i++) source[i] = i % 4 == 0 ? pivot : random.nextInt();
      int[] result = source.clone();
      var bounds = ThreeRegionPartition.aroundPivot(result, pivot);
      assertEquals(result.length, bounds.classifications());
      assertEquals((int) Arrays.stream(source).filter(x -> x < pivot).count(), bounds.equalStart());
      assertEquals((int) Arrays.stream(source).filter(x -> x <= pivot).count(), bounds.equalEnd());
      for (int i = 0; i < bounds.equalStart(); i++) assertTrue(result[i] < pivot);
      for (int i = bounds.equalStart(); i < bounds.equalEnd(); i++) assertEquals(pivot, result[i]);
      for (int i = bounds.equalEnd(); i < result.length; i++) assertTrue(result[i] > pivot);
      Arrays.sort(source);
      Arrays.sort(result);
      assertArrayEquals(source, result);
    }
  }

  @Test
  void absentPivotAndEmptyEqualInterval() {
    int[] a = {9, 1, 7, 3};
    var result = ThreeRegionPartition.aroundPivot(a, 5);
    assertEquals(2, result.equalStart());
    assertEquals(2, result.equalEnd());
    assertEquals(
        new ThreeRegionPartition.Result(0, 0, 0, 0),
        ThreeRegionPartition.aroundPivot(new int[0], 0));
  }

  @Test
  void classificationIsNotGeneralSorting() {
    int[] a = {3, 1, 5, 9, 7};
    ThreeRegionPartition.aroundPivot(a, 5);
    assertEquals(3, a[0]);
    assertEquals(1, a[1]);
  }

  @Test
  void swappedPayloadsReallyAreNotStable() {
    var a = new TaggedColorPartition.Item(2, "A");
    var b = new TaggedColorPartition.Item(2, "B");
    var x = new TaggedColorPartition.Item(1, "X");
    var items = new TaggedColorPartition.Item[] {a, b, x};
    TaggedColorPartition.inPlace(items);
    assertArrayEquals(new TaggedColorPartition.Item[] {x, b, a}, items);
  }

  @Test
  void stableCopyKeepsPerColorReferenceOrderWithoutMutation() {
    Random random = new Random(421);
    for (int trial = 0; trial < 400; trial++) {
      var items = new TaggedColorPartition.Item[random.nextInt(100)];
      for (int i = 0; i < items.length; i++)
        items[i] = new TaggedColorPartition.Item(random.nextInt(3), "tag" + i);
      var saved = items.clone();
      var expected = items.clone();
      Arrays.sort(expected, java.util.Comparator.comparingInt(TaggedColorPartition.Item::color));
      var output = TaggedColorPartition.stableCopy(items);
      assertNotSame(items, output);
      assertArrayEquals(saved, items);
      assertArrayEquals(expected, output);
      for (int i = 0; i < expected.length; i++) assertSame(expected[i], output[i]);
    }
  }

  @Test
  void taggedValidationOccursBeforeWrites() {
    var a = new TaggedColorPartition.Item(2, "A");
    var b = new TaggedColorPartition.Item(0, "B");
    var invalid = new TaggedColorPartition.Item(3, "bad");
    for (var tail : new TaggedColorPartition.Item[] {null, invalid}) {
      var items = new TaggedColorPartition.Item[] {a, b, tail};
      var copy = items.clone();
      if (tail == null) {
        assertThrows(NullPointerException.class, () -> TaggedColorPartition.inPlace(items));
        assertThrows(NullPointerException.class, () -> TaggedColorPartition.stableCopy(items));
      } else {
        assertThrows(IllegalArgumentException.class, () -> TaggedColorPartition.inPlace(items));
        assertThrows(IllegalArgumentException.class, () -> TaggedColorPartition.stableCopy(items));
      }
      assertArrayEquals(copy, items);
      assertArrayEquals(copy, items);
    }
  }

  @Test
  void fullSignedParityRetainsMultisetAndGroups() {
    Random random = new Random(422);
    for (int trial = 0; trial < 600; trial++) {
      int[] a = new int[random.nextInt(101)];
      for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
      int[] source = a.clone();
      assertSame(a, ThreeRegionPartition.evensFirst(a));
      boolean odd = false;
      for (int value : a) {
        if (value % 2 != 0) odd = true;
        else assertFalse(odd);
      }
      Arrays.sort(a);
      Arrays.sort(source);
      assertArrayEquals(source, a);
    }
  }

  @Test
  void allOfficialExamplesThroughInstanceAdapters() {
    var colors = new atlas.arrays.adapters.sortcolorsregions.Solution();
    int[] a = {2, 0, 2, 1, 1, 0};
    colors.sortColors(a);
    assertArrayEquals(new int[] {0, 0, 1, 1, 2, 2}, a);
    int[] b = {2, 0, 1};
    colors.sortColors(b);
    assertArrayEquals(new int[] {0, 1, 2}, b);
    var parity = new atlas.arrays.adapters.parityregions.Solution();
    int[] c = {3, 1, 2, 4};
    assertSame(c, parity.sortArrayByParity(c));
    assertArrayEquals(new int[] {2, 4, 3, 1}, c);
    int[] d = {0};
    assertSame(d, parity.sortArrayByParity(d));
    assertArrayEquals(new int[] {0}, d);
  }

  @Test
  void alreadyGroupedStillClassifiesEveryValue() {
    int[] a = {0, 0, 1, 1, 2, 2};
    var result = ThreeRegionPartition.sortColorsPromised(a);
    assertEquals(6, result.classifications());
    assertEquals(4, result.swapCalls());
    assertArrayEquals(new int[] {0, 0, 1, 1, 2, 2}, a);
  }

  @Test
  void singletonAllEqualAndSignedParityEdges() {
    for (int color = 0; color < 3; color++) {
      int[] a = {color};
      assertEquals(1, ThreeRegionPartition.sortColorsChecked(a).classifications());
      assertEquals(color, a[0]);
      int[] b = new int[300];
      Arrays.fill(b, color);
      assertEquals(300, ThreeRegionPartition.sortColorsPromised(b).classifications());
      for (int x : b) assertEquals(color, x);
    }
    int[] a = {-3, -2, -1, 0, Integer.MIN_VALUE, Integer.MAX_VALUE};
    ThreeRegionPartition.evensFirst(a);
    for (int i = 0; i < 3; i++) assertEquals(0, a[i] % 2);
    for (int i = 3; i < a.length; i++) assertNotEquals(0, a[i] % 2);
  }
}
