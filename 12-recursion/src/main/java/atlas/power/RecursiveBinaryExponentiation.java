package atlas.power;

import java.util.ArrayList;
import java.util.List;

/** Binary exponentiation by recursion: an odd exponent takes one factor of the base out and an even exponent squares the base and halves the exponent, so the exponent loses one bit every two calls at most. */
public final class RecursiveBinaryExponentiation {
    private RecursiveBinaryExponentiation() { }

    /** The base to the power exponent modulo mod, for a base from 0 to 2^31 - 1, an exponent from 0 to 2^31 - 1 and a mod from 1 to 2^31 - 1. */
    public static long power(long base, int exponent, long mod) {
        check(base, exponent, mod);
        return powerFrom(base % mod, exponent, mod);
    }

    private static long powerFrom(long base, int exponent, long mod) {
        if (exponent == 0) return 1 % mod;
        if (exponent % 2 == 1) return base * powerFrom(base, exponent - 1, mod) % mod;
        return powerFrom(base * base % mod, exponent / 2, mod);
    }

    /** The returns of every call from the exponent 0 up, as "return base exponent value", where the base is the squared base of that call. */
    public static List<String> returnTrace(long base, int exponent, long mod) {
        check(base, exponent, mod);
        List<String> events = new ArrayList<>();
        trace(base % mod, exponent, mod, events);
        return events;
    }

    private static long trace(long base, int exponent, long mod, List<String> events) {
        long result;
        if (exponent == 0) result = 1 % mod;
        else if (exponent % 2 == 1) result = base * trace(base, exponent - 1, mod, events) % mod;
        else result = trace(base * base % mod, exponent / 2, mod, events);
        events.add("return " + base + " " + exponent + " " + result);
        return result;
    }

    /** The binary digits of the exponent, which decide which calls take a factor out. */
    public static String exponentBits(int exponent) {
        if (exponent < 0) throw new IllegalArgumentException("exponent out of range: " + exponent);
        return Integer.toBinaryString(exponent);
    }

    /** The calls made, which is the number of binary digits plus the number of ones, and 1 for the exponent 0. */
    public static int callCount(int exponent) {
        if (exponent < 0) throw new IllegalArgumentException("exponent out of range: " + exponent);
        return exponent == 0 ? 1 : (32 - Integer.numberOfLeadingZeros(exponent)) + Integer.bitCount(exponent);
    }

    /** The multiplications made, which is callCount - 1 for an exponent above 0 and 0 for the exponent 0. */
    public static int multiplicationCount(int exponent) {
        return exponent == 0 ? 0 : callCount(exponent) - 1;
    }

    private static void check(long base, int exponent, long mod) {
        if (base < 0 || base > Integer.MAX_VALUE) throw new IllegalArgumentException("base out of range: " + base);
        if (mod < 1 || mod > Integer.MAX_VALUE) throw new IllegalArgumentException("mod out of range: " + mod);
        if (exponent < 0) throw new IllegalArgumentException("exponent out of range: " + exponent);
    }

    static {
        if (power(3, 5, 1000) != 243 || callCount(5) != 5 || returnTrace(3, 5, 1000).size() != 5 || !exponentBits(5).equals("101")) throw new AssertionError("lesson drift");
    }
}
