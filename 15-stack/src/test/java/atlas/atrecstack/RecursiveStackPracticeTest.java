package atlas.atrecstack;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RecursiveStackPracticeTest {

    @Test
    void clearDigitsAnswersItsOfficialExamples() {
        assertEquals("", Q3174.clearDigits("cb34"));
        assertEquals("", Q3174.clearDigits("a1b2"));
        assertEquals("abc", Q3174.clearDigits("abc"));
    }

    @Test
    void clearDigitsKeepsLettersWithNoDigitAfterThem() {
        assertEquals("a", Q3174.clearDigits("ab1"));
        assertEquals("y", Q3174.clearDigits("x9y"));
    }

    @Test
    void clearDigitsAgreesWithARebuildOnRandomStrings() {
        Random random = new Random(3174);
        for (int round = 0; round < 300; round++) {
            int length = random.nextInt(12);
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < length; i++) {
                int pick = random.nextInt(10);
                s.append(pick < 5 ? (char) ('a' + random.nextInt(6)) : (char) ('0' + random.nextInt(10)));
            }
            assertEquals(rebuild(s.toString()), Q3174.clearDigits(s.toString()));
        }
    }

    @Test
    void removeOccurrencesAnswersItsOfficialExamples() {
        assertEquals("dab", Q1910.removeOccurrences("daabcbaabcbc", "abc"));
        assertEquals("ab", Q1910.removeOccurrences("axxxxyyyyb", "xy"));
        assertEquals("", Q1910.removeOccurrences("aaa", "a"));
    }

    @Test
    void removeOccurrencesAgreesWithRepeatingReplaceOnRandomStrings() {
        Random random = new Random(1910);
        for (int round = 0; round < 200; round++) {
            int length = random.nextInt(14);
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < length; i++) {
                s.append((char) ('a' + random.nextInt(2)));
            }
            String part = random.nextBoolean() ? "ab" : "aa";
            String expected = s.toString();
            while (expected.contains(part)) {
                expected = expected.replaceFirst(part, "");
            }
            assertEquals(expected, Q1910.removeOccurrences(s.toString(), part));
        }
    }

    private static String rebuild(String s) {
        StringBuilder kept = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                if (kept.length() > 0) {
                    kept.setLength(kept.length() - 1);
                }
            } else {
                kept.append(c);
            }
        }
        return kept.toString();
    }
}
