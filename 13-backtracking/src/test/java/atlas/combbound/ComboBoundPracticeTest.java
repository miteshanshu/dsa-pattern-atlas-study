package atlas.combbound;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the three practice problems of the row: 728, 1286 and 301. */
class ComboBoundPracticeTest {
    @Test
    void officialExamplesOf728() {
        assertEquals(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 15, 22), SelfDividing.selfDividingNumbers(1, 22));
        assertEquals(List.of(48, 55, 66, 77), SelfDividing.selfDividingNumbers(47, 85));
        assertEquals(List.of(1), SelfDividing.selfDividingNumbers(1, 1));
        assertEquals(22, SelfDividing.inspected(1, 22));
    }

    @Test
    void randomRangesAgainstTheLoop() {
        Random random = new Random(4065);
        for (int round = 0; round < 200; round++) {
            int left = 1 + random.nextInt(5000);
            int right = left + random.nextInt(5000);
            assertEquals(BoundOracle.selfDividingByLoop(left, right), SelfDividing.selfDividingNumbers(left, right),
                    left + " " + right);
        }
        assertThrows(IllegalArgumentException.class, () -> SelfDividing.selfDividingNumbers(0, 10));
        assertThrows(IllegalArgumentException.class, () -> SelfDividing.selfDividingNumbers(20, 10));
        assertThrows(IllegalArgumentException.class, () -> SelfDividing.selfDividingNumbers(1, SelfDividing.MAX_RIGHT + 1));
    }

    @Test
    void officialExamplesOf1286() {
        CombinationIterator iterator = new CombinationIterator("abc", 2);
        assertEquals("ab", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("ac", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("bc", iterator.next());
        assertFalse(iterator.hasNext());
        assertEquals(3, iterator.size());
        assertThrows(IllegalStateException.class, iterator::next);
        assertThrows(IllegalArgumentException.class, () -> new CombinationIterator("ba", 1));
        assertThrows(IllegalArgumentException.class, () -> new CombinationIterator("abc", 4));
    }

    @Test
    void randomIteratorsAgainstTheMasks() {
        Random random = new Random(4066);
        String alphabet = "abcdefghij";
        for (int round = 0; round < 150; round++) {
            int size = 1 + random.nextInt(7);
            String characters = alphabet.substring(0, size);
            int length = 1 + random.nextInt(size);
            CombinationIterator iterator = new CombinationIterator(characters, length);
            List<String> order = new ArrayList<>();
            while (iterator.hasNext()) {
                order.add(iterator.next());
            }
            List<String> expected = BoundOracle.combinationsByMask(characters, length);
            assertEquals(expected, order, characters + " " + length);
            assertEquals(expected.size(), iterator.size());
        }
    }

    @Test
    void officialExamplesOf301() {
        assertEquals(List.of("(())()", "()()()"), InvalidParens.removeInvalidParentheses("()())()"));
        assertEquals(List.of("(a())()", "(a)()()"), InvalidParens.removeInvalidParentheses("(a)())()"));
        assertEquals(List.of(""), InvalidParens.removeInvalidParentheses(")("));
        assertEquals(1, InvalidParens.minimumRemovals("()())()"));
        assertEquals(2, InvalidParens.minimumRemovals(")("));
        assertThrows(IllegalArgumentException.class, () -> InvalidParens.removeInvalidParentheses(""));
        assertThrows(IllegalArgumentException.class, () -> InvalidParens.removeInvalidParentheses("(a)B"));
    }

    @Test
    void randomBracketsAgainstTheBruteForce() {
        Random random = new Random(4067);
        String pieces = "()ab";
        for (int round = 0; round < 150; round++) {
            int length = 1 + random.nextInt(8);
            StringBuilder text = new StringBuilder();
            while (text.length() < length) {
                text.append(pieces.charAt(random.nextInt(pieces.length())));
            }
            String s = text.toString();
            if (BoundOracle.parenCount(s) > 12) {
                continue;
            }
            List<String> got = InvalidParens.removeInvalidParentheses(s);
            List<String> expected = BoundOracle.parensByBrute(s);
            assertEquals(expected, BoundOracle.sorted(got), s);
            assertEquals(InvalidParens.minimumRemovals(s), s.length() - got.get(0).length(), s);
        }
        String full = "(()))(()())(()))(()(abcde";
        assertEquals(InvalidParens.MAX_LENGTH, full.length());
        assertEquals(InvalidParens.MAX_BRACKETS, BoundOracle.parenCount(full));
        List<String> answers = InvalidParens.removeInvalidParentheses(full);
        int removals = InvalidParens.minimumRemovals(full);
        assertFalse(answers.isEmpty());
        for (String answer : answers) {
            assertEquals(full.length() - removals, answer.length(), answer);
            int depth = 0;
            for (int i = 0; i < answer.length(); i++) {
                char c = answer.charAt(i);
                if (c == '(') {
                    depth++;
                } else if (c == ')') {
                    depth--;
                    assertTrue(depth >= 0, answer);
                }
            }
            assertEquals(0, depth, answer);
        }
    }
}
