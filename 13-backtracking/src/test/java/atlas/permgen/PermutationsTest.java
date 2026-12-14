package atlas.permgen;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the seventh lesson of chapter 13: every arrangement of a small set, with and without repeats. */
class PermutationsTest {
    @Test
    void bothFormsListEveryArrangementOfThree() {
        int[] values = {1, 2, 3};
        List<String> swapped = PermutationOracle.sortedText(Permutations.bySwapping(values).permutations());
        List<String> marked = PermutationOracle.sortedText(Permutations.byUsedArray(values).permutations());
        List<String> inserted = PermutationOracle.sortedText(PermutationOracle.byInsertion(values));
        assertEquals(6, swapped.size());
        assertEquals(swapped, marked);
        assertEquals(swapped, inserted);
        assertTrue(swapped.contains("[1, 2, 3]"));
        assertTrue(swapped.contains("[3, 2, 1]"));
    }

    @Test
    void theCallTreeHasTheSameShapeInBothForms() {
        for (int size = 1; size <= Permutations.MAX_SIZE; size++) {
            int[] values = new int[size];
            for (int index = 0; index < size; index++) {
                values[index] = index + 1;
            }
            Permutations.Result swapped = Permutations.bySwapping(values);
            Permutations.Result marked = Permutations.byUsedArray(values);
            long expectedCalls = 0;
            long partial = 1;
            for (int placed = 0; placed <= size; placed++) {
                expectedCalls += partial;
                partial *= (size - placed);
            }
            assertEquals(expectedCalls, swapped.calls(), "calls by swapping at size " + size);
            assertEquals(expectedCalls, marked.calls(), "calls by used array at size " + size);
            assertEquals(size, swapped.depth());
            assertEquals(size, marked.depth());
            assertEquals(Permutations.countDistinct(size), swapped.permutations().size());
        }
    }

    @Test
    void repeatsAreDroppedByBothForms() {
        int[] repeated = {1, 1, 2};
        List<String> byUsed = PermutationOracle.sortedText(
                Permutations.distinctByUsedArray(repeated).permutations());
        List<String> bySwap = PermutationOracle.sortedText(
                Permutations.distinctBySwapping(repeated).permutations());
        assertEquals(List.of("[1, 1, 2]", "[1, 2, 1]", "[2, 1, 1]"), byUsed);
        assertEquals(byUsed, bySwap);
        int[] threeSame = {2, 2, 2};
        assertEquals(1, Permutations.distinctByUsedArray(threeSame).permutations().size());
        assertEquals(1, Permutations.distinctBySwapping(threeSame).permutations().size());
        int[] mixed = {1, 1, 2, 2};
        assertEquals(6, Permutations.distinctByUsedArray(mixed).permutations().size());
        assertEquals(6, Permutations.distinctBySwapping(mixed).permutations().size());
    }

    @Test
    void randomSetsAgreeWithTheInsertionOracle() {
        Random random = new Random(5065);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(5);
            int[] values = new int[size];
            for (int index = 0; index < size; index++) {
                values[index] = random.nextInt(4);
            }
            List<String> wantAll = PermutationOracle.sortedText(PermutationOracle.byInsertion(values));
            List<String> gotSwapped = PermutationOracle.sortedText(Permutations.bySwapping(values).permutations());
            List<String> gotMarked = PermutationOracle.sortedText(Permutations.byUsedArray(values).permutations());
            assertEquals(wantAll, gotSwapped);
            assertEquals(wantAll, gotMarked);
            List<String> wantDistinct = PermutationOracle.sortedText(
                    PermutationOracle.distinctByInsertion(values));
            assertEquals(wantDistinct, PermutationOracle.sortedText(
                    Permutations.distinctByUsedArray(values).permutations()));
            assertEquals(wantDistinct, PermutationOracle.sortedText(
                    Permutations.distinctBySwapping(values).permutations()));
        }
    }

    @Test
    void theInputArrayIsNotChanged() {
        int[] values = {4, 2, 7};
        int[] before = values.clone();
        Permutations.bySwapping(values);
        Permutations.byUsedArray(values);
        Permutations.distinctBySwapping(values);
        Permutations.distinctByUsedArray(values);
        assertEquals(java.util.Arrays.toString(before), java.util.Arrays.toString(values));
    }

    @Test
    void limitsAndBadInput() {
        assertEquals(1, Permutations.countDistinct(0));
        assertEquals(1, Permutations.countDistinct(1));
        assertEquals(24, Permutations.countDistinct(4));
        assertEquals(3628800, Permutations.countDistinct(10));
        assertThrows(IllegalArgumentException.class, () -> Permutations.countDistinct(-1));
        assertThrows(IllegalArgumentException.class, () -> Permutations.countDistinct(21));
        assertThrows(IllegalArgumentException.class, () -> Permutations.bySwapping(null));
        assertThrows(IllegalArgumentException.class, () -> Permutations.byUsedArray(null));
        assertThrows(IllegalArgumentException.class,
                () -> Permutations.bySwapping(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9}));
        assertEquals(1, Permutations.byUsedArray(new int[0]).permutations().size());
        assertEquals(1, Permutations.bySwapping(new int[0]).calls());
    }
}
