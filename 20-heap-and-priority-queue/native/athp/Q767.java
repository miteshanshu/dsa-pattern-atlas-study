package atlas.athp;

/** LeetCode 767. Reorganize String. */
public final class Q767 {

    private Q767() {
    }

    /**
     * Rearranges the string so that no two neighbouring characters are the same, or returns the empty
     * string when that is impossible.
     *
     * <p>The reading is the row's: a max heap of the counts takes the most frequent character each
     * round, and that character is held back for one round so it cannot be placed twice in a row. A
     * character that appears more often than the places that can separate it makes the arrangement
     * impossible, which the check on the largest count decides before any placement happens.</p>
     */
    public static String reorganizeString(String s) {
        return CharRefill.byHeap(s).text();
    }
}
