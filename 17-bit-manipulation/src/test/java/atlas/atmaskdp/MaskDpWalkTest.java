package atlas.atmaskdp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MaskDpWalkTest {

    @Test
    void theLessonFillsFourMasksInFourTransitions() {
        int[][] cost = {{1, 2}, {2, 3}};
        assertEquals(new MaskDpStats(4, 4, 4), MaskDpWalk.assign(cost));
        assertEquals(4, MaskDpOracle.assign(cost));
    }

    @Test
    void oneRowTakesItsOnlyColumn() {
        int[][] cost = {{7}};
        assertEquals(new MaskDpStats(2, 1, 7), MaskDpWalk.assign(cost));
    }

    @Test
    void threeRowsTryTwelveTransitions() {
        int[][] cost = {{2, 1, 9}, {8, 3, 4}, {5, 6, 7}};
        assertEquals(12, MaskDpWalk.assign(cost).transitions());
        assertEquals(8, MaskDpWalk.assign(cost).states());
    }

    @Test
    void theTableAgreesWithEveryArrangementOnTwoHundredRandomGrids() {
        Random random = new Random(1719);
        for (int i = 0; i < 200; i++) {
            int size = random.nextInt(5) + 1;
            int[][] cost = new int[size][size];
            for (int row = 0; row < size; row++) {
                for (int column = 0; column < size; column++) {
                    cost[row][column] = random.nextInt(50);
                }
            }
            assertEquals(MaskDpOracle.assign(cost), MaskDpWalk.assign(cost).best(), "size " + size);
        }
    }

    @Test
    void everyMaskIsReachedOnASquareGrid() {
        int[][] cost = {{3, 8}, {4, 6}};
        assertEquals(4, MaskDpWalk.assign(cost).states());
    }

    @Test
    void aPartitionIsFoundWhenTheGroupsBalance() {
        assertTrue(MaskDpWalk.canPartition(new int[] {4, 3, 2, 3, 5, 2, 1}, 4));
        assertTrue(MaskDpWalk.canPartition(new int[] {2, 2, 2, 2}, 2));
        assertTrue(MaskDpWalk.canPartition(new int[] {5}, 1));
    }

    @Test
    void aPartitionIsRefusedWhenItCannotBalance() {
        assertFalse(MaskDpWalk.canPartition(new int[] {1, 2, 3, 4}, 3));
        assertFalse(MaskDpWalk.canPartition(new int[] {2, 2, 2, 2, 2}, 2));
        assertFalse(MaskDpWalk.canPartition(new int[] {2, 2, 2}, 2));
    }

    @Test
    void thePartitionAgreesWithPlacingEveryItemOnTwoHundredRandomArrays() {
        Random random = new Random(9171);
        for (int i = 0; i < 200; i++) {
            int size = random.nextInt(8) + 1;
            int[] values = new int[size];
            for (int item = 0; item < size; item++) {
                values[item] = random.nextInt(6) + 1;
            }
            int groups = random.nextInt(size) + 1;
            assertEquals(MaskDpOracle.canPartition(values, groups), MaskDpWalk.canPartition(values, groups),
                    "size " + size + " groups " + groups);
        }
    }

    @Test
    void badShapesAndCountsAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> MaskDpWalk.assign(new int[0][0]));
        assertThrows(IllegalArgumentException.class, () -> MaskDpWalk.assign(new int[][] {{1, 2}, {3}}));
        assertThrows(IllegalArgumentException.class, () -> MaskDpWalk.canPartition(new int[0], 1));
        assertThrows(IllegalArgumentException.class, () -> MaskDpWalk.canPartition(new int[] {1, 2}, 0));
        assertThrows(IllegalArgumentException.class, () -> MaskDpWalk.canPartition(new int[] {1, 2}, 3));
    }
}
