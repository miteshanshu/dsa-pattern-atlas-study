package atlas.atbits;

/** The same chain found one bit at a time, with no operation on the whole value. */
public final class BitOracle {

    private BitOracle() {
    }

    public static int[] run(int start, int width, BitOp[] ops, int[] operands) {
        if (ops == null || operands == null) {
            throw new IllegalArgumentException("a chain has operations and operands");
        }
        if (ops.length != operands.length) {
            throw new IllegalArgumentException("every step has one operation and one operand");
        }
        int held = Bits.mask(width);
        if ((start & ~held) != 0) {
            throw new IllegalArgumentException("the start fits the width");
        }
        int[] results = new int[ops.length + 1];
        results[0] = start;
        int value = start;
        for (int step = 0; step < ops.length; step++) {
            int next = 0;
            for (int position = 0; position < width; position++) {
                int a = (value >> position) & 1;
                int b = (operands[step] >> position) & 1;
                int bit = switch (ops[step]) {
                    case AND -> a & b;
                    case OR -> a | b;
                    case XOR -> a ^ b;
                    case NOT -> a == 0 ? 1 : 0;
                };
                next |= bit << position;
            }
            value = next;
            results[step + 1] = value;
        }
        return results;
    }
}
