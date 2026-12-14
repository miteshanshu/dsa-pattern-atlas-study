package atlas.stackmatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MatchTest {
    @Test
    void theLessonBalances() {
        MatchResult result = Matcher.match(MatchDemo.lesson());
        assertTrue(result.balanced(), result.verdict());
        assertEquals(0, result.unmatched());
        assertEquals(4, result.pushes());
        assertEquals(4, result.pops());
        assertEquals(3, result.maxDepth());
    }

    @Test
    void lessonPairsAreInnermostFirst() {
        assertEquals("(2,3) (1,4) (0,5) (6,7)", Matcher.match(MatchDemo.lesson()).pairText());
    }

    @Test
    void aCloserOfTheWrongTypeStopsThePass() {
        MatchResult result = Matcher.match("([)]");
        assertFalse(result.balanced());
        assertEquals(MatchResult.WRONG_TYPE, result.verdict());
        assertEquals(2, result.index());
        assertEquals(')', result.character());
        assertEquals(2, result.unmatched());
    }

    @Test
    void aCloserWithNothingOpenStopsThePass() {
        MatchResult result = Matcher.match(")");
        assertEquals(MatchResult.CLOSER_FIRST, result.verdict());
        assertEquals(0, result.index());
    }

    @Test
    void openersLeftOpenAreCounted() {
        MatchResult result = Matcher.match("(()");
        assertEquals(MatchResult.OPENERS_LEFT, result.verdict());
        assertEquals(1, result.unmatched());
        assertEquals(3, result.index());
    }

    @Test
    void depthCountsNestingAndNotLength() {
        assertEquals(3, Matcher.depth("((()))"));
        assertEquals(1, Matcher.depth("()()()"));
        assertEquals(2, Matcher.depth("()(())"));
        assertEquals(0, Matcher.depth("(()"));
    }

    @Test
    void randomBalancedStringsBalance() {
        Random random = new Random(1503);
        for (int round = 0; round < 300; round++) {
            String s = balanced(random, 1 + random.nextInt(6));
            MatchResult result = Matcher.match(s);
            assertTrue(result.balanced(), s);
            assertEquals(s.length() / 2, result.pushes(), s);
            assertEquals(s.length() / 2, result.pops(), s);
        }
    }

    @Test
    void randomStringsAgreeWithTheParser() {
        Random random = new Random(1504);
        for (int round = 0; round < 300; round++) {
            String s = randomBrackets(random, 1 + random.nextInt(8));
            assertEquals(MatchOracle.balanced(s), Matcher.match(s).balanced(), s);
        }
    }

    @Test
    void pairsMatchTheParser() {
        Random random = new Random(1505);
        for (int round = 0; round < 200; round++) {
            String s = balanced(random, 1 + random.nextInt(6));
            List<int[]> expected = MatchOracle.pairs(s);
            int[][] actual = Matcher.match(s).pairs();
            assertEquals(expected.size(), actual.length, s);
            for (int i = 0; i < actual.length; i++) {
                assertEquals(expected.get(i)[0], actual[i][0], s);
                assertEquals(expected.get(i)[1], actual[i][1], s);
            }
        }
    }

    @Test
    void depthMatchesTheParser() {
        Random random = new Random(1506);
        for (int round = 0; round < 200; round++) {
            String s = balanced(random, 1 + random.nextInt(6));
            assertEquals(MatchOracle.depth(s), Matcher.match(s).maxDepth(), s);
        }
    }

    @Test
    void theTableKnowsTheThreePairs() {
        assertTrue(BracketTable.matches('(', ')'));
        assertTrue(BracketTable.matches('[', ']'));
        assertTrue(BracketTable.matches('{', '}'));
        assertFalse(BracketTable.matches('(', ']'));
        assertEquals('}', BracketTable.closerFor('{'));
        assertEquals('?', BracketTable.closerFor('x'));
    }

    private static String balanced(Random random, int groups) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < groups; i++) {
            out.append(group(random));
        }
        return out.toString();
    }

    private static String group(Random random) {
        return group(random, 0);
    }

    private static String group(Random random, int depth) {
        char[] openers = {'(', '[', '{'};
        char opener = openers[random.nextInt(openers.length)];
        StringBuilder out = new StringBuilder().append(opener);
        int inner = depth >= 3 ? 0 : random.nextInt(3);
        for (int i = 0; i < inner; i++) {
            out.append(group(random, depth + 1));
        }
        return out.append(BracketTable.closerFor(opener)).toString();
    }

    private static String randomBrackets(Random random, int length) {
        char[] alphabet = {'(', ')', '[', ']', '{', '}'};
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < length; i++) {
            out.append(alphabet[random.nextInt(alphabet.length)]);
        }
        return out.toString();
    }
}
