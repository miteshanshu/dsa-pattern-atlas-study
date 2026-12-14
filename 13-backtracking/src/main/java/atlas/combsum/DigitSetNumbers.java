package atlas.combsum;

/** Problem 902: how many positive numbers no larger than n can be written with the given digits, each usable many times. */
public final class DigitSetNumbers {
    private DigitSetNumbers() { }

    public static int atMostNGivenDigitSet(String[] digits, int n) {
        if (digits == null || digits.length == 0 || n < 1) {
            throw new IllegalArgumentException("digits are required and n must be positive");
        }
        String limit = Integer.toString(n);
        int length = limit.length();
        int base = digits.length;
        long total = 0;
        for (int len = 1; len < length; len++) {
            total += power(base, len);
        }
        for (int i = 0; i < length; i++) {
            char here = limit.charAt(i);
            int smaller = 0;
            boolean equal = false;
            for (String digit : digits) {
                char d = digit.charAt(0);
                if (d < here) {
                    smaller++;
                } else if (d == here) {
                    equal = true;
                }
            }
            total += (long) smaller * power(base, length - i - 1);
            if (!equal) {
                return (int) total;
            }
        }
        return (int) (total + 1);
    }

    private static long power(int base, int exponent) {
        long result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }
}
