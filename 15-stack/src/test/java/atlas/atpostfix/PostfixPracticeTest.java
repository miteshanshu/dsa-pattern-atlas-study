package atlas.atpostfix;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PostfixPracticeTest {
    @Test
    void clumsyOfficialExamples() {
        assertEquals(7, Q1006.clumsy(4));
        assertEquals(12, Q1006.clumsy(10));
    }

    @Test
    void clumsySmallValues() {
        assertEquals(1, Q1006.clumsy(1));
        assertEquals(2, Q1006.clumsy(2));
        assertEquals(6, Q1006.clumsy(3));
        assertEquals(7, Q1006.clumsy(5));
    }

    @Test
    void equationOfficialExamples() {
        assertEquals("x=2", Q640.solveEquation("x+5-3+x=6+x-2"));
        assertEquals("Infinite solutions", Q640.solveEquation("x=x"));
        assertEquals("x=0", Q640.solveEquation("2x=x"));
    }

    @Test
    void equationEdges() {
        assertEquals("x=-1", Q640.solveEquation("x+1=0"));
        assertEquals("No solution", Q640.solveEquation("x=x+1"));
        assertEquals("x=3", Q640.solveEquation("3=x"));
        assertEquals("Infinite solutions", Q640.solveEquation("0x=0"));
        assertEquals("Infinite solutions", Q640.solveEquation("0=0"));
    }

    @Test
    void clumsyMatchesAStepByStepSimulation() {
        for (int n = 1; n <= 200; n++) {
            int term = n;
            int total = 0;
            int sign = 1;
            String ops = "*/+-";
            for (int i = n - 1, phase = 0; i >= 1; i--, phase = (phase + 1) % 4) {
                char op = ops.charAt(phase);
                if (op == '*') {
                    term *= i;
                } else if (op == '/') {
                    term /= i;
                } else {
                    total += sign * term;
                    sign = op == '+' ? 1 : -1;
                    term = i;
                }
            }
            total += sign * term;
            assertEquals(total, Q1006.clumsy(n), "n=" + n);
        }
    }

    @Test
    void equationMatchesAPlainSolve() {
        Random random = new Random(640);
        for (int t = 0; t < 120; t++) {
            int a = random.nextInt(7) - 3;
            int b = random.nextInt(7) - 3;
            int c = random.nextInt(7) - 3;
            int d = random.nextInt(7) - 3;
            String equation = side(a, b) + "=" + side(c, d);
            assertEquals(plain(a, b, c, d), Q640.solveEquation(equation), equation);
        }
    }

    private static String side(int coef, int constant) {
        StringBuilder s = new StringBuilder();
        if (coef != 0) {
            s.append(coef == 1 ? "x" : coef == -1 ? "-x" : coef + "x");
        }
        if (constant != 0 || s.length() == 0) {
            if (s.length() > 0) {
                s.append(constant > 0 ? "+" : "-");
                s.append(Math.abs(constant));
            } else {
                s.append(constant);
            }
        }
        return s.toString();
    }

    private static String plain(int a, int b, int c, int d) {
        int left = a - c;
        int right = d - b;
        if (left == 0) {
            return right == 0 ? "Infinite solutions" : "No solution";
        }
        return "x=" + (right / left);
    }
}
