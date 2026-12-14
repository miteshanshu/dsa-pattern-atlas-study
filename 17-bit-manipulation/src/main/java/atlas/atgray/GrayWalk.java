package atlas.atgray;

/** The reflected code: a value's position in the sequence, and the position a code names. */
public final class GrayWalk {

    private GrayWalk() {
    }

    /** The code of a position: the position xored with itself shifted one place down. */
    public static int encode(int position) {
        require(position);
        return position ^ (position >>> 1);
    }

    /** The position a code names: fold the code down through every power of two. */
    public static int decode(int code) {
        require(code);
        int position = code;
        for (int shift = 1; shift < 32; shift <<= 1) {
            position ^= position >>> shift;
        }
        return position;
    }

    public static int[] sequence(int bits) {
        if (bits < 0 || bits > 30) {
            throw new IllegalArgumentException("bit count out of range " + bits);
        }
        int[] codes = new int[1 << bits];
        for (int position = 0; position < codes.length; position++) {
            codes[position] = encode(position);
        }
        return codes;
    }

    public static GrayStats build(int bits) {
        int[] codes = sequence(bits);
        int neighbours = 0;
        for (int i = 0; i + 1 < codes.length; i++) {
            if (oneBitApart(codes[i], codes[i + 1])) {
                neighbours++;
            }
        }
        return new GrayStats(codes.length, codes.length, neighbours);
    }

    public static boolean oneBitApart(int left, int right) {
        int differing = left ^ right;
        return differing != 0 && (differing & (differing - 1)) == 0;
    }

    private static void require(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("negative value " + value);
        }
    }
}
