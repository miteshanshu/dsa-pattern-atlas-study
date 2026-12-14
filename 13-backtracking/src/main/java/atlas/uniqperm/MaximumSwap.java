package atlas.uniqperm;

/**
 * Maximum Swap (LeetCode 670): one swap of two digits, at most, and the largest number it can make.
 * The swap only helps if a larger digit waits further right, and when several copies of that digit
 * wait there, the rightmost copy is the one to take, because it leaves the earlier copies in place.
 */
public final class MaximumSwap {
    private MaximumSwap() { }

    /** The largest number that one swap of two digits can make, or the number itself. */
    public static int maximumSwap(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("num must not be negative");
        }
        char[] digits = Integer.toString(num).toCharArray();
        int[] lastSeen = new int[10];
        for (int index = 0; index < digits.length; index++) {
            lastSeen[digits[index] - '0'] = index;
        }
        for (int index = 0; index < digits.length; index++) {
            for (int digit = 9; digit > digits[index] - '0'; digit--) {
                if (lastSeen[digit] > index) {
                    char held = digits[index];
                    digits[index] = digits[lastSeen[digit]];
                    digits[lastSeen[digit]] = held;
                    return Integer.parseInt(new String(digits));
                }
            }
        }
        return num;
    }

    /** The largest number any single swap can make, by trying every pair, for short inputs only. */
    public static int maximumSwapByPairs(int num) {
        char[] digits = Integer.toString(num).toCharArray();
        int best = num;
        for (int one = 0; one < digits.length; one++) {
            for (int other = one + 1; other < digits.length; other++) {
                char held = digits[one];
                digits[one] = digits[other];
                digits[other] = held;
                best = Math.max(best, Integer.parseInt(new String(digits)));
                held = digits[one];
                digits[one] = digits[other];
                digits[other] = held;
            }
        }
        return best;
    }
}
