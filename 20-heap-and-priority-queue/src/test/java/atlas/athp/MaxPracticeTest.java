package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

/** The two practice readings: the counts that remove the most, and the letters that may not repeat. */
class MaxPracticeTest {

    @Test
    void q1338AnswersTheOfficialExamples() {
        assertEquals(2, Q1338.minSetSize(new int[] {3, 3, 3, 3, 5, 5, 5, 2, 2, 7}));
        assertEquals(1, Q1338.minSetSize(new int[] {7, 7, 7, 7, 7, 7}));
    }

    @Test
    void q1338OnASingleValue() {
        assertEquals(1, Q1338.minSetSize(new int[] {1, 1}));
    }

    @Test
    void q1338AgreesWithEverySubset() {
        Random random = new Random(13381338L);
        for (int round = 0; round < 120; round++) {
            int[] arr = new int[2 + random.nextInt(7)];
            for (int i = 0; i < arr.length; i++) {
                arr[i] = random.nextInt(4);
            }
            assertEquals(bestSet(arr), Q1338.minSetSize(arr), "round " + round);
        }
    }

    private static int bestSet(int[] arr) {
        Set<Integer> values = new HashSet<>();
        for (int value : arr) {
            values.add(value);
        }
        Integer[] distinct = values.toArray(new Integer[0]);
        int best = distinct.length;
        for (int mask = 0; mask < (1 << distinct.length); mask++) {
            int removed = 0;
            int taken = 0;
            for (int i = 0; i < distinct.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    taken++;
                    for (int value : arr) {
                        if (value == distinct[i]) {
                            removed++;
                        }
                    }
                }
            }
            if (removed >= arr.length / 2) {
                best = Math.min(best, taken);
            }
        }
        return best;
    }

    @Test
    void q1405AnswersTheOfficialExamples() {
        assertEquals("ccaccbcc", Q1405.longestDiverseString(1, 1, 7));
        assertEquals("aabaa", Q1405.longestDiverseString(7, 1, 0));
        assertEquals("", Q1405.longestDiverseString(0, 0, 0));
    }

    @Test
    void q1405NeverMakesThreeInARow() {
        Random random = new Random(14051405L);
        for (int round = 0; round < 200; round++) {
            int a = random.nextInt(5);
            int b = random.nextInt(5);
            int c = random.nextInt(5);
            String out = Q1405.longestDiverseString(a, b, c);
            assertEquals(best(a, b, c, ' ', 0), out.length(), "round " + round);
            assertTrue(noTriple(out), "triple in " + out);
            assertTrue(countOf(out, 'a') <= a && countOf(out, 'b') <= b && countOf(out, 'c') <= c,
                    "too many letters in " + out);
        }
    }

    private static int best(int a, int b, int c, char last, int run) {
        int best = 0;
        int[] left = {a, b, c};
        for (int i = 0; i < 3; i++) {
            char letter = (char) ('a' + i);
            if (left[i] == 0 || (letter == last && run == 2)) {
                continue;
            }
            left[i]--;
            int nextRun = letter == last ? run + 1 : 1;
            best = Math.max(best, 1 + best(left[0], left[1], left[2], letter, nextRun));
            left[i]++;
        }
        return best;
    }

    private static boolean noTriple(String text) {
        for (int i = 2; i < text.length(); i++) {
            if (text.charAt(i) == text.charAt(i - 1) && text.charAt(i) == text.charAt(i - 2)) {
                return false;
            }
        }
        return true;
    }

    private static int countOf(String text, char letter) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == letter) {
                count++;
            }
        }
        return count;
    }

    @Test
    void q1405SpendsEveryLetterItHas() {
        assertEquals("aa", Q1405.longestDiverseString(2, 0, 0));
    }
}
