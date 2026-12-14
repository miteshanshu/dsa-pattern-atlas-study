package atlas.greedy;

/**
 * Decides whether a string of brackets and wildcards can be read as a valid parenthesis string.
 *
 * <p>The range reading keeps the smallest and largest number of brackets that could still be open, so a
 * wildcard widens the range instead of choosing a side, and the string is valid when the smallest count
 * reaches zero without the largest ever going below it.</p>
 */
public final class Q678 {

    private Q678() {
    }

    /** True when some reading of the wildcards makes the string valid. */
    public static boolean checkValid(String s) {
        return ParenWildcards.checkValid(s);
    }

    /** The same verdict from the set of reachable open counts. */
    public static boolean checkValidReachable(String s) {
        return ParenWildcards.checkValidReachable(s);
    }

    /** The same verdict by trying every reading of every wildcard. */
    public static boolean brute(String s) {
        return ParenWildcards.checkValidBrute(s);
    }
}
