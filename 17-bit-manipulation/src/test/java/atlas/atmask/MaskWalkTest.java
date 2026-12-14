package atlas.atmask;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MaskWalkTest {

    @Test
    void theLessonHasEightSubsets() {
        assertEquals(8, MaskWalk.enumerate(new int[] {1, 2, 3}).size());
    }

    @Test
    void theEmptySubsetComesFirstAndTheWholeArrayLast() {
        List<List<Integer>> subsets = MaskWalk.enumerate(new int[] {1, 2, 3});
        assertEquals(List.of(), subsets.get(0));
        assertEquals(List.of(1, 2, 3), subsets.get(7));
    }

    @Test
    void maskFiveTakesTheFirstAndThirdValues() {
        assertEquals(List.of(1, 3), MaskWalk.enumerate(new int[] {1, 2, 3}).get(5));
    }

    @Test
    void theCountersFollowTheMasksAndTheBits() {
        assertEquals(new MaskStats(8, 24, 12), MaskWalk.counters(3));
        assertEquals(new MaskStats(2, 2, 1), MaskWalk.counters(1));
        assertEquals(new MaskStats(1, 0, 0), MaskWalk.counters(0));
    }

    @Test
    void theCountedMasksAndTheBuiltSubsetsAgreeOnFiveHundredRandomArrays() {
        Random random = new Random(1712);
        for (int i = 0; i < 500; i++) {
            int length = random.nextInt(8) + 1;
            int[] values = new int[length];
            for (int j = 0; j < length; j++) {
                values[j] = random.nextInt(100);
            }
            List<List<Integer>> masks = MaskWalk.enumerate(values);
            assertEquals(1 << length, masks.size(), "array " + i);
            assertEquals(MaskOracle.enumerate(values), masks, "array " + i);
        }
    }

    @Test
    void theXorTotalIsTheOrShiftedByOnePlacePerFreeValue() {
        assertEquals(12, MaskWalk.xorTotal(new int[] {1, 2, 3}));
        assertEquals(6, MaskWalk.xorTotal(new int[] {1, 3}));
        assertEquals(0, MaskWalk.xorTotal(new int[] {0}));
    }

    @Test
    void everySubsetAppearsExactlyOnce() {
        List<List<Integer>> subsets = MaskWalk.enumerate(new int[] {4, 5, 6, 7});
        assertEquals(16, subsets.size());
        assertEquals(16, subsets.stream().distinct().count());
    }

    @Test
    void missingAndEmptyValuesAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> MaskWalk.enumerate(null));
        assertThrows(IllegalArgumentException.class, () -> MaskWalk.enumerate(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> MaskWalk.xorTotal(null));
        assertThrows(IllegalArgumentException.class, () -> MaskOracle.enumerate(null));
        assertThrows(IllegalArgumentException.class, () -> MaskWalk.counters(-1));
    }

    @Test
    void tooManyValuesAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> MaskWalk.counters(31));
        assertThrows(IllegalArgumentException.class, () -> MaskWalk.enumerate(new int[31]));
    }
}
