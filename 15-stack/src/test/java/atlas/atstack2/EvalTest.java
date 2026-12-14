package atlas.atstack2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class EvalTest {
    @Test
    void bothRoutesAgreeOnLesson() {
        assertEquals(20, PostfixEvaluator.stack("23+4*").value());
        assertEquals(20, PostfixEvaluator.recursive("23+4*").value());
    }

    @Test
    void lessonCountsAreReadsPushesAndPops() {
        EvalResult r = PostfixEvaluator.stack("23+4*");
        assertEquals(5, r.reads());
        assertEquals(5, r.pushes());
        assertEquals(4, r.pops());
        assertEquals(1, r.waiting());
    }

    @Test
    void eachOperatorIsChecked() {
        assertEquals(5, PostfixEvaluator.stack("23+").value());
        assertEquals(14, PostfixEvaluator.stack("34+2*").value());
        assertEquals(3, PostfixEvaluator.stack("52-").value());
        assertEquals(3, PostfixEvaluator.stack("93/").value());
        assertEquals(9, PostfixEvaluator.stack("23+4+").value());
    }

    @Test
    void operandOrderMatters() {
        assertEquals(-3, PostfixEvaluator.stack("25-").value());
        assertEquals(3, PostfixEvaluator.stack("52-").value());
        assertEquals(2, PostfixEvaluator.stack("84/").value());
    }

    @Test
    void randomPostfixAgreesWithTheRewriteReference() {
        Random random = new Random(1519);
        for (int t = 0; t < 200; t++) {
            String postfix = build(random, 2);
            int expected = EvalOracle.evaluate(postfix);
            assertEquals(expected, PostfixEvaluator.stack(postfix).value(), postfix);
            assertEquals(expected, PostfixEvaluator.recursive(postfix).value(), postfix);
            EvalResult r = PostfixEvaluator.stack(postfix);
            assertEquals(postfix.length(), r.reads());
            assertEquals(1, r.waiting());
        }
    }

    private static String build(Random random, int depth) {
        if (depth == 0 || random.nextInt(3) == 0) {
            return String.valueOf(1 + random.nextInt(4));
        }
        char op = "+-*".charAt(random.nextInt(3));
        return build(random, depth - 1) + build(random, depth - 1) + op;
    }
}
