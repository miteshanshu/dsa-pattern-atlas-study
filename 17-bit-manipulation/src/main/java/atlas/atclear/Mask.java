package atlas.atclear;

/** A mask with a single one, and the mask that clears it inside a width. */
public final class Mask {

    public static final int HIGHEST = 30;

    private Mask() {
    }

    /** A mask whose only one sits at the given position, counting from zero at the low end. */
    public static int bit(int position) {
        if (position < 0 || position > HIGHEST) {
            throw new IllegalArgumentException("a position is between zero and thirty");
        }
        return 1 << position;
    }

    /** A mask of the given number of low ones, built by shifting and filling. */
    public static int ones(int width) {
        if (width < 1 || width > HIGHEST + 1) {
            throw new IllegalArgumentException("a width is between one and thirty one bits");
        }
        int mask = 0;
        for (int position = 0; position < width; position++) {
            mask |= bit(position);
        }
        return mask;
    }

    /** Every bit of the width except the named one, which is the mask that clears it. */
    public static int clearMask(int position, int width) {
        ones(width);
        if (position < 0 || position >= width) {
            throw new IllegalArgumentException("a clear names a bit inside the width");
        }
        return ones(width) & ~bit(position);
    }

    /** Whether a value is zero or more and needs no more than the given number of bits. */
    public static boolean fits(int value, int width) {
        ones(width);
        return value >= 0 && (value >>> width) == 0;
    }
}
