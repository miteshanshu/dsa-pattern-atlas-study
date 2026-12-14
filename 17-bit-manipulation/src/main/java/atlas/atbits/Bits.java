package atlas.atbits;

/** A value read as a fixed number of bits, with the four operations and the single bit moves beside them. */
public final class Bits {

    public static final int WIDEST = 30;

    private Bits() {
    }

    /** A mask of the given width: that many ones in the low bits. */
    public static int mask(int width) {
        if (width < 1 || width > WIDEST) {
            throw new IllegalArgumentException("a width is between one and thirty bits");
        }
        return (1 << width) - 1;
    }

    public static int and(int left, int right) {
        return left & right;
    }

    public static int or(int left, int right) {
        return left | right;
    }

    public static int xor(int left, int right) {
        return left ^ right;
    }

    /** The complement inside the given width, which is what makes it differ from the machine's not. */
    public static int not(int value, int width) {
        return ~value & mask(width);
    }

    public static boolean bit(int value, int position) {
        if (position < 0 || position >= WIDEST) {
            throw new IllegalArgumentException("a bit position is below thirty");
        }
        return ((value >> position) & 1) == 1;
    }

    /** The value as a run of bits of the given width, most significant first. */
    public static String text(int value, int width) {
        int held = mask(width);
        StringBuilder out = new StringBuilder(width);
        for (int position = width - 1; position >= 0; position--) {
            out.append((value >> position) & 1);
        }
        if ((value & ~held) != 0) {
            throw new IllegalArgumentException("the value does not fit the width");
        }
        return out.toString();
    }
}
