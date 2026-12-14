package atlas.atkbit;

/** The same questions answered by writing the value out as bits and reading the character. */
public final class KbitOracle {

    private KbitOracle() {
    }

    public static boolean[] run(int value, int width, int[] queries) {
        if (queries == null) {
            throw new IllegalArgumentException("a pass has questions");
        }
        if (!Mask.fits(value, width)) {
            throw new IllegalArgumentException("the value fits the width");
        }
        char[] bits = new char[width];
        int held = value;
        for (int position = 0; position < width; position++) {
            bits[width - 1 - position] = (held & 1) == 1 ? '1' : '0';
            held >>= 1;
        }
        boolean[] answers = new boolean[queries.length];
        for (int step = 0; step < queries.length; step++) {
            int position = queries[step];
            if (position < 0 || position >= width) {
                throw new IllegalArgumentException("a question asks about a bit inside the width");
            }
            answers[step] = bits[width - 1 - position] == '1';
        }
        return answers;
    }
}
