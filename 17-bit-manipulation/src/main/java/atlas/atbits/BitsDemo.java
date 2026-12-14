package atlas.atbits;

import java.util.Arrays;

/** The lesson's chain, the truth table beside it, the oracle and the official examples of both problems. */
public final class BitsDemo {

    private BitsDemo() {
    }

    public static void main(String[] args) {
        System.out.println("lesson: twelve over four bits, then and ten, or three, xor five and not");
        BitOp[] ops = {BitOp.AND, BitOp.OR, BitOp.XOR, BitOp.NOT};
        int[] operands = {10, 3, 5, 4};
        BitStats stats = new BitStats();
        int[] results = BitWalk.run(12, 4, ops, operands, stats);
        for (int step = 0; step <= ops.length; step++) {
            System.out.println("step " + step + " " + (step == 0 ? "start" : ops[step - 1].label()) + " " + results[step]);
        }
        System.out.println("counters " + stats);
        System.out.println("oracle agrees " + Arrays.equals(BitOracle.run(12, 4, ops, operands), results));
        System.out.println("truth table " + Arrays.toString(TruthTable.rows()));
        System.out.println("461 first -> " + Q461.hammingDistance(1, 4));
        System.out.println("461 second -> " + Q461.hammingDistance(3, 1));
        System.out.println("476 first -> " + Q476.findComplement(5));
        System.out.println("476 second -> " + Q476.findComplement(1));
    }
}
