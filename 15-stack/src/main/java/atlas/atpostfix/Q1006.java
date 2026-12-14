package atlas.atpostfix;

/** 1006: the clumsy factorial, where the four operations cycle in a fixed order. */
public final class Q1006 {
    private Q1006() {
    }

    public static int clumsy(int n) {
        String ops = "*/+-";
        int total = 0;
        int term = n;
        int sign = 1;
        int phase = 0;
        for (int i = n - 1; i >= 1; i--) {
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
            phase = (phase + 1) % 4;
        }
        total += sign * term;
        return total;
    }
}
