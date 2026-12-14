package atlas.balanced;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class ParensPracticeTest {
    @Test
    void nestingDepthOfficialCases() {
        assertEquals(3, NestingDepth.maxDepth("(1+(2*3)+((8)/4))+1"));
        assertEquals(3, NestingDepth.maxDepth("(1)+((2))+(((3)))"));
        assertEquals(3, NestingDepth.maxDepth("()(())((()()))"));
        assertEquals(0, NestingDepth.maxDepth("1+2"));
        assertThrows(IllegalArgumentException.class, () -> NestingDepth.maxDepth(null));
    }

    @Test
    void nestingDepthAgreesWithAPrefixCount() {
        Random random = new Random(4094);
        for (int round = 0; round < 100; round++) {
            String text = bracketText(random, 1 + random.nextInt(10));
            assertEquals(slowDepth(text), NestingDepth.maxDepth(text), text);
        }
    }

    private static String bracketText(Random random, int pairs) {
        StringBuilder text = new StringBuilder();
        int open = 0;
        for (int i = 0; i < 2 * pairs; i++) {
            boolean mayOpen = open < pairs;
            boolean mayClose = open > 0;
            boolean takeOpen = mayOpen && (!mayClose || random.nextBoolean());
            text.append(takeOpen ? '(' : ')');
            open += takeOpen ? 1 : -1;
        }
        return text.toString();
    }

    private static int slowDepth(String text) {
        int best = 0;
        for (int i = 0; i < text.length(); i++) {
            int depth = 0;
            for (int j = 0; j <= i; j++) {
                depth += text.charAt(j) == '(' ? 1 : -1;
            }
            best = Math.max(best, depth);
        }
        return best;
    }

    @Test
    void minAddOfficialCases() {
        assertEquals(1, MinAddValid.minAddToMakeValid("())"));
        assertEquals(3, MinAddValid.minAddToMakeValid("((("));
        assertEquals(0, MinAddValid.minAddToMakeValid("()"));
        assertEquals(4, MinAddValid.minAddToMakeValid("()))(("));
        assertThrows(IllegalArgumentException.class, () -> MinAddValid.minAddToMakeValid(null));
        assertThrows(IllegalArgumentException.class, () -> MinAddValid.minAddToMakeValid("(a)"));
    }

    @Test
    void minAddAgreesWithPairRemoval() {
        Random random = new Random(4095);
        for (int round = 0; round < 100; round++) {
            String text = anyBracketText(random, 1 + random.nextInt(12));
            assertEquals(slowMinAdd(text), MinAddValid.minAddToMakeValid(text), text);
        }
    }

    private static String anyBracketText(Random random, int length) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(random.nextBoolean() ? '(' : ')');
        }
        return text.toString();
    }

    private static int slowMinAdd(String text) {
        StringBuilder rest = new StringBuilder(text);
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = 0; i + 1 < rest.length(); i++) {
                if (rest.charAt(i) == '(' && rest.charAt(i + 1) == ')') {
                    rest.delete(i, i + 2);
                    changed = true;
                    break;
                }
            }
        }
        return rest.length();
    }

    @Test
    void booleanExprOfficialCases() {
        assertFalse(BooleanExpr.parse("&(|(f))"));
        assertTrue(BooleanExpr.parse("|(f,f,f,t)"));
        assertTrue(BooleanExpr.parse("!(&(f,t))"));
        assertTrue(BooleanExpr.parse("t"));
        assertFalse(BooleanExpr.parse("f"));
        assertThrows(IllegalArgumentException.class, () -> BooleanExpr.parse(null));
        assertThrows(IllegalArgumentException.class, () -> BooleanExpr.parse(""));
    }

    @Test
    void booleanExprAgreesWithBuiltValues() {
        Random random = new Random(4096);
        for (int round = 0; round < 120; round++) {
            boolean[] wanted = new boolean[1];
            String expression = build(random, 0, wanted);
            assertEquals(wanted[0], BooleanExpr.parse(expression), expression);
        }
    }

    private static String build(Random random, int depth, boolean[] value) {
        if (depth > 2 || random.nextInt(3) == 0) {
            boolean truth = random.nextBoolean();
            value[0] = truth;
            return truth ? "t" : "f";
        }
        int shape = random.nextInt(3);
        if (shape == 0) {
            String inner = build(random, depth + 1, value);
            value[0] = !value[0];
            return "!(" + inner + ")";
        }
        int parts = 1 + random.nextInt(3);
        StringBuilder text = new StringBuilder(shape == 1 ? "&(" : "|(");
        boolean acc = shape == 1;
        for (int i = 0; i < parts; i++) {
            if (i > 0) {
                text.append(',');
            }
            String inner = build(random, depth + 1, value);
            acc = shape == 1 ? acc && value[0] : acc || value[0];
            text.append(inner);
        }
        value[0] = acc;
        return text.append(')').toString();
    }
}
