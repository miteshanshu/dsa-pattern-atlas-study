package atlas.atprefix;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefixPracticeTest {
    @Test
    void lispOfficialExamples() {
        assertEquals(14, Q736.evaluate("(let x 2 (mult x (let x 3 y 4 (add x y))))"));
        assertEquals(2, Q736.evaluate("(let x 3 x 2 x)"));
        assertEquals(5, Q736.evaluate("(let x 1 y 2 x (add x y) (add x y))"));
    }

    @Test
    void lispScopesAndNegatives() {
        assertEquals(3, Q736.evaluate("(add 1 2)"));
        assertEquals(6, Q736.evaluate("(mult (add 1 2) 2)"));
        assertEquals(-1, Q736.evaluate("(let x -1 x)"));
        assertEquals(2, Q736.evaluate("(let x 1 x 2 x)"));
        assertEquals(5, Q736.evaluate("(let x 2 (let y 3 (add x (mult y 1))))"));
        assertEquals(-4, Q736.evaluate("(let x 2 (mult x -2))"));
    }

    @Test
    void lispMatchesAPlainEvaluator() {
        Random random = new Random(736);
        for (int t = 0; t < 120; t++) {
            int a = random.nextInt(7) - 3;
            int b = random.nextInt(7) - 3;
            int c = random.nextInt(7) - 3;
            String body = random.nextBoolean() ? "(add x (mult y z))" : "(mult (add x y) z)";
            String expression = "(let x " + a + " (let y " + b + " (let z " + c + " " + body + ")))";
            int expected = body.startsWith("(add") ? a + b * c : (a + b) * c;
            assertEquals(expected, Q736.evaluate(expression), expression);
        }
    }

    @Test
    void miniParserOfficialExamples() {
        assertEquals("324", Q385.deserialize("324").toString());
        assertEquals("[123,[456,[789]]]", Q385.deserialize("[123,[456,[789]]]").toString());
        assertEquals(324, Q385.deserialize("324").getInteger());
    }

    @Test
    void miniParserEdges() {
        assertEquals("[]", Q385.deserialize("[]").toString());
        assertEquals("[-1]", Q385.deserialize("[-1]").toString());
        assertEquals("[[]]", Q385.deserialize("[[]]").toString());
        assertEquals("[[1,2],[3]]", Q385.deserialize("[[1,2],[3]]").toString());
        assertEquals(-1000000, Q385.deserialize("[-1000000]").getList().get(0).getInteger());
    }

    @Test
    void miniParserRoundTripsRandomLists() {
        Random random = new Random(385);
        for (int t = 0; t < 150; t++) {
            String serialized = build(random, 2);
            assertEquals(serialized, Q385.deserialize(serialized).toString(), serialized);
        }
    }

    private static String build(Random random, int depth) {
        if (depth == 0 || random.nextInt(3) == 0) {
            return String.valueOf(random.nextInt(2001) - 1000);
        }
        StringBuilder out = new StringBuilder("[");
        int parts = 1 + random.nextInt(3);
        for (int i = 0; i < parts; i++) {
            if (i > 0) {
                out.append(',');
            }
            out.append(build(random, depth - 1));
        }
        return out.append(']').toString();
    }
}
