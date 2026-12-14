package atlas.atprefix;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefixTest {
    @Test
    void bothRoutesAgreeOnLesson() {
        assertEquals("+a*bc", InfixToPrefix.stack("a+b*c").prefix());
        assertEquals("+a*bc", InfixToPrefix.recursive("a+b*c").prefix());
    }

    @Test
    void lessonReadsAndStackWork() {
        PrefixResult r = InfixToPrefix.stack("a+b*c");
        assertEquals(5, r.reads());
        assertEquals(2, r.pushes());
        assertEquals(2, r.pops());
        assertEquals(0, r.waiting());
    }

    @Test
    void bracketsChangeTheOrder() {
        assertEquals("*a+bc", InfixToPrefix.stack("a*(b+c)").prefix());
        assertEquals("*+ab-cd", InfixToPrefix.stack("(a+b)*(c-d)").prefix());
        assertEquals("+ab", InfixToPrefix.stack("((a+b))").prefix());
        assertEquals("/*a+bcd", InfixToPrefix.stack("a*(b+c)/d").prefix());
    }

    @Test
    void equalPrecedenceIsLeftToRightExceptPower() {
        assertEquals("--abc", InfixToPrefix.stack("a-b-c").prefix());
        assertEquals("-+abc", InfixToPrefix.stack("a+b-c").prefix());
        assertEquals("^a^bc", InfixToPrefix.stack("a^b^c").prefix());
        assertEquals("+-a*bcd", InfixToPrefix.stack("a-b*c+d").prefix());
    }

    @Test
    void atomsPassThrough() {
        assertEquals("a", InfixToPrefix.stack("a").prefix());
        assertEquals("a", InfixToPrefix.stack("(a)").prefix());
        assertEquals(0, InfixToPrefix.stack("a").pushes());
        assertEquals(1, InfixToPrefix.stack("a").reads());
    }

    @Test
    void randomExpressionsAgreeWithTheSplitReference() {
        Random random = new Random(1518);
        for (int t = 0; t < 200; t++) {
            String infix = build(random, 2);
            String expected = PrefixOracle.toPrefix(infix);
            assertEquals(expected, InfixToPrefix.stack(infix).prefix(), infix);
            assertEquals(expected, InfixToPrefix.recursive(infix).prefix(), infix);
            assertEquals(PrefixOracle.evaluate(expected), PrefixOracle.evaluate(InfixToPrefix.stack(infix).prefix()), infix);
            PrefixResult r = InfixToPrefix.stack(infix);
            assertTrue(r.reads() == infix.length());
            assertEquals(r.pushes(), r.pops());
        }
    }

    private static String build(Random random, int depth) {
        int kind = random.nextInt(3);
        if (kind == 0 || depth == 0) {
            return String.valueOf((char) ('1' + random.nextInt(9)));
        }
        if (kind == 1) {
            return "(" + build(random, depth - 1) + ")";
        }
        char op = "+-*".charAt(random.nextInt(3));
        return build(random, depth - 1) + op + build(random, depth - 1);
    }
}
