package atlas.atkbit;

/** Asks whether one named bit of a value is set, one question at a time. */
public final class KbitWalk {

    private KbitWalk() {
    }

    public static boolean[] run(int value, int width, int[] queries, KbitStats stats) {
        if (queries == null) {
            throw new IllegalArgumentException("a pass has questions");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        if (!Mask.fits(value, width)) {
            throw new IllegalArgumentException("the value fits the width");
        }
        boolean[] answers = new boolean[queries.length];
        for (int step = 0; step < queries.length; step++) {
            int position = queries[step];
            if (position < 0 || position >= width) {
                throw new IllegalArgumentException("a question asks about a bit inside the width");
            }
            int mask = Mask.bit(position);
            boolean set = (value & mask) == mask;
            answers[step] = set;
            stats.record(position, set);
        }
        return answers;
    }
}
