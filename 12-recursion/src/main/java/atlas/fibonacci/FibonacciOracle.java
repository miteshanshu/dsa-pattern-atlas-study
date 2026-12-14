package atlas.fibonacci;

import java.math.BigInteger;

/** Loop oracle for the Fibonacci lesson: the same answers by a loop and exact big integers. */
public final class FibonacciOracle {
    private FibonacciOracle() { }

    /** Fibonacci number n by a loop, as an exact big integer. */
    public static BigInteger fibBig(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        BigInteger a = BigInteger.ZERO, b = BigInteger.ONE;
        for (int i = 0; i < n; i++) {
            BigInteger next = a.add(b);
            a = b;
            b = next;
        }
        return a;
    }

    /** Fibonacci number n modulo m from the exact big integer. */
    public static int fibModBig(int n, int m) {
        return fibBig(n).mod(BigInteger.valueOf(m)).intValue();
    }

    /** The calls of the plain version for n, from the closed count 2 * fib(n + 1) - 1. */
    public static BigInteger plainCallsByFormula(int n) {
        return fibBig(n + 1).multiply(BigInteger.TWO).subtract(BigInteger.ONE);
    }
}
