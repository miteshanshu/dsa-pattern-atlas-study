package atlas.atclear;

/** The same clears found by taking the mask away when the bit is set, which is arithmetic rather than a bit operation. */
public final class ClearOracle {

    private ClearOracle() {
    }

    public static int[] run(int value, int width, int[] positions) {
        if (positions == null) {
            throw new IllegalArgumentException("a pass has positions");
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
                throw new IllegalArgumentException("a clear names a bit inside the width");
            }
            int mask = Mask.bit(position);
            if ((held & mask) == mask) {
                held = held - mask;
            }
            results[step + 1] = held;
        }
        return results;
    }
}
