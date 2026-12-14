package atlas.ipparts;

import java.math.BigInteger;

/**
 * Additive Number (LeetCode 306): choose the first two numbers, then keep taking the number that their
 * sum spells at the front of the rest of the text. BigInteger carries the sums, because thirty five
 * digits do not fit a long.
 */
public final class AdditiveNumber {
    private AdditiveNumber() { }

    public static boolean isAdditiveNumber(String num) {
        if (num == null || num.length() < 3) {
            throw new IllegalArgumentException("an additive sequence needs at least three digits");
        }
        int n = num.length();
        for (int first = 1; first <= n - 2; first++) {
            if (first > 1 && num.charAt(0) == '0') {
                break;
            }
            for (int second = first + 1; second <= n - 1; second++) {
                if (second - first > 1 && num.charAt(first) == '0') {
                    break;
                }
                BigInteger a = new BigInteger(num.substring(0, first));
                BigInteger b = new BigInteger(num.substring(first, second));
                if (rest(num, second, a, b)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean rest(String num, int start, BigInteger a, BigInteger b) {
        if (start == num.length()) {
            return true;
        }
        BigInteger sum = a.add(b);
        String spelled = sum.toString();
        if (!num.startsWith(spelled, start)) {
            return false;
        }
        return rest(num, start + spelled.length(), b, sum);
    }
}
