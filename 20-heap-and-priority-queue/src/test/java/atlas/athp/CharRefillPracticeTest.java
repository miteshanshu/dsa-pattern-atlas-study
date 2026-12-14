package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The two practice readings of the fifteenth row. */
class CharRefillPracticeTest {

    @Test
    void theFirstReorganiseExample() {
        assertEquals("aba", Q767.reorganizeString("aab"));
    }

    @Test
    void theImpossibleReorganiseExampleIsEmpty() {
        assertEquals("", Q767.reorganizeString("aaab"));
    }

    @Test
    void theThirdReorganiseExample() {
        assertEquals("vlvov", Q767.reorganizeString("vvvlo"));
    }

    @Test
    void theFirstLettersExampleHasNoRunOfThree() {
        String got = Q984.strWithout3a3b(1, 2);
        assertEquals(3, got.length());
        assertEquals(1, count(got, 'a'));
        assertEquals(2, count(got, 'b'));
        assertTrue(noRunOfThree(got));
    }

    @Test
    void theSecondLettersExampleHasNoRunOfThree() {
        String got = Q984.strWithout3a3b(4, 1);
        assertEquals("aabaa", got);
        assertTrue(noRunOfThree(got));
    }

    @Test
    void oneLetterOnlyRepeatsAsFarAsItCan() {
        assertEquals("bb", Q984.strWithout3a3b(0, 2));
        assertEquals("aa", Q984.strWithout3a3b(2, 0));
        assertEquals("", Q984.strWithout3a3b(0, 0));
    }

    @Test
    void everyPairOfCountsUpToFortyIsBuiltWithoutARunOfThree() {
        for (int a = 0; a <= 40; a++) {
            for (int b = 0; b <= 40; b++) {
                if (Math.max(a, b) > 2 * Math.min(a, b) + 2) {
                    continue;
                }
                String got = Q984.strWithout3a3b(a, b);
                assertEquals(a + b, got.length(), "length for " + a + " and " + b);
                assertEquals(a, count(got, 'a'), "as for " + a + " and " + b);
                assertEquals(b, count(got, 'b'), "bs for " + a + " and " + b);
                assertTrue(noRunOfThree(got), "run for " + a + " and " + b + ": " + got);
            }
        }
    }

    // The problem guarantees a valid string exists, which excludes the pairs whose larger count is
    // more than twice the smaller one plus two; those are skipped rather than asserted.

    private static int count(String text, char wanted) {
        int total = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == wanted) {
                total++;
            }
        }
        return total;
    }

    private static boolean noRunOfThree(String text) {
        for (int i = 2; i < text.length(); i++) {
            if (text.charAt(i) == text.charAt(i - 1) && text.charAt(i) == text.charAt(i - 2)) {
                return false;
            }
        }
        return true;
    }
}
