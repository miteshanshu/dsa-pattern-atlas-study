package atlas.atpostfix;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PostfixTest {
    @Test
    void bothRoutesAgreeOnLesson() {
        assertEquals("abc*+", ShuntingYard.stack("a+b*c").postfix());
        assertEquals("abc*+", ShuntingYard.recursive("a+b*c").postfix());
    }

    @Test
    void lessonReadsAndStackWork() {
        ShuntResult r = ShuntingYard.stack("a+b*c");
        assertEquals(5, r.reads());
        assertEquals(2, r.pushes());
        assertEquals(2, r.pops());
        assertEquals(0, r.waiting());
    }

    @Test
    void bracketsChangeTheOrder() {
        assertEquals("abc+*", ShuntingYard.stack("a*(b+c)").postfix());
        assertEquals("ab+cd-*", ShuntingYard.stack("(a+b)*(c-d)").postfix());
        assertEquals("ab+", ShuntingYard.stack("((a+b))").postfix());
        assertEquals("abc+*d/", ShuntingYard.stack("a*(b+c)/d").postfix());
    }

    @Test
    void equalPrecedenceIsLeftToRightExceptPower() {
        assertEquals("ab-c-", ShuntingYard.stack("a-b-c").postfix());
        assertEquals("abc*+", ShuntingYard.stack("a+b*c").postfix());
        assertEquals("abc^^", ShuntingYard.stack("a^b^c").postfix());
    }

    @Test
    void atomsPassThrough() {
        assertEquals("a", ShuntingYard.stack("a").postfix());
        assertEquals("a", ShuntingYard.stack("(a)").postfix());
        assertEquals(0, ShuntingYard.stack("a").pushes());
        assertEquals(0, ShuntingYard.stack("a").pops());
        assertEquals(1, ShuntingYard.stack("a").reads());
    }

    @Test
    void randomExpressionsAgreeWithTheSplitReference() {
        Random random = new Random(1517);
        for (int t = 0; t < 200; t++) {
            String infix = build(random, 2);
            String expected = PostfixOracle.toPostfix(infix);
            assertEquals(expected, ShuntingYard.stack(infix).postfix(), infix);
            assertEquals(expected, ShuntingYard.recursive(infix).postfix(), infix);
            assertEquals(PostfixOracle.evaluate(expected), PostfixOracle.evaluate(ShuntingYard.stack(infix).postfix()), infix);
            ShuntResult r = ShuntingYard.stack(infix);
            assertTrue(r.reads() >= infix.length());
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
        char op = "+-*/".charAt(random.nextInt(4));
        return build(random, depth - 1) + op + build(random, depth - 1);
    }
}
