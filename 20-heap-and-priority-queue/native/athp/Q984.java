package atlas.athp;

/** LeetCode 984. String Without AAA or BBB. */
public final class Q984 {

    private Q984() {
    }

    /**
     * Builds a string of a copies of "a" and b copies of "b" with no three equal characters in a row.
     *
     * <p>Each round takes the letter that still has more copies left, unless the last two characters
     * are that letter, in which case it takes the other one. Taking the larger count first is what
     * keeps the two counts from drifting apart, and the exception is what stops a run of three.</p>
     */
    public static String strWithout3a3b(int a, int b) {
        StringBuilder out = new StringBuilder(a + b);
        while (a > 0 || b > 0) {
            int length = out.length();
            boolean lastTwoSame = length >= 2 && out.charAt(length - 1) == out.charAt(length - 2);
            boolean takeA;
            if (lastTwoSame) {
                takeA = out.charAt(length - 1) == 'b';
            } else {
                takeA = a >= b;
            }
            if (takeA && a > 0) {
                out.append('a');
                a--;
            } else if (b > 0) {
                out.append('b');
                b--;
            } else {
                out.append('a');
                a--;
            }
        }
        return out.toString();
    }
}
