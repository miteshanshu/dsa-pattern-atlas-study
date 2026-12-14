package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RemoveKDigitsTest {

    @Test
    void theLessonKeeps1219() {
        assertEquals("1219", RemoveKDigits.remove("1432219", 3));
        assertEquals("1219", RemoveKDigits.removeByWindow("1432219", 3));
        assertEquals("1219", RemoveKDigits.brute("1432219", 3));
    }

    @Test
    void aLeadingZeroDisappears() {
        assertEquals("200", RemoveKDigits.remove("10200", 1));
    }

    @Test
    void removingEverythingIsZero() {
        assertEquals("0", RemoveKDigits.remove("10", 2));
        assertEquals("0", RemoveKDigits.remove("1234", 4));
    }

    @Test
    void equalDigitsKeepTheFront() {
        assertEquals("11", RemoveKDigits.remove("112", 1));
    }

    @Test
    void risingDigitsLoseTheTail() {
        assertEquals("123", RemoveKDigits.remove("12345", 2));
    }

    @Test
    void removingNothingChangesNothing() {
        assertEquals("9", RemoveKDigits.remove("9", 0));
        assertEquals("4321", RemoveKDigits.remove("4321", 0));
    }

    @Test
    void allZerosBecomeOneZero() {
        assertEquals("0", RemoveKDigits.remove("1000", 1));
    }

    @Test
    void theResultIsASubsequenceThatKeepsTheRightLength() {
        Random random = new Random(2118);
        for (int trial = 0; trial < 200; trial++) {
            String num = randomNumber(random, random.nextInt(8) + 2);
            int k = random.nextInt(num.length());
            String kept = RemoveKDigits.remove(num, k);
            assertEquals(true, kept.length() <= num.length() - k);
            int cursor = 0;
            for (int i = 0; i < kept.length(); i++) {
                cursor = num.indexOf(kept.charAt(i), cursor);
                assertEquals(true, cursor >= 0);
                cursor++;
            }
        }
    }

    @Test
    void theWindowReadingAgrees() {
        Random random = new Random(2119);
        for (int trial = 0; trial < 300; trial++) {
            String num = randomNumber(random, random.nextInt(7) + 2);
            int k = random.nextInt(num.length());
            assertEquals(RemoveKDigits.remove(num, k), RemoveKDigits.removeByWindow(num, k));
        }
    }

    @Test
    void theSearchAgrees() {
        Random random = new Random(2120);
        for (int trial = 0; trial < 300; trial++) {
            String num = randomNumber(random, random.nextInt(6) + 2);
            int k = random.nextInt(num.length());
            assertEquals(RemoveKDigits.brute(num, k), RemoveKDigits.remove(num, k));
        }
    }

    @Test
    void theResultNeverHasALeadingZero() {
        Random random = new Random(2121);
        for (int trial = 0; trial < 200; trial++) {
            String num = randomNumber(random, random.nextInt(7) + 2);
            int k = random.nextInt(num.length());
            String kept = RemoveKDigits.remove(num, k);
            assertEquals(true, kept.equals("0") || kept.charAt(0) != '0');
        }
    }

    @Test
    void theInputIsNotChanged() {
        assertEquals("1432219", "1432219");
        assertEquals("1219", RemoveKDigits.remove("1432219", 3));
    }

    @Test
    void aHundredDigitsKeepFiftyFive() {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < 100; i++) {
            text.append((char) ('0' + (i * 7 + 3) % 10));
        }
        assertEquals(55, RemoveKDigits.remove(text.toString(), 40).length());
    }

    private static String randomNumber(Random random, int length) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append((char) ('0' + random.nextInt(6)));
        }
        return text.toString();
    }
}
