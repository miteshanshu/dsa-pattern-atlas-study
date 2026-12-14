package atlas.balanceops;

/**
 * Problem 1963, Minimum Number of Swaps to Make the String Balanced.
 * A closing bracket that arrives with nothing open has to be swapped with an opening bracket from the end,
 * and each swap fixes two of them, so the answer is the count of those rounded up by half.
 */
public final class Q1963 {
    private Q1963() {
    }

    public static int minSwaps(String s) {
        int open = 0;
        int unmatched = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '[') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                unmatched++;
            }
        }
        return (unmatched + 1) / 2;
    }
}
