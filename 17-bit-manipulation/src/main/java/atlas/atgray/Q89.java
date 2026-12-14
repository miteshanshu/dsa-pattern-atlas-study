package atlas.atgray;

/** 89. Gray Code. */
public final class Q89 {

    private Q89() {
    }

    public static int[] grayCode(int bits) {
        if (bits < 1 || bits > 16) {
            throw new IllegalArgumentException("bit count out of range " + bits);
        }
        int[] codes = new int[1 << bits];
        for (int position = 0; position < codes.length; position++) {
            codes[position] = position ^ (position >>> 1);
        }
        return codes;
    }
}
