package atlas.atshift;

/** Applies a chain of shifts to a value, a positive move being left and a negative one right. */
public final class ShiftWalk {

    private ShiftWalk() {
    }

    public static int[] run(int start, int width, int[] moves, ShiftStats stats) {
        if (moves == null) {
            throw new IllegalArgumentException("a chain has moves");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        Shift.mask(width);
        if (start < 0 || (start & ~Shift.mask(width)) != 0) {
            throw new IllegalArgumentException("the start fits the width");
        }
        int[] results = new int[moves.length + 1];
        results[0] = start;
        int value = start;
        for (int step = 0; step < moves.length; step++) {
            int move = moves[step];
            if (move > 0) {
                int lost = Shift.lostLeft(value, move, width);
                value = Shift.left(value, move, width);
                stats.recordLeft(lost);
            } else if (move < 0) {
                int bits = -move;
                int lost = Shift.lostRight(value, bits, width);
                value = Shift.right(value, bits, width);
                stats.recordRight(lost);
            } else {
                throw new IllegalArgumentException("a move of zero is not a shift");
            }
            results[step + 1] = value;
        }
        return results;
    }
}
