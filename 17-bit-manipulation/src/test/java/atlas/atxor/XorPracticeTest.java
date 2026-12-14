package atlas.atxor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class XorPracticeTest {

    @Test
    void official136Examples() {
        assertEquals(1, Q136.singleNumber(new int[] {2, 2, 1}));
        assertEquals(4, Q136.singleNumber(new int[] {4, 1, 2, 1, 2}));
        assertEquals(1, Q136.singleNumber(new int[] {1}));
    }

    @Test
    void official136Edges() {
        assertEquals(0, Q136.singleNumber(new int[] {0, 0, 0}));
        assertEquals(-3, Q136.singleNumber(new int[] {-3}));
        assertEquals(30000, Q136.singleNumber(new int[] {30000, -30000, -30000}));
        assertThrows(IllegalArgumentException.class, () -> Q136.singleNumber(null));
        assertThrows(IllegalArgumentException.class, () -> Q136.singleNumber(new int[0]));
    }

    @Test
    void official3158Examples() {
        assertEquals(1, Q3158.duplicateNumbersXOR(new int[] {1, 2, 1, 3}));
        assertEquals(0, Q3158.duplicateNumbersXOR(new int[] {1, 2, 3}));
        assertEquals(3, Q3158.duplicateNumbersXOR(new int[] {1, 2, 2, 1}));
    }

    @Test
    void official3158Edges() {
        assertEquals(0, Q3158.duplicateNumbersXOR(new int[] {7}));
        assertEquals(50, Q3158.duplicateNumbersXOR(new int[] {50, 50}));
        assertEquals(2, Q3158.duplicateNumbersXOR(new int[] {1, 1, 3, 3}));
        assertThrows(IllegalArgumentException.class, () -> Q3158.duplicateNumbersXOR(null));
    }

    @Test
    void bothProblemsAgreeOnFiveHundredRandomArrays() {
        Random random = new Random(3158);
        for (int i = 0; i < 500; i++) {
            int pairs = random.nextInt(10);
            int single = 500 + random.nextInt(100);
            int[] values = new int[pairs * 2 + 1];
            for (int p = 0; p < pairs; p++) {
                int value = random.nextInt(100) - 50;
                values[p * 2] = value;
                values[p * 2 + 1] = value;
            }
            values[pairs * 2] = single;
            assertEquals(single, Q136.singleNumber(values), "array " + i);
            assertEquals(single, XorWalk.cancel(values).survivor(), "array " + i);
        }
    }

    @Test
    void theXorOfDuplicatesIsTheXorOfThePairs() {
        Random random = new Random(258);
        for (int i = 0; i < 500; i++) {
            int pairs = random.nextInt(5);
            int[] values = new int[pairs * 2];
            int expected = 0;
            for (int p = 0; p < pairs; p++) {
                int value = random.nextInt(50) + 1;
                values[p * 2] = value;
                values[p * 2 + 1] = value;
                expected ^= value;
            }
            assertEquals(expected, Q3158.duplicateNumbersXOR(values), "array " + i);
        }
    }

    @Test
    void theFoldIsItsOwnInverse() {
        assertEquals(4, Q136.singleNumber(new int[] {4, 1, 2, 1, 2}));
        assertEquals(0, Q136.singleNumber(new int[] {4, 1, 2, 1, 2}) ^ 4);
    }
}
