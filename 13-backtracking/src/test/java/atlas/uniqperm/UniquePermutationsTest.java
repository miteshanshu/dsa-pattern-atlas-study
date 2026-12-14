package atlas.uniqperm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the eighth lesson of chapter 13: every different order of a multiset, by three forms. */
class UniquePermutationsTest {
    @Test
    void theThreeFormsAgreeOnTheRowCase() {
        int[] values = {1, 1, 2};
        List<String> want = List.of("[1, 1, 2]", "[1, 2, 1]", "[2, 1, 1]");
        assertEquals(want, UniqueOracle.sortedText(UniquePermutations.bySortAndSkip(values).permutations()));
        assertEquals(want, UniqueOracle.sortedText(UniquePermutations.bySwapWithSeenSet(values).permutations()));
        assertEquals(want, UniqueOracle.sortedText(UniquePermutations.byCounts(values).permutations()));
        assertEquals(3, UniquePermutations.countDistinct(values));
    }

    @Test
    void everyFormVisitsTheSameTreeOfPrefixes() {
        for (int size = 1; size <= 6; size++) {
            int[] values = new int[size];
            for (int index = 0; index < size; index++) {
                values[index] = index % 2;
            }
            UniquePermutations.Result skip = UniquePermutations.bySortAndSkip(values);
            UniquePermutations.Result swap = UniquePermutations.bySwapWithSeenSet(values);
            UniquePermutations.Result counts = UniquePermutations.byCounts(values);
            assertEquals(size, skip.depth());
            assertEquals(size, swap.depth());
            assertEquals(size, counts.depth());
            assertEquals(skip.permutations().size(), counts.permutations().size());
            assertEquals(skip.permutations().size(), swap.permutations().size());
            assertEquals(UniquePermutations.countDistinct(values), skip.permutations().size());
        }
        assertEquals(9, UniquePermutations.byCounts(new int[] {1, 1, 2}).calls());
        assertEquals(9, UniquePermutations.bySortAndSkip(new int[] {1, 1, 2}).calls());
        assertEquals(9, UniquePermutations.bySwapWithSeenSet(new int[] {1, 1, 2}).calls());
    }

    @Test
    void randomMultisetsAgreeWithTheOracle() {
        Random random = new Random(6066);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(6);
            int[] values = new int[size];
            for (int index = 0; index < size; index++) {
                values[index] = random.nextInt(3);
            }
            List<String> want = UniqueOracle.sortedDistinct(values);
            assertEquals(want, UniqueOracle.sortedText(UniquePermutations.bySortAndSkip(values).permutations()),
                    Arrays.toString(values));
            assertEquals(want, UniqueOracle.sortedText(UniquePermutations.bySwapWithSeenSet(values).permutations()),
                    Arrays.toString(values));
            assertEquals(want, UniqueOracle.sortedText(UniquePermutations.byCounts(values).permutations()),
                    Arrays.toString(values));
            assertEquals(want.size(), UniquePermutations.countDistinct(values), Arrays.toString(values));
        }
    }

    @Test
    void theCountIsTheMultinomialNumber() {
        assertEquals(1, UniquePermutations.countDistinct(new int[0]));
        assertEquals(1, UniquePermutations.countDistinct(new int[] {5}));
        assertEquals(1, UniquePermutations.countDistinct(new int[] {2, 2, 2}));
        assertEquals(6, UniquePermutations.countDistinct(new int[] {1, 1, 2, 2}));
        assertEquals(12, UniquePermutations.countDistinct(new int[] {1, 1, 2, 3}));
        assertEquals(24, UniquePermutations.countDistinct(new int[] {1, 2, 3, 4}));
        assertEquals(360, UniquePermutations.countDistinct(new int[] {1, 1, 2, 3, 4, 5}));
        assertEquals(4, UniquePermutations.byCounts(new int[] {1, 1, 1, 2}).permutations().size());
    }

    @Test
    void theCallerArrayIsNotChanged() {
        int[] values = {3, 1, 3};
        String before = Arrays.toString(values);
        UniquePermutations.bySortAndSkip(values);
        UniquePermutations.bySwapWithSeenSet(values);
        UniquePermutations.byCounts(values);
        UniquePermutations.countDistinct(values);
        assertEquals(before, Arrays.toString(values));
    }

    @Test
    void limitsAndBadInput() {
        assertEquals(1, UniquePermutations.factorial(0));
        assertEquals(120, UniquePermutations.factorial(5));
        assertEquals(2432902008176640000L, UniquePermutations.factorial(20));
        assertThrows(IllegalArgumentException.class, () -> UniquePermutations.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> UniquePermutations.factorial(21));
        assertThrows(IllegalArgumentException.class, () -> UniquePermutations.bySortAndSkip(null));
        assertThrows(IllegalArgumentException.class, () -> UniquePermutations.byCounts(null));
        assertThrows(IllegalArgumentException.class, () -> UniquePermutations.countDistinct(null));
        assertThrows(IllegalArgumentException.class,
                () -> UniquePermutations.byCounts(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9}));
        assertTrue(UniquePermutations.bySwapWithSeenSet(new int[0]).permutations().get(0).isEmpty());
        assertEquals(1, UniquePermutations.byCounts(new int[0]).permutations().size());
    }
}
