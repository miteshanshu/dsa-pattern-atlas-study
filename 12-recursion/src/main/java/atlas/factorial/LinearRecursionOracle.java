package atlas.factorial;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/** Loop oracle for linear recursion: the same answers by loops and exact big integers. */
public final class LinearRecursionOracle {
    private LinearRecursionOracle() { }

    /** n! by a loop, as an exact big integer. */
    public static BigInteger factorialBig(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        BigInteger total = BigInteger.ONE;
        for (int i = 2; i <= n; i++) total = total.multiply(BigInteger.valueOf(i));
        return total;
    }

    /** n! modulo m from the exact big integer. */
    public static int factorialModBig(int n, int m) {
        return factorialBig(n).mod(BigInteger.valueOf(m)).intValue();
    }

    /** The trailing zeros of n! counted from the decimal digits of the exact value. */
    public static int trailingZerosByDigits(int n) {
        String digits = factorialBig(n).toString();
        int zeros = 0;
        for (int i = digits.length() - 1; i >= 0 && digits.charAt(i) == '0'; i--) zeros++;
        return zeros;
    }

    /** The trace of factorial(n) written by two loops. */
    public static List<String> factorialTraceLoop(int n) {
        if (n < 0) throw new IllegalArgumentException("n must not be negative");
        List<String> events = new ArrayList<>();
        for (int i = n; i >= 0; i--) events.add("call factorial(" + i + ")");
        events.add("base factorial(0) = 1");
        for (int i = 1; i <= n; i++) events.add("return factorial(" + i + ") = " + factorialBig(i));
        return events;
    }
}
