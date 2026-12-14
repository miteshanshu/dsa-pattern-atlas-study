package atlas.atprefixeval;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PrefixEvalTest {

    @Test
    void lessonCountsTheReadsPushesPopsAndTheValueLeftWaiting() {
        EvalResult r = PrefixEvaluator.stack("* + 2 3 4");
        assertEquals(20, r.value());
        assertEquals(5, r.reads());
        assertEquals(5, r.pushes());
        assertEquals(4, r.pops());
        assertEquals(1, r.waiting());
    }

    @Test
    void recursiveRouteReadsTheSameTokens() {
        EvalResult r = PrefixEvaluator.recursive("* + 2 3 4");
        assertEquals(20, r.value());
        assertEquals(5, r.reads());
        assertEquals(2, r.pushes());
        assertEquals(4, r.pops());
        assertEquals(14, PrefixEvaluator.recursive("- + 5 * + 1 2 4 3").value());
    }

    @Test
    void shapesAreTheSumTheChainTheMinusAndTheDivide() {
        assertEquals(5, PrefixEvaluator.stack("+ 2 3").value());
        assertEquals(14, PrefixEvaluator.stack("- + 5 * + 1 2 4 3").value());
        assertEquals(3, PrefixEvaluator.stack("- 7 4").value());
        assertEquals(3, PrefixEvaluator.stack("/ 6 2").value());
        assertEquals(-5, PrefixEvaluator.stack("- 2 7").value());
        assertEquals(-3, PrefixEvaluator.stack("* 3 - 1 2").value());
    }

    @Test
    void aSingleOperandIsAlreadyTheValue() {
        EvalResult r = PrefixEvaluator.stack("42");
        assertEquals(42, r.value());
        assertEquals(1, r.reads());
        assertEquals(1, r.pushes());
        assertEquals(0, r.pops());
        assertEquals(1, r.waiting());
    }

    @Test
    void malformedExpressionsAreReported() {
        assertThrows(IllegalArgumentException.class, () -> PrefixEvaluator.stack("+ 1"));
        assertThrows(IllegalArgumentException.class, () -> PrefixEvaluator.stack("1 2"));
        assertThrows(IllegalArgumentException.class, () -> PrefixEvaluator.recursive("+ 1"));
        assertThrows(IllegalArgumentException.class, () -> PrefixEvaluator.stack("% 1 2"));
        assertThrows(ArithmeticException.class, () -> PrefixEvaluator.stack("/ 1 0"));
    }

    @Test
    void everyRandomExpressionAgreesWithTheSpanReference() {
        Random random = new Random(1520);
        for (int i = 0; i < 400; i++) {
            String expression = randomExpression(random, 1 + random.nextInt(4));
            assertEquals(PrefixOracle.value(expression), PrefixEvaluator.stack(expression).value(), expression);
            assertEquals(PrefixOracle.value(expression), PrefixEvaluator.recursive(expression).value(), expression);
        }
    }

    @Test
    void aValidExpressionLeavesOneValueWaiting() {
        Random random = new Random(1521);
        for (int i = 0; i < 200; i++) {
            String expression = randomExpression(random, 1 + random.nextInt(4));
            EvalResult r = PrefixEvaluator.stack(expression);
            assertEquals(1, r.waiting(), expression);
            assertEquals(r.pushes() - r.pops(), r.waiting(), expression);
        }
    }

    static String randomExpression(Random random, int depth) {
        String[] ops = {"+", "-", "*"};
        if (depth == 0 || random.nextInt(3) == 0) {
            return Integer.toString(random.nextInt(9) + 1);
        }
        return ops[random.nextInt(ops.length)] + " " + randomExpression(random, depth - 1) + " " + randomExpression(random, depth - 1);
    }
}
