package atlas.balanced;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class GenerateParensTest {
    @Test
    void lessonCounts() {
        GenerateParens.Result three = GenerateParens.walk(3);
        assertEquals(5, three.count());
        assertEquals(22, three.calls());
        assertEquals(21, three.placed());
        assertEquals(13, three.refused());
        assertEquals(6, three.depth());
        assertEquals(List.of("((()))", "(()())", "(())()", "()(())", "()()()"), three.strings());
        GenerateParens.Result four = GenerateParens.walk(4);
        assertEquals(14, four.count());
        assertEquals(64, four.calls());
        assertEquals(63, four.placed());
        assertEquals(37, four.refused());
        assertEquals(8, four.depth());
    }

    @Test
    void everyStringIsBalancedAndDistinct() {
        for (int pairs = 1; pairs <= 6; pairs++) {
            List<String> strings = GenerateParens.strings(pairs);
            Set<String> seen = new HashSet<>(strings);
            assertEquals(strings.size(), seen.size(), "pairs " + pairs);
            assertEquals(catalan(pairs), strings.size(), "pairs " + pairs);
            for (String text : strings) {
                assertEquals(2 * pairs, text.length());
                int balance = 0;
                for (int i = 0; i < text.length(); i++) {
                    balance += text.charAt(i) == '(' ? 1 : -1;
                    if (balance < 0) {
                        throw new AssertionError("unbalanced prefix in " + text);
                    }
                }
                assertEquals(0, balance, text);
            }
        }
    }

    private static int catalan(int pairs) {
        long value = 1;
        for (int i = 1; i <= pairs; i++) {
            value = value * (pairs + i) / i;
        }
        return (int) (value / (pairs + 1));
    }

    @Test
    void walkAgreesWithTheOracle() {
        for (int pairs = 1; pairs <= 6; pairs++) {
            List<String> wanted = new ArrayList<>(ParensOracle.strings(pairs));
            List<String> found = new ArrayList<>(GenerateParens.strings(pairs));
            Collections.sort(wanted);
            Collections.sort(found);
            assertEquals(wanted, found, "pairs " + pairs);
        }
    }

    @Test
    void zeroPairsAndLimits() {
        assertEquals(List.of(""), GenerateParens.strings(0));
        assertEquals(1, GenerateParens.count(0));
        assertThrows(IllegalArgumentException.class, () -> GenerateParens.walk(-1));
        assertThrows(IllegalArgumentException.class, () -> GenerateParens.walk(9));
    }
}
