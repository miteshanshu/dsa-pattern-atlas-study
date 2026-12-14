package atlas.atbits;

/** Applies a chain of operations to a value, keeping every result so the walk can be read back. */
public final class BitWalk {

    private BitWalk() {
    }

    public static int[] run(int start, int width, BitOp[] ops, int[] operands, BitStats stats) {
        if (ops == null || operands == null) {
            throw new IllegalArgumentException("a chain has operations and operands");
        }
        if (ops.length != operands.length) {
            throw new IllegalArgumentException("every step has one operation and one operand");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        int held = Bits.mask(width);
        if ((start & ~held) != 0) {
            throw new IllegalArgumentException("the start fits the width");
        }
        int[] results = new int[ops.length + 1];
        results[0] = start;
        int value = start;
        for (int step = 0; step < ops.length; step++) {
            if (ops[step] == null) {
                throw new IllegalArgumentException("a step has an operation");
            }
            if ((operands[step] & ~held) != 0) {
                throw new IllegalArgumentException("an operand fits the width");
            }
            int before = value;
            value = ops[step].apply(value, operands[step]);
            if (ops[step] == BitOp.NOT) {
                stats.recordFlip();
            }
            if (value != before) {
                stats.recordStep(width);
            }
            results[step + 1] = value;
        }
        return results;
    }
}
