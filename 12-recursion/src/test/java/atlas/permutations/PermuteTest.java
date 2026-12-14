package atlas.permutations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PermuteTest {
    @Test
    void ordersOfTheLesson() {
        int[] three = {1, 2, 3};
        assertEquals(List.of("1 2 3", "1 3 2", "2 1 3", "2 3 1", "3 2 1", "3 1 2"), Permute.text(Permute.bySwapping(three)));
        assertEquals(List.of("1 2 3", "1 3 2", "2 1 3", "2 3 1", "3 1 2", "3 2 1"), Permute.text(Permute.byUsedArray(three)));
        assertEquals(List.of("1 1 2", "1 2 1", "2 1 1"), Permute.text(Permute.distinctByUsedArray(new int[] {2, 1, 1})));
        assertEquals(List.of("1 1 2", "1 2 1", "2 1 1"), Permute.text(Permute.distinctBySwapping(new int[] {1, 1, 2})));
        assertEquals(1, Permute.bySwapping(new int[0]).size());
    }

    @Test
    void bothFormsMatchTheNextPermutationOracle() {
        Random r = new Random(50);
        for (int n = 0; n <= Permute.MAX_ITEMS; n++) {
            int[] items = new int[n];
            for (int i = 0; i < n; i++) items[i] = i * 3 + r.nextInt(3);
            List<List<Integer>> want = PermuteOracle.lexicographic(items);
            assertEquals(want, Permute.byUsedArray(items), "used n=" + n);
            assertEquals(new HashSet<>(want), new HashSet<>(Permute.bySwapping(items)), "swap n=" + n);
            assertEquals(want.size(), Permute.bySwapping(items).size());
        }
        int[] items = {4, 5, 6};
        assertEquals("[4, 5, 6]", java.util.Arrays.toString(items));
        Permute.bySwapping(items);
        assertEquals("[4, 5, 6]", java.util.Arrays.toString(items));
    }

    @Test
    void distinctFormsMatchTheOracleAndNeverRepeat() {
        Random r = new Random(5011);
        for (int rep = 0; rep < 500; rep++) {
            int n = r.nextInt(rep % 25 == 0 ? 9 : 7);
            int[] items = new int[n];
            for (int i = 0; i < n; i++) items[i] = r.nextInt(4);
            List<List<Integer>> want = PermuteOracle.lexicographic(items);
            assertEquals(want, Permute.distinctByUsedArray(items), java.util.Arrays.toString(items));
            List<List<Integer>> swapped = Permute.distinctBySwapping(items);
            assertEquals(swapped.size(), new HashSet<>(swapped).size());
            assertEquals(new HashSet<>(want), new HashSet<>(swapped), java.util.Arrays.toString(items));
        }
    }

    @Test
    void callCountsMatchTheFormula() {
        long fact = 1;
        for (int n = 0; n <= Permute.MAX_ITEMS; n++) {
            if (n > 0) fact *= n;
            long calls = 0;
            long ways = 1;
            for (int k = 0; k <= n; k++) {
                calls += ways;
                ways *= n - k;
            }
            assertEquals(calls, Permute.callsSwapping(n), "swap n=" + n);
            assertEquals(calls, Permute.callsUsedArray(n), "used n=" + n);
            assertEquals(fact, Permute.byUsedArray(new int[n]).size());
        }
        assertEquals(16, Permute.callsSwapping(3));
        assertEquals(109_601, Permute.callsUsedArray(8));
        int[] dup = {1, 1, 2};
        assertEquals(9, Permute.callsDistinctUsedArray(dup));
        assertEquals(9, Permute.callsDistinctSwapping(dup));
        assertEquals(6, Permute.byUsedArray(dup).size());
        assertEquals(3, Permute.distinctByUsedArray(dup).size());
    }

    @Test
    void invalidInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> Permute.bySwapping(null));
        assertThrows(IllegalArgumentException.class, () -> Permute.byUsedArray(new int[9]));
        assertThrows(IllegalArgumentException.class, () -> Permute.distinctByUsedArray(new int[9]));
        assertThrows(IllegalArgumentException.class, () -> Permute.distinctBySwapping(new int[9]));
        assertThrows(IllegalArgumentException.class, () -> Permute.callsSwapping(9));
        assertThrows(IllegalArgumentException.class, () -> Permute.callsUsedArray(-1));
    }
}
