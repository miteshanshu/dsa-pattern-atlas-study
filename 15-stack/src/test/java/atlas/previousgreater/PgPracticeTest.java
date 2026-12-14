package atlas.previousgreater;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PgPracticeTest {
    @Test
    void minimumCostTreeOfficialExamples() {
        assertEquals(32, Q1130.mctFromLeafValues(new int[] {6, 2, 4}));
        assertEquals(44, Q1130.mctFromLeafValues(new int[] {4, 11}));
    }

    @Test
    void minimumCostTreeMatchesTheDefinition() {
        Random random = new Random(1130);
        for (int t = 0; t < 150; t++) {
            int n = 2 + random.nextInt(5);
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = 1 + random.nextInt(15);
            }
            assertEquals(PgOracle.mctFromLeafValues(arr), Q1130.mctFromLeafValues(arr));
        }
    }

    @Test
    void minimumCostTreeWithTwoLeavesIsTheirProduct() {
        assertEquals(35, Q1130.mctFromLeafValues(new int[] {5, 7}));
        assertEquals(15, Q1130.mctFromLeafValues(new int[] {15, 1}));
    }

    @Test
    void totalStrengthOfficialExamples() {
        assertEquals(44, Q2281.totalStrength(new int[] {1, 3, 1, 2}));
        assertEquals(213, Q2281.totalStrength(new int[] {5, 4, 6}));
    }

    @Test
    void totalStrengthMatchesTheDefinition() {
        Random random = new Random(2281);
        for (int t = 0; t < 150; t++) {
            int n = 1 + random.nextInt(8);
            int[] strength = new int[n];
            for (int i = 0; i < n; i++) {
                strength[i] = 1 + random.nextInt(20);
            }
            assertEquals(PgOracle.totalStrength(strength), Q2281.totalStrength(strength));
        }
    }

    @Test
    void totalStrengthKeepsLargeValuesInRange() {
        int[] big = new int[200];
        for (int i = 0; i < big.length; i++) {
            big[i] = 1_000_000_000 - i;
        }
        int answer = Q2281.totalStrength(big);
        assertTrue(answer >= 0);
        assertEquals(PgOracle.totalStrength(big), answer);
    }
}
