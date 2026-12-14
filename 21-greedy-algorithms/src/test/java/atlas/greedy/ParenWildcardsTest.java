package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ParenWildcardsTest {

    @Test
    void theLessonBalances() {
        assertTrue(ParenWildcards.checkValid("(*)"));
        assertTrue(ParenWildcards.checkValidReachable("(*)"));
        assertTrue(ParenWildcards.checkValidBrute("(*)"));
    }

    @Test
    void aStarCanClose() {
        assertTrue(ParenWildcards.checkValid("(*))"));
        assertTrue(ParenWildcards.checkValidBrute("(*))"));
    }

    @Test
    void aStarCanOpen() {
        assertTrue(ParenWildcards.checkValid("(*"));
        assertTrue(ParenWildcards.checkValidBrute("(*"));
    }

    @Test
    void aCloseBeforeAnyOpenFails() {
        assertFalse(ParenWildcards.checkValid(")"));
        assertFalse(ParenWildcards.checkValid(")*"));
        assertFalse(ParenWildcards.checkValidBrute(")*"));
    }

    @Test
    void anOpenThatNeverClosesFails() {
        assertFalse(ParenWildcards.checkValid("((*"));
        assertFalse(ParenWildcards.checkValid("(*("));
        assertFalse(ParenWildcards.checkValidBrute("((*"));
    }

    @Test
    void starsAloneBalance() {
        assertTrue(ParenWildcards.checkValid("*"));
        assertTrue(ParenWildcards.checkValid("**"));
        assertTrue(ParenWildcards.checkValidBrute("**"));
    }

    @Test
    void theEmptyStringBalances() {
        assertTrue(ParenWildcards.checkValid(""));
        assertTrue(ParenWildcards.checkValidReachable(""));
        assertTrue(ParenWildcards.checkValidTwoPass(""));
    }

    @Test
    void theStatementExamplesAgree() {
        assertTrue(ParenWildcards.checkValid("()"));
        assertTrue(ParenWildcards.checkValid("(*)"));
        assertTrue(ParenWildcards.checkValid("(*))"));
        assertFalse(ParenWildcards.checkValid("("));
    }

    @Test
    void theSetReadingAgreesWithTheRangeOnRandomStrings() {
        Random random = new Random(2119);
        for (int trial = 0; trial < 200; trial++) {
            int length = 1 + random.nextInt(8);
            StringBuilder built = new StringBuilder();
            for (int i = 0; i < length; i++) {
                built.append("()*".charAt(random.nextInt(3)));
            }
            String s = built.toString();
            boolean range = ParenWildcards.checkValid(s);
            assertEquals(range, ParenWildcards.checkValidReachable(s), s);
            assertEquals(range, ParenWildcards.checkValidBrute(s), s);
        }
    }

    @Test
    void theTwoPassReadingAgreesOnRandomStrings() {
        Random random = new Random(2119);
        for (int trial = 0; trial < 200; trial++) {
            int length = 1 + random.nextInt(8);
            StringBuilder built = new StringBuilder();
            for (int i = 0; i < length; i++) {
                built.append("()*".charAt(random.nextInt(3)));
            }
            String s = built.toString();
            assertEquals(ParenWildcards.checkValid(s), ParenWildcards.checkValidTwoPass(s), s);
        }
    }

    @Test
    void aStringWithoutWildcardsIsAnOrdinaryBalanceQuestion() {
        String[] plain = {"", "()", "(())", "())", ")(", "()()", "(()", "())("};
        for (String s : plain) {
            assertEquals(ParenWildcards.isValid(s), ParenWildcards.checkValid(s), s);
        }
    }

    @Test
    void longRunsOfStarsStillBalance() {
        String stars = "*".repeat(50);
        assertTrue(ParenWildcards.checkValid(stars));
        assertTrue(ParenWildcards.checkValid("(" + "*".repeat(49)));
        assertFalse(ParenWildcards.checkValid(")" + stars));
    }

    @Test
    void thePlainBalanceCheckRejectsAnEarlyClose() {
        assertTrue(ParenWildcards.isBalanced("()"));
        assertFalse(ParenWildcards.isBalanced(")("));
        assertFalse(ParenWildcards.isBalanced("(()"));
        assertFalse(ParenWildcards.isValid("(*)"));
    }

    @Test
    void everyReadingOfTheLessonIsListedOnce() {
        List<String> one = ParenWildcards.readings("(*)");
        assertEquals(1, one.size());
        assertEquals("()", one.get(0));
        List<String> two = ParenWildcards.readings("**");
        assertEquals(2, two.size());
        assertTrue(two.contains(""));
        assertTrue(two.contains("()"));
    }
}
