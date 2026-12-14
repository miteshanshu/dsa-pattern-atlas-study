package atlas.atdpc;

/** 191. Number of 1 Bits. */
public final class Q191 {

    private Q191() {
    }

    public static int hammingWeight(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative value " + n);
        }
        int remaining = n;
        int bits = 0;
        while (remaining != 0) {
            bits += remaining & 1;
            remaining >>>= 1;
        }
        return bits;
    }
}
