package atlas.atbst;

/** LeetCode 744. Find Smallest Letter Greater Than Target. */
public final class Q744 {

    private Q744() {
    }

    /**
     * The smallest letter strictly greater than the target, wrapping to the first when there is none.
     *
     * <p>The letters are sorted, so the question is the successor of the target in the array: the
     * first letter after it. The wrap is the case the tree does not have, where the successor of
     * the largest value is the smallest.</p>
     */
    public static char nextGreatestLetter(char[] letters, char target) {
        int low = 0;
        int high = letters.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (letters[middle] <= target) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return letters[low % letters.length];
    }
}
