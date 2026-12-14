package atlas.atbst;

/** LeetCode 414. Third Maximum Number. */
public final class Q414 {

    private Q414() {
    }

    /**
     * The third distinct maximum, or the largest value when there are fewer than three.
     *
     * <p>Each of the three values is the predecessor of the one before it: the largest, then the
     * largest below it, then the largest below that. Keeping three slots and shifting them is the
     * array form of taking a predecessor twice.</p>
     */
    public static int thirdMax(int[] nums) {
        Long first = null;
        Long second = null;
        Long third = null;
        for (int value : nums) {
            long current = value;
            if ((first != null && current == first) || (second != null && current == second)
                    || (third != null && current == third)) {
                continue;
            }
            if (first == null || current > first) {
                third = second;
                second = first;
                first = current;
            } else if (second == null || current > second) {
                third = second;
                second = current;
            } else if (third == null || current > third) {
                third = current;
            }
        }
        if (third == null) {
            return (int) (long) first;
        }
        return (int) (long) third;
    }
}
