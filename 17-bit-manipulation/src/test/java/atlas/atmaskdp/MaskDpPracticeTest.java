package atlas.atmaskdp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MaskDpPracticeTest {

    @Test
    void official1879Examples() {
        assertEquals(2, Q1879.minimumXORSum(new int[] {1, 2}, new int[] {2, 3}));
        assertEquals(8, Q1879.minimumXORSum(new int[] {1, 0, 3}, new int[] {5, 3, 4}));
    }

    @Test
    void official1879Edges() {
        assertEquals(3, Q1879.minimumXORSum(new int[] {1}, new int[] {2}));
        assertEquals(0, Q1879.minimumXORSum(new int[] {4, 4}, new int[] {4, 4}));
        assertThrows(IllegalArgumentException.class, () -> Q1879.minimumXORSum(new int[] {1, 2}, new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> Q1879.minimumXORSum(new int[0], new int[0]));
    }

    @Test
    void official698Examples() {
        assertTrue(Q698.canPartitionKSubsets(new int[] {4, 3, 2, 3, 5, 2, 1}, 4));
        assertFalse(Q698.canPartitionKSubsets(new int[] {1, 2, 3, 4}, 3));
    }

    @Test
    void official698Edges() {
        assertTrue(Q698.canPartitionKSubsets(new int[] {7, 3, 4}, 1));
        assertTrue(Q698.canPartitionKSubsets(new int[] {3, 3, 3}, 3));
        assertFalse(Q698.canPartitionKSubsets(new int[] {3, 3, 4}, 3));
    }

    @Test
    void q1879AgreesWithEveryArrangementOnTwoHundredRandomArrays() {
        Random random = new Random(1879);
        for (int i = 0; i < 200; i++) {
            int size = random.nextInt(6) + 1;
            int[] first = new int[size];
            int[] second = new int[size];
            int[][] cost = new int[size][size];
            for (int item = 0; item < size; item++) {
                first[item] = random.nextInt(1024);
                second[item] = random.nextInt(1024);
            }
            for (int row = 0; row < size; row++) {
                for (int column = 0; column < size; column++) {
                    cost[row][column] = first[row] ^ second[column];
                }
            }
            assertEquals(MaskDpOracle.assign(cost), Q1879.minimumXORSum(first, second), "size " + size);
        }
    }

    @Test
    void q698AgreesWithPlacingEveryItemOnTwoHundredRandomArrays() {
        Random random = new Random(698);
        for (int i = 0; i < 200; i++) {
            int size = random.nextInt(8) + 1;
            int[] values = new int[size];
            for (int item = 0; item < size; item++) {
                values[item] = random.nextInt(8) + 1;
            }
            int groups = random.nextInt(size) + 1;
            assertEquals(MaskDpOracle.canPartition(values, groups), Q698.canPartitionKSubsets(values, groups),
                    "size " + size + " groups " + groups);
        }
    }

    @Test
    void bothProblemsRefuseABadInput() {
        assertThrows(IllegalArgumentException.class, () -> Q1879.minimumXORSum(new int[] {1, 2, 3}, new int[] {1, 2}));
        assertThrows(IllegalArgumentException.class, () -> Q698.canPartitionKSubsets(new int[] {1, 2}, 5));
        assertThrows(IllegalArgumentException.class, () -> Q698.canPartitionKSubsets(new int[0], 1));
    }
}
