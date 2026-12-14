package atlas.atshift;

/** The same chain found by multiplying and dividing by powers of two, with the width applied after. */
public final class ShiftOracle {

    private ShiftOracle() {
    }

    public static int[] run(int start, int width, int[] moves) {
        if (moves == null) {
            throw new IllegalArgumentException("a chain has moves");
        }
        int held = Shift.mask(width);
        if (start < 0 || (start & ~held) != 0) {
            throw new IllegalArgumentException("the start fits the width");
        }
        int[] results = new int[moves.length + 1];
        results[0] = start;
        int value = start;
        for (int step = 0; step < moves.length; step++) {
            int move = moves[step];
            if (move > 0) {
                value = (int) (((long) value * (1L << move)) & held);
            } else if (move < 0) {
                value = value / (1 << -move);
            } else {
                throw new IllegalArgumentException("a move of zero is not a shift");
            }
            results[step + 1] = value;
        }
        return results;
    }
}
