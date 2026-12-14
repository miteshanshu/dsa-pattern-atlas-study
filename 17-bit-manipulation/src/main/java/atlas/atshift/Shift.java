package atlas.atshift;

/** A value moved left or right inside a width, with the bits that leave the width reported rather than lost. */
public final class Shift {

    public static final int WIDEST = 30;

    private Shift() {
    }

    public static int mask(int width) {
        if (width < 1 || width > WIDEST) {
            throw new IllegalArgumentException("a width is between one and thirty bits");
        }
        return (1 << width) - 1;
    }

    /** The value moved left, with the bits pushed past the width dropped, and how many were dropped. */
    public static int left(int value, int bits, int width) {
        check(value, width);
        if (bits < 0 || bits > width) {
            throw new IllegalArgumentException("a left shift moves between zero and the width");
        }
        return (value << bits) & mask(width);
    }

    /** How many bits a left shift pushes past the width. */
    public static int lostLeft(int value, int bits, int width) {
        check(value, width);
        if (bits < 0 || bits > width) {
            throw new IllegalArgumentException("a left shift moves between zero and the width");
        }
        int moved = value << bits;
        int kept = moved & mask(width);
        return moved == kept ? 0 : countBits(moved ^ kept);
    }

    /** The value moved right, with zeros arriving on the left. */
    public static int right(int value, int bits, int width) {
        check(value, width);
        if (bits < 0 || bits > width) {
            throw new IllegalArgumentException("a right shift moves between zero and the width");
        }
        return (value & mask(width)) >>> bits;
    }

    /** How many bits a right shift pushes out of the low end. */
    public static int lostRight(int value, int bits, int width) {
        check(value, width);
        if (bits < 0 || bits > width) {
            throw new IllegalArgumentException("a right shift moves between zero and the width");
        }
        int held = value & mask(width);
        int kept = held >>> bits;
        return countBits(held ^ (kept << bits));
    }

    /** The number of bits a value needs, and one for zero. */
    public static int widthOf(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("the value is zero or more");
        }
        int width = 1;
        int held = value;
        while (held > 1) {
            held >>= 1;
            width++;
        }
        return width;
    }

    private static int countBits(int value) {
        int count = 0;
        int held = value;
        while (held != 0) {
            held &= held - 1;
            count++;
        }
        return count;
    }

    private static void check(int value, int width) {
        mask(width);
        if (value < 0) {
            throw new IllegalArgumentException("the value is zero or more");
        }
        if ((value & ~mask(width)) != 0) {
            throw new IllegalArgumentException("the value fits the width");
        }
    }
}
