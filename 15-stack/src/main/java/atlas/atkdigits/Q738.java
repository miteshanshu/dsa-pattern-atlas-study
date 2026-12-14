package atlas.atkdigits;

/**
 * 738. Monotone Increasing Digits.
 *
 * <p>A digit that is larger than the one after it has to come down, and everything after it becomes a nine, so one walk
 * from the right finds the first descent and the answer is written in one more pass.
 */
public final class Q738 {
    private Q738() {
    }

    public static int monotoneIncreasingDigits(int n) {
        char[] digits = Integer.toString(n).toCharArray();
        int marker = digits.length;
        for (int i = digits.length - 1; i > 0; i--) {
            if (digits[i - 1] > digits[i]) {
                digits[i - 1]--;
                marker = i;
            }
        }
        for (int i = marker; i < digits.length; i++) {
            digits[i] = '9';
        }
        return Integer.parseInt(new String(digits));
    }
}
