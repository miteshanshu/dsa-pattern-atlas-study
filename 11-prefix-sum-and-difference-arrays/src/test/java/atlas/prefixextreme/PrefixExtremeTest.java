package atlas.prefixextreme;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefixExtremeTest {
    private static int[] randomArray(Random rnd, int n, int bound) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt(bound) - bound / 2;
        return a;
    }

    @Test
    void lessonArraysMatchTheWorkedExample() {
        int[] a = {2, 1, 4, 3, 6, 5, 8, 7};
        assertArrayEquals(new int[] {2, 2, 4, 4, 6, 6, 8, 8}, PrefixExtreme.lessonPrefixMax());
        assertArrayEquals(new int[] {2, 1, 1, 1, 1, 1, 1, 1}, PrefixExtreme.prefixMin(a));
        assertArrayEquals(new int[] {8, 8, 8, 8, 8, 8, 8, 7}, PrefixExtreme.suffixMax(a));
        assertArrayEquals(new int[] {1, 1, 3, 3, 5, 5, 7, 7}, PrefixExtreme.suffixMin(a));
        assertEquals(2, PrefixExtreme.smallestSplit(a));
    }

    @Test
    void prefixExtremesMatchScansOnRandomArrays() {
        Random rnd = new Random(3701);
        for (int t = 0; t < 500; t++) {
            int[] a = randomArray(rnd, 1 + rnd.nextInt(20), 30);
            int[] pmax = PrefixExtreme.prefixMax(a), pmin = PrefixExtreme.prefixMin(a);
            for (int i = 0; i < a.length; i++) {
                assertEquals(PrefixExtremeOracle.maxOf(a, 0, i), pmax[i]);
                assertEquals(PrefixExtremeOracle.minOf(a, 0, i), pmin[i]);
            }
        }
    }

    @Test
    void suffixExtremesMatchScansOnRandomArrays() {
        Random rnd = new Random(3702);
        for (int t = 0; t < 500; t++) {
            int[] a = randomArray(rnd, 1 + rnd.nextInt(20), 30);
            int[] smax = PrefixExtreme.suffixMax(a), smin = PrefixExtreme.suffixMin(a);
            for (int i = 0; i < a.length; i++) {
                assertEquals(PrefixExtremeOracle.maxOf(a, i, a.length - 1), smax[i]);
                assertEquals(PrefixExtremeOracle.minOf(a, i, a.length - 1), smin[i]);
            }
        }
    }

    @Test
    void smallestSplitMatchesPairCheckOnRandomArrays() {
        Random rnd = new Random(3703);
        for (int t = 0; t < 1000; t++) {
            int[] a = randomArray(rnd, rnd.nextInt(12), 8);
            assertEquals(PrefixExtremeOracle.smallestSplit(a), PrefixExtreme.smallestSplit(a));
        }
    }

    @Test
    void emptyAndBadInputAreHandled() {
        assertEquals(0, PrefixExtreme.prefixMax(new int[0]).length);
        assertEquals(0, PrefixExtreme.suffixMin(new int[0]).length);
        assertEquals(-1, PrefixExtreme.smallestSplit(new int[] {7}));
        assertThrows(NullPointerException.class, () -> PrefixExtreme.prefixMax(null));
        assertThrows(IllegalArgumentException.class, () -> PrefixExtremeOracle.maxOf(new int[] {1, 2}, 1, 2));
    }
}
