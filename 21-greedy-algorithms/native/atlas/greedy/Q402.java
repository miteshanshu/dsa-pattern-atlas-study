package atlas.greedy;

/**
 * Removes k digits from a number so that the remaining digits form the smallest number.
 *
 * <p>The stack reading pops a digit when the next one is smaller and removals remain, trims the tail if any
 * removals are left, and drops leading zeros.</p>
 */
public final class Q402 {

    private Q402() {
    }

    /** The smallest number left after removing k digits. */
    public static String removeKdigits(String num, int k) {
        return RemoveKDigits.remove(num, k);
    }

    /** The same answer from the window reading. */
    public static String removeByWindow(String num, int k) {
        return RemoveKDigits.removeByWindow(num, k);
    }

    /** The same answer by trying every set of k positions. */
    public static String brute(String num, int k) {
        return RemoveKDigits.brute(num, k);
    }
}
