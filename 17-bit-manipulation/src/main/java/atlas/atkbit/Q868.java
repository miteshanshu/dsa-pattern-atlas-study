package atlas.atkbit;

/** 868. Binary Gap. */
public final class Q868 {

    private Q868() {
    }

    /** The longest distance between two neighbouring set bits, and zero when there is no pair. */
    public static int binaryGap(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("the number is at least one");
        }
        int width = 0;
        int held = n;
        while (held != 0) {
            held >>= 1;
            width++;
        }
        int best = 0;
        int previous = -1;
        for (int position = 0; position < width; position++) {
            int mask = Mask.bit(position);
            if ((n & mask) == mask) {
                if (previous >= 0 && position - previous > best) {
                    best = position - previous;
                }
                previous = position;
            }
        }
        return best;
    }
}
