package atlas.atpref;

/** The AND of a range, found by shifting the two ends together until they agree. */
public final class PrefWalk {

    private PrefWalk() {
    }

    /** Shifts both ends right until they are equal, then shifts back: the shared high bits are the answer. */
    public static PrefStats andRange(int left, int right) {
        require(left, right);
        int steps = 0;
        int a = left;
        int b = right;
        while (a != b) {
            a >>>= 1;
            b >>>= 1;
            steps++;
        }
        return new PrefStats(steps, a, a << steps);
    }

    /** Builds a mask of the bits that differ somewhere in the range, then clears them. */
    public static PrefStats byMask(int left, int right) {
        require(left, right);
        int differing = left ^ right;
        int mask = 0;
        int steps = 0;
        while (differing != 0) {
            mask = (mask << 1) | 1;
            differing >>>= 1;
            steps++;
        }
        int shared = left >>> steps;
        return new PrefStats(steps, shared, left & ~mask);
    }

    private static void require(int left, int right) {
        if (left < 0 || right < 0) {
            throw new IllegalArgumentException("negative end " + left + " " + right);
        }
        if (left > right) {
            throw new IllegalArgumentException("left beyond right " + left + " " + right);
        }
    }
}
