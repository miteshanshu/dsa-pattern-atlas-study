package atlas.atmiss;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MissPracticeTest {

    @Test
    void official2433Examples() {
        assertArrayEquals(new int[] {5, 7, 2, 3, 2}, Q2433.findArray(new int[] {5, 2, 0, 3, 1}));
        assertArrayEquals(new int[] {13}, Q2433.findArray(new int[] {13}));
    }

    @Test
    void official2433Edges() {
        assertArrayEquals(new int[] {0}, Q2433.findArray(new int[] {0}));
        assertArrayEquals(new int[] {1, 2}, Q2433.findArray(new int[] {1, 3}));
        assertThrows(IllegalArgumentException.class, () -> Q2433.findArray(null));
        assertThrows(IllegalArgumentException.class, () -> Q2433.findArray(new int[0]));
    }

    @Test
    void official41Examples() {
        assertEquals(3, Q41.firstMissingPositive(new int[] {1, 2, 0}));
        assertEquals(2, Q41.firstMissingPositive(new int[] {3, 4, -1, 1}));
        assertEquals(1, Q41.firstMissingPositive(new int[] {7, 8, 9, 11, 12}));
    }

    @Test
    void official41Edges() {
        assertEquals(2, Q41.firstMissingPositive(new int[] {1}));
        assertEquals(1, Q41.firstMissingPositive(new int[] {-1}));
        assertEquals(2, Q41.firstMissingPositive(new int[] {1, 1}));
        assertThrows(IllegalArgumentException.class, () -> Q41.firstMissingPositive(null));
    }

    @Test
    void q2433RebuildsTheArrayFromItsPrefixFold() {
        Random random = new Random(2433);
        for (int i = 0; i < 500; i++) {
            int length = random.nextInt(20) + 1;
            int[] arr = new int[length];
            int[] pref = new int[length];
            int running = 0;
            for (int j = 0; j < length; j++) {
                arr[j] = random.nextInt(1000);
                running ^= arr[j];
                pref[j] = running;
            }
            assertArrayEquals(arr, Q2433.findArray(pref), "array " + i);
        }
    }

    @Test
    void q41AgreesWithMarkingOnFiveHundredRandomArrays() {
        Random random = new Random(41);
        for (int i = 0; i < 500; i++) {
            int length = random.nextInt(20) + 1;
            int[] nums = new int[length];
            for (int j = 0; j < length; j++) {
                nums[j] = random.nextInt(40) - 20;
            }
            int expected = 1;
            while (true) {
                boolean seen = false;
                for (int value : nums) {
                    if (value == expected) {
                        seen = true;
                        break;
                    }
                }
                if (!seen) {
                    break;
                }
                expected++;
            }
            assertEquals(expected, Q41.firstMissingPositive(nums.clone()), "array " + i);
        }
    }

    @Test
    void aMissingArrayIsRefusedByBothProblems() {
        assertThrows(IllegalArgumentException.class, () -> Q2433.findArray(null));
        assertThrows(IllegalArgumentException.class, () -> Q41.firstMissingPositive(null));
    }
}
