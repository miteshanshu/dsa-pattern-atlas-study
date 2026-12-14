package atlas.atkbit;

/** 342. Power of Four. */
public final class Q342 {

    private static final int EVEN_POSITIONS = 0x55555555;

    private Q342() {
    }

    /** Whether the number is four raised to a whole power. */
    public static boolean isPowerOfFour(int n) {
        if (n <= 0) {
            return false;
        }
        boolean single = (n & (n - 1)) == 0;
        boolean evenPosition = (n & EVEN_POSITIONS) != 0;
        return single && evenPosition;
    }
}
