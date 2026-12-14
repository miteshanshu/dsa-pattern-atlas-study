package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class MergeFrontiersTest {
    private int[] sortedTogether(int[] a, int[] b) {
        int[] x = Arrays.copyOf(a, a.length + b.length);
        System.arraycopy(b, 0, x, a.length, b.length);
        Arrays.sort(x);
        return x;
    }

    @Test void exhaustiveTinyInputsKeepEveryOccurrence() {
        List<int[]> inputs = new ArrayList<>();
        inputs.add(new int[0]);
        for (int n = 1; n <= 4; n++) {
            int combinations = (int) Math.pow(3, n);
            for (int mask = 0; mask < combinations; mask++) {
                int[] a = new int[n]; int value = mask;
                for (int i = 0; i < n; i++) { a[i] = value % 3 - 1; value /= 3; }
                Arrays.sort(a); inputs.add(a);
            }
        }
        for (int[] a : inputs) for (int[] b : inputs) {
            int[] ac = a.clone(), bc = b.clone(), expected = sortedTogether(a, b);
            var out = MergeFrontiers.fresh(a, b);
            assertArrayEquals(expected, out.values());
            assertEquals(a.length + b.length, out.work().writes());
            assertTrue(out.work().comparisons() <= Math.max(0, a.length + b.length - 1));
            int[] dest = Arrays.copyOf(a, a.length + b.length + 1);
            Arrays.fill(dest, a.length, dest.length, 923);
            int[] shifted = dest.clone();
            var work = MergeFrontiers.spareTail(dest, a.length, b, b.length);
            MergeFrontiers.shiftIntoPrefix(shifted, a.length, b, b.length);
            assertArrayEquals(expected, Arrays.copyOf(dest, expected.length));
            assertArrayEquals(dest, shifted);
            assertEquals(923, dest[expected.length]);
            assertTrue(work.writes() >= b.length && work.writes() <= expected.length);
            assertArrayEquals(ac, a); assertArrayEquals(bc, b);
        }
    }

    @Test void stableTaggedKeysRetainIdentityAndSourceOrder() {
        var a = new MergeFrontiers.Item[] {
            new MergeFrontiers.Item(1, "L", 0), new MergeFrontiers.Item(4, "L", 1),
            new MergeFrontiers.Item(4, "L", 2), new MergeFrontiers.Item(9, "L", 3)};
        var b = new MergeFrontiers.Item[] {
            new MergeFrontiers.Item(4, "R", 0), new MergeFrontiers.Item(4, "R", 1)};
        var expected = new MergeFrontiers.Item[] {a[0], a[1], a[2], b[0], b[1], a[3]};
        var fresh = MergeFrontiers.freshItems(a, b);
        assertArrayEquals(expected, fresh);
        var dest = Arrays.copyOf(a, 7); var sentinel = new MergeFrontiers.Item(-99, "tail", 0);
        dest[6] = sentinel;
        MergeFrontiers.spareTailItems(dest, 4, b, 2);
        for (int i = 0; i < expected.length; i++) assertSame(expected[i], dest[i]);
        assertSame(sentinel, dest[6]);
        assertArrayEquals(new MergeFrontiers.Item[] {a[0], a[0], a[1], a[2], a[1], a[2], a[3], a[3]},
                MergeFrontiers.freshItems(a, a));
    }

    @Test void validationFinishesBeforeMutation() {
        int[] dest = {1, 4, 0, 0}; int[] before = dest.clone();
        assertThrows(NullPointerException.class, () -> MergeFrontiers.fresh(null, new int[0]));
        assertThrows(NullPointerException.class, () -> MergeFrontiers.spareTail(dest, 2, null, 0));
        assertThrows(IllegalArgumentException.class, () -> MergeFrontiers.spareTail(dest, -1, new int[0], 0));
        assertThrows(IllegalArgumentException.class, () -> MergeFrontiers.spareTail(dest, 2, new int[] {3, 2}, 2));
        assertArrayEquals(before, dest);
        assertThrows(IllegalArgumentException.class, () -> MergeFrontiers.shiftIntoPrefix(dest, 2, new int[] {3, 2}, 2));
        assertArrayEquals(before, dest);
        assertThrows(IllegalArgumentException.class, () -> MergeFrontiers.spareTail(dest, 4, new int[] {2}, 1));
        assertThrows(IllegalArgumentException.class, () -> MergeFrontiers.spareTail(dest, 2, dest, 2));
        assertArrayEquals(before, dest);
        assertThrows(IllegalArgumentException.class, () -> MergeFrontiers.fresh(new int[] {2, 1}, new int[0]));
        var items = new MergeFrontiers.Item[] {new MergeFrontiers.Item(1, "L", 0), null};
        var saved = items.clone();
        assertThrows(NullPointerException.class, () -> MergeFrontiers.spareTailItems(items, 1,
                new MergeFrontiers.Item[] {null}, 1));
        assertArrayEquals(saved, items);
    }

    @Test void extremesAndFreshAliasingHaveNoArithmeticComparison() {
        int[] a = {Integer.MIN_VALUE, 0, Integer.MAX_VALUE};
        var out = MergeFrontiers.fresh(a, a);
        assertArrayEquals(new int[] {Integer.MIN_VALUE, Integer.MIN_VALUE, 0, 0,
                Integer.MAX_VALUE, Integer.MAX_VALUE}, out.values());
        out.values()[0] = 55;
        assertEquals(Integer.MIN_VALUE, a[0]);
        assertArrayEquals(new int[0], MergeFrontiers.fresh(new int[0], new int[0]).values());
        int[] dest = {Integer.MIN_VALUE, Integer.MAX_VALUE, 17, 18};
        MergeFrontiers.spareTail(dest, 2, new int[] {-1, 0}, 2);
        assertArrayEquals(new int[] {Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE}, dest);
    }

    @Test void linearMergeAndQuadraticShiftsHaveDifferentWork() {
        int n = 1000;
        int[] a = new int[n], b = new int[n]; Arrays.fill(a, 10); Arrays.fill(b, -10);
        int[] shifted = Arrays.copyOf(a, 2 * n), back = shifted.clone();
        var slow = MergeFrontiers.shiftIntoPrefix(shifted, n, b, n);
        var fast = MergeFrontiers.spareTail(back, n, b, n);
        assertEquals((long) n * n + n, slow.writes());
        assertEquals(2L * n, fast.writes());
        assertArrayEquals(shifted, back);
        int[] largeA = new int[100000], largeB = new int[100000];
        for (int i = 0; i < largeA.length; i++) { largeA[i] = 2 * i; largeB[i] = 2 * i + 1; }
        var result = MergeFrontiers.fresh(largeA, largeB);
        for (int i = 0; i < result.values().length; i++) assertEquals(i, result.values()[i]);
        assertEquals(199999, result.work().comparisons());
    }
}
