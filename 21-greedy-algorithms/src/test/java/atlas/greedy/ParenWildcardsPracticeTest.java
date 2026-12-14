package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class ParenWildcardsPracticeTest {

    @Test
    void theOwnProblemMatchesTheStatementExamples() {
        assertTrue(Q678.checkValid("()"));
        assertTrue(Q678.checkValid("(*)"));
        assertTrue(Q678.checkValid("(*))"));
        assertTrue(!Q678.checkValid("("));
    }

    @Test
    void theOwnProblemAgreesWithTheSearchOnEveryShortString() {
        for (int length = 1; length <= 4; length++) {
            for (String s : strings("()*", length)) {
                assertEquals(Q678.brute(s), Q678.checkValid(s), s);
                assertEquals(Q678.brute(s), Q678.checkValidReachable(s), s);
            }
        }
    }

    @Test
    void theFirstRemovalExampleKeepsItsLetters() {
        String s = "lee(t(c)o)de)";
        String kept = Q1249.minRemoveToMakeValid(s);
        assertTrue(Q1249.balanced(kept));
        assertEquals(1, Q1249.removals(s));
        assertEquals("lee(t(c)o)de", kept);
    }

    @Test
    void theSecondRemovalExampleDropsOneBracket() {
        assertEquals("ab(c)d", Q1249.minRemoveToMakeValid("a)b(c)d"));
        assertEquals(1, Q1249.removals("a)b(c)d"));
    }

    @Test
    void theThirdRemovalExampleLeavesNothing() {
        assertEquals("", Q1249.minRemoveToMakeValid("))(("));
        assertEquals(4, Q1249.removals("))(("));
    }

    @Test
    void aBalancedStringKeepsEverything() {
        String s = "a(b)c(d)e";
        assertEquals(s, Q1249.minRemoveToMakeValid(s));
        assertEquals(0, Q1249.removals(s));
    }

    @Test
    void theRemovalCountIsTheSmallestOnEveryShortString() {
        for (int length = 1; length <= 6; length++) {
            for (String s : strings("()a", length)) {
                String kept = Q1249.minRemoveToMakeValid(s);
                assertTrue(Q1249.balanced(kept), s);
                List<String> fewest = Q1249.bruteMinimal(s);
                assertTrue(!fewest.isEmpty(), s);
                int removed = Q1249.brackets(s) - Q1249.brackets(kept);
                int best = Q1249.brackets(s) - Q1249.brackets(fewest.get(0));
                assertEquals(best, removed, s);
            }
        }
    }

    @Test
    void theLongestRunMatchesTheStatementExamples() {
        assertEquals(2, Q32.longestValidParentheses("(()"));
        assertEquals(4, Q32.longestValidParentheses(")()())"));
        assertEquals(0, Q32.longestValidParentheses(""));
    }

    @Test
    void theLongestRunAgreesWithTheSearchOnEveryShortString() {
        for (int length = 0; length <= 8; length++) {
            for (String s : strings("()", length)) {
                assertEquals(Q32.brute(s), Q32.longestValidParentheses(s), s);
            }
        }
    }

    @Test
    void nestedAndSeparatedRunsAreMeasured() {
        assertEquals(6, Q32.longestValidParentheses("((()))"));
        assertEquals(2, Q32.longestValidParentheses("()(()"));
        assertEquals(4, Q32.longestValidParentheses("()()"));
        assertEquals(0, Q32.longestValidParentheses(")("));
    }

    @Test
    void aRunThatOnlyTheSecondPassSeesIsFound() {
        assertEquals(4, Q32.longestValidParentheses("(()()"));
        assertEquals(4, Q32.brute("(()()"));
    }

    private static List<String> strings(String alphabet, int length) {
        List<String> out = new ArrayList<>();
        out.add("");
        for (int step = 0; step < length; step++) {
            List<String> next = new ArrayList<>();
            for (String s : out) {
                for (int i = 0; i < alphabet.length(); i++) {
                    next.add(s + alphabet.charAt(i));
                }
            }
            out = next;
        }
        return out;
    }
}
