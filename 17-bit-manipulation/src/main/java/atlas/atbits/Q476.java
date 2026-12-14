package atlas.atbits;

/** 476. Number Complement. */
public final class Q476 {

    private Q476() {
    }

    /** The number with every bit of its own binary form flipped, and no leading zero counted. */
    public static int findComplement(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("the number is zero or more");
        }
        int width = 0;
        int held = num;
        while (held != 0) {
            width++;
            held >>= 1;
        }
        if (width == 0) {
            return 1;
        }
        return Bits.not(num, width);
    }
}
