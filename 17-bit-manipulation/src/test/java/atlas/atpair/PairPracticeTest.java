package atlas.atpair;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PairPracticeTest {

    @Test
    void official2429Examples() {
        assertEquals(3, Q2429.minimizeXor(3, 5));
        assertEquals(3, Q2429.minimizeXor(1, 12));
    }

    @Test
    void official2429KeepsTheBitCount() {
        assertEquals(Integer.bitCount(5), Integer.bitCount(Q2429.minimizeXor(3, 5)));
        assertEquals(Integer.bitCount(12), Integer.bitCount(Q2429.minimizeXor(1, 12)));
        assertEquals(1, Q2429.minimizeXor(1, 1));
        assertEquals(0, Integer.bitCount(Q2429.minimizeXor(7, 0)) == 0 ? 0 : 1);
    }

    @Test
    void official2683Examples() {
        assertTrue(Q2683.doesValidArrayExist(new int[] {1, 1, 0}));
        assertTrue(Q2683.doesValidArrayExist(new int[] {1, 1}));
        assertFalse(Q2683.doesValidArrayExist(new int[] {1, 0}));
    }

    @Test
    void official2683Edges() {
        assertTrue(Q2683.doesValidArrayExist(new int[] {0}));
        assertFalse(Q2683.doesValidArrayExist(new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> Q2683.doesValidArrayExist(null));
        assertThrows(IllegalArgumentException.class, () -> Q2683.doesValidArrayExist(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> Q2683.doesValidArrayExist(new int[] {2}));
    }

    @Test
    void q2429AgreesWithASearchOnFiveHundredRandomPairs() {
        Random random = new Random(2429);
        for (int i = 0; i < 500; i++) {
            int num1 = random.nextInt(1024) + 1;
            int num2 = random.nextInt(11);
            int wanted = Integer.bitCount(num2);
            int best = -1;
            int bestDistance = Integer.MAX_VALUE;
            for (int candidate = 0; candidate <= 2047; candidate++) {
                if (Integer.bitCount(candidate) != wanted) {
                    continue;
                }
                int distance = candidate ^ num1;
                if (distance < bestDistance) {
                    bestDistance = distance;
                    best = candidate;
                }
            }
            assertEquals(best, Q2429.minimizeXor(num1, num2), "num1 " + num1 + " num2 " + num2);
        }
    }

    @Test
    void q2683AgreesWithAConstructedOriginalOnFiveHundredRandomArrays() {
        Random random = new Random(2683);
        for (int i = 0; i < 500; i++) {
            int length = random.nextInt(10) + 1;
            int[] original = new int[length];
            for (int j = 0; j < length; j++) {
                original[j] = random.nextInt(2);
            }
            int[] derived = new int[length];
            for (int j = 0; j < length; j++) {
                derived[j] = original[j] ^ original[(j + 1) % length];
            }
            assertTrue(Q2683.doesValidArrayExist(derived), "array " + i);
        }
    }

    @Test
    void aNegativeInputIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> Q2429.minimizeXor(-1, 5));
        assertThrows(IllegalArgumentException.class, () -> Q2429.minimizeXor(5, -1));
    }
}
