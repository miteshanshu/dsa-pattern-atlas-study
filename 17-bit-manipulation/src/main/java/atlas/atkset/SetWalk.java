package atlas.atkset;

/** Writes one bit at a time into a value, keeping every result. */
public final class SetWalk {

    private SetWalk() {
    }

    public static int[] run(int value, int width, int[] positions, SetStats stats) {
        if (positions == null) {
            throw new IllegalArgumentException("a pass has positions");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        if (!Mask.fits(value, width)) {
            throw new IllegalArgumentException("the value fits the width");
        }
        int[] results = new int[positions.length + 1];
        results[0] = value;
        int held = value;
        for (int step = 0; step < positions.length; step++) {
            int position = positions[step];
            if (position < 0 || position >= width) {
                throw new IllegalArgumentException("a write names a bit inside the width");
            }
            int mask = Mask.bit(position);
            stats.record((held & mask) == mask);
            held = held | mask;
            results[step + 1] = held;
        }
        return results;
    }
}
