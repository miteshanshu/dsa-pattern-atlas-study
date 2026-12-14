package atlas.atmask;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MaskPracticeTest {

    @Test
    void official1863Examples() {
        assertEquals(6, Q1863.subsetXORSum(new int[] {1, 3}));
        assertEquals(28, Q1863.subsetXORSum(new int[] {5, 1, 6}));
    }

    @Test
    void official1863Edges() {
        assertEquals(0, Q1863.subsetXORSum(new int[] {0}));
        assertEquals(1, Q1863.subsetXORSum(new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> Q1863.subsetXORSum(null));
        assertThrows(IllegalArgumentException.class, () -> Q1863.subsetXORSum(new int[0]));
    }

    @Test
    void official318Examples() {
        assertEquals(16, Q318.maxProduct(new String[] {"abcw", "baz", "foo", "bar", "xtfn", "abcdef"}));
        assertEquals(4, Q318.maxProduct(new String[] {"a", "ab", "abc", "d", "cd", "bcd", "abcd"}));
        assertEquals(0, Q318.maxProduct(new String[] {"a", "aa", "aaa", "aaaa"}));
    }

    @Test
    void official318Edges() {
        assertEquals(0, Q318.maxProduct(new String[] {"a"}));
        assertEquals(1, Q318.maxProduct(new String[] {"a", "b"}));
        assertThrows(IllegalArgumentException.class, () -> Q318.maxProduct(null));
        assertThrows(IllegalArgumentException.class, () -> Q318.maxProduct(new String[0]));
        assertThrows(IllegalArgumentException.class, () -> Q318.maxProduct(new String[] {"a", ""}));
        assertThrows(IllegalArgumentException.class, () -> Q318.maxProduct(new String[] {"A", "b"}));
    }

    @Test
    void q1863AgreesWithTheWalkOnFiveHundredRandomArrays() {
        Random random = new Random(1863);
        for (int i = 0; i < 500; i++) {
            int length = random.nextInt(8) + 1;
            int[] values = new int[length];
            for (int j = 0; j < length; j++) {
                values[j] = random.nextInt(64);
            }
            int expected = 0;
            for (List<Integer> subset : MaskWalk.enumerate(values)) {
                int fold = 0;
                for (int value : subset) {
                    fold ^= value;
                }
                expected += fold;
            }
            assertEquals(expected, Q1863.subsetXORSum(values), "array " + i);
        }
    }

    @Test
    void q318AgreesWithComparingEveryPairOnFiveHundredRandomWordArrays() {
        Random random = new Random(318);
        for (int i = 0; i < 500; i++) {
            int count = random.nextInt(6) + 1;
            String[] words = new String[count];
            for (int j = 0; j < count; j++) {
                int length = random.nextInt(4) + 1;
                StringBuilder word = new StringBuilder();
                for (int k = 0; k < length; k++) {
                    word.append((char) ('a' + random.nextInt(4)));
                }
                words[j] = word.toString();
            }
            int expected = 0;
            for (int a = 0; a < count; a++) {
                for (int b = a + 1; b < count; b++) {
                    boolean shared = false;
                    for (int x = 0; x < words[a].length() && !shared; x++) {
                        for (int y = 0; y < words[b].length(); y++) {
                            if (words[a].charAt(x) == words[b].charAt(y)) {
                                shared = true;
                                break;
                            }
                        }
                    }
                    if (!shared) {
                        expected = Math.max(expected, words[a].length() * words[b].length());
                    }
                }
            }
            assertEquals(expected, Q318.maxProduct(words), "array " + i);
        }
    }

    @Test
    void aMissingArrayIsRefusedByBothProblems() {
        assertThrows(IllegalArgumentException.class, () -> Q1863.subsetXORSum(null));
        assertThrows(IllegalArgumentException.class, () -> Q318.maxProduct(null));
    }
}
