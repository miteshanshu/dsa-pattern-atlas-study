package atlas.atprefixeval;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PrefixEvalPracticeTest {

    @Test
    void bracketPairsOnTheOfficialExamples() {
        assertEquals("bobistwoyearsold", Q1807.evaluate("(name)is(age)yearsold",
                List.of(List.of("name", "bob"), List.of("age", "two"))));
        assertEquals("hi?", Q1807.evaluate("hi(name)", List.of(List.of("a", "b"))));
        assertEquals("yesyesyesaaa", Q1807.evaluate("(a)(a)(a)aaa", List.of(List.of("a", "yes"))));
    }

    @Test
    void bracketPairsKeepTextAroundTheKeys() {
        assertEquals("", Q1807.evaluate("", List.of()));
        assertEquals("(a)", Q1807.evaluate("(a)", List.of(List.of("a", "(a)"))));
        assertEquals("x?y", Q1807.evaluate("x(a)y", List.of()));
    }

    @Test
    void parenthesesValidityOnTheOfficialExamples() {
        assertTrue(Q2116.canBeValid("))()))", "010100"));
        assertTrue(Q2116.canBeValid("()()", "0000"));
        assertFalse(Q2116.canBeValid(")", "0"));
        assertTrue(Q2116.canBeValid("(((())(((())", "111111010111"));
    }

    @Test
    void parenthesesValidityOnTheEdges() {
        assertFalse(Q2116.canBeValid("(", "1"));
        assertTrue(Q2116.canBeValid("((", "00"));
        assertTrue(Q2116.canBeValid("))", "00"));
        assertFalse(Q2116.canBeValid("((", "11"));
        assertTrue(Q2116.canBeValid("()", "11"));
    }

    @Test
    void parenthesesValidityAgreesWithAnExhaustiveSearch() {
        Random random = new Random(2116);
        for (int i = 0; i < 300; i++) {
            int n = 2 * (1 + random.nextInt(4));
            StringBuilder s = new StringBuilder();
            StringBuilder locked = new StringBuilder();
            for (int j = 0; j < n; j++) {
                s.append(random.nextBoolean() ? '(' : ')');
                locked.append(random.nextInt(3) == 0 ? '1' : '0');
            }
            assertEquals(brute(s.toString(), locked.toString()), Q2116.canBeValid(s.toString(), locked.toString()),
                    s + " " + locked);
        }
    }

    static boolean brute(String s, String locked) {
        List<Integer> free = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (locked.charAt(i) == '0') {
                free.add(i);
            }
        }
        if (s.length() % 2 == 1) {
            return false;
        }
        int combos = 1 << free.size();
        for (int mask = 0; mask < combos; mask++) {
            char[] c = s.toCharArray();
            for (int b = 0; b < free.size(); b++) {
                c[free.get(b)] = (mask >> b & 1) == 1 ? '(' : ')';
            }
            if (valid(c)) {
                return true;
            }
        }
        return false;
    }

    static boolean valid(char[] c) {
        int balance = 0;
        for (char ch : c) {
            balance += ch == '(' ? 1 : -1;
            if (balance < 0) {
                return false;
            }
        }
        return balance == 0;
    }
}
