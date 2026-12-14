package atlas.power;

import java.util.ArrayList;
import java.util.List;

/** Divide and conquer power: x to the power n is x to the power n / 2 times x to the power n - n / 2. Asking the two halves as two calls repeats work and makes 2n - 1 calls, while solving one half and using it twice makes about log n calls. */
public final class PowerDivideAndConquer {
    /** The largest exponent accepted by the linear and two-call forms, so the call chain and the call count stay small. */
    public static final int MAX_LINEAR = 2000;

    private PowerDivideAndConquer() { }

    /** The power by one call for the exponent minus one, with n + 1 calls. */
    public static long linear(long base, int exponent, long mod) {
        check(base, exponent, mod, MAX_LINEAR);
        return linearFrom(base % mod, exponent, mod);
    }

    private static long linearFrom(long base, int exponent, long mod) {
        if (exponent == 0) return 1 % mod;
        return base * linearFrom(base, exponent - 1, mod) % mod;
    }

    /** The power by two separate calls for the two halves of the exponent, with 2n - 1 calls. */
    public static long twoCalls(long base, int exponent, long mod) {
        check(base, exponent, mod, MAX_LINEAR);
        return twoCallsFrom(base % mod, exponent, mod);
    }

    private static long twoCallsFrom(long base, int exponent, long mod) {
        if (exponent == 0) return 1 % mod;
        if (exponent == 1) return base % mod;
        long left = twoCallsFrom(base, exponent / 2, mod);
        long right = twoCallsFrom(base, exponent - exponent / 2, mod);
        return left * right % mod;
    }

    /** The power by one call for the half exponent, used twice, with about log n calls. */
    public static long reuse(long base, int exponent, long mod) {
        check(base, exponent, mod, Integer.MAX_VALUE);
        return reuseFrom(base % mod, exponent, mod);
    }

    private static long reuseFrom(long base, int exponent, long mod) {
        if (exponent == 0) return 1 % mod;
        long half = reuseFrom(base, exponent / 2, mod);
        long result = half * half % mod;
        if (exponent % 2 == 1) result = result * base % mod;
        return result;
    }

    /** The returns of the reuse form from the smallest exponent to the largest, as "return e value". */
    public static List<String> returnTrace(long base, int exponent, long mod) {
        check(base, exponent, mod, Integer.MAX_VALUE);
        List<String> events = new ArrayList<>();
        trace(base % mod, exponent, mod, events);
        return events;
    }

    private static long trace(long base, int exponent, long mod, List<String> events) {
        long result;
        if (exponent == 0) {
            result = 1 % mod;
        } else {
            long half = trace(base, exponent / 2, mod, events);
            result = half * half % mod;
            if (exponent % 2 == 1) result = result * base % mod;
        }
        events.add("return " + exponent + " " + result);
        return result;
    }

    /** The calls the linear form makes. */
    public static int linearCallCount(int exponent) {
        checkExponent(exponent, MAX_LINEAR);
        return exponent + 1;
    }

    /** The calls the two-call form makes. */
    public static int twoCallsCallCount(int exponent) {
        checkExponent(exponent, MAX_LINEAR);
        return exponent == 0 ? 1 : 2 * exponent - 1;
    }

    /** The calls the reuse form makes. */
    public static int reuseCallCount(int exponent) {
        checkExponent(exponent, Integer.MAX_VALUE);
        return 1 + bitLength(exponent);
    }

    private static int bitLength(int exponent) {
        return exponent == 0 ? 0 : 32 - Integer.numberOfLeadingZeros(exponent);
    }

    private static void checkExponent(int exponent, int limit) {
        if (exponent < 0 || exponent > limit) throw new IllegalArgumentException("exponent out of range: " + exponent);
    }

    private static void check(long base, int exponent, long mod, int limit) {
        if (base < 0 || base > Integer.MAX_VALUE) throw new IllegalArgumentException("base out of range: " + base);
        if (mod < 1 || mod > Integer.MAX_VALUE) throw new IllegalArgumentException("mod out of range: " + mod);
        checkExponent(exponent, limit);
    }

    static {
        if (reuse(3, 5, 1000) != 243 || twoCalls(3, 5, 1000) != 243 || linear(3, 5, 1000) != 243 || reuseCallCount(5) != 4 || twoCallsCallCount(5) != 9) throw new AssertionError("lesson drift");
    }
}
