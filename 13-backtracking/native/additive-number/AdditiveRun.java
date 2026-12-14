import java.math.BigInteger;

/**
 * Additive Number (LeetCode 306), standalone: choose the first two numbers, then keep matching the
 * number their sum spells at the front of what is left. BigInteger carries sums past the size of a long.
 */
public final class AdditiveRun {
    private AdditiveRun() { }

    public static boolean isAdditive(String num) {
        int n = num.length();
        for (int first = 1; first <= n - 2; first++) {
            if (first > 1 && num.charAt(0) == '0') {
                break;
            }
            for (int second = first + 1; second <= n - 1; second++) {
                if (second - first > 1 && num.charAt(first) == '0') {
                    break;
                }
                if (matches(num, second, new BigInteger(num.substring(0, first)), new BigInteger(num.substring(first, second)))) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean matches(String num, int start, BigInteger a, BigInteger b) {
        if (start == num.length()) {
            return true;
        }
        String spelled = a.add(b).toString();
        if (!num.startsWith(spelled, start)) {
            return false;
        }
        return matches(num, start + spelled.length(), b, a.add(b));
    }

    public static void main(String[] args) {
        System.out.println(isAdditive("112358"));
    }
}
