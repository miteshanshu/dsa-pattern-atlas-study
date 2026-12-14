package atlas.stackmatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MatchPracticeTest {
    @Test
    void scoreMatchesTheOfficialExamples() {
        assertEquals(1, Q856.scoreOfParentheses("()"));
        assertEquals(2, Q856.scoreOfParentheses("(())"));
        assertEquals(2, Q856.scoreOfParentheses("()()"));
        assertEquals(6, Q856.scoreOfParentheses("(()(()))"));
    }

    @Test
    void scoreOfFlatPairsIsTheNumberOfPairs() {
        assertEquals(3, Q856.scoreOfParentheses("()()()"));
        assertEquals(3, Q856.scoreOfParentheses("(())()"));
    }

    @Test
    void scoreOnRandomBalancedStringsMatchesTheGrammar() {
        Random random = new Random(856);
        for (int round = 0; round < 100; round++) {
            String s = roundBrackets(random, 1 + random.nextInt(5));
            assertEquals(MatchOracle.score(s), Q856.scoreOfParentheses(s), s);
        }
    }

    @Test
    void checkValidMatchesTheOfficialExamples() {
        assertTrue(Q678.checkValidString("()"));
        assertTrue(Q678.checkValidString("(*)"));
        assertTrue(Q678.checkValidString("(*))"));
        assertFalse(Q678.checkValidString("("));
    }

    @Test
    void checkValidOnRandomStringsMatchesTheBruteForce() {
        Random random = new Random(678);
        for (int round = 0; round < 60; round++) {
            String s = randomWithStars(random, 1 + random.nextInt(6));
            assertEquals(MatchOracle.checkValid(s), Q678.checkValidString(s), s);
        }
    }

    @Test
    void checkValidRejectsAnOpenerThatNothingCanClose() {
        assertFalse(Q678.checkValidString("(("));
        assertFalse(Q678.checkValidString("(()"));
        assertTrue(Q678.checkValidString("(**)"));
        assertTrue(Q678.checkValidString("***"));
    }

    private static String roundBrackets(Random random, int groups) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < groups; i++) {
            out.append(roundGroup(random));
        }
        return out.toString();
    }

    private static String roundGroup(Random random) {
        return roundGroup(random, 0);
    }

    private static String roundGroup(Random random, int depth) {
        StringBuilder out = new StringBuilder().append('(');
        int inner = depth >= 3 ? 0 : random.nextInt(3);
        for (int i = 0; i < inner; i++) {
            out.append(roundGroup(random, depth + 1));
        }
        return out.append(')').toString();
    }

    private static String randomWithStars(Random random, int length) {
        char[] alphabet = {'(', ')', '*'};
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < length; i++) {
            out.append(alphabet[random.nextInt(alphabet.length)]);
        }
        return out.toString();
    }
}
