package atlas.atkbit;

import java.util.Arrays;

/** The lesson's questions about one value, the oracle beside it and the official examples of both problems. */
public final class KbitDemo {

    private KbitDemo() {
    }

    public static void main(String[] args) {
        int[] queries = {0, 1, 2, 3, 4};
        System.out.println("lesson: thirteen over five bits, asked from bit zero up");
        KbitStats stats = new KbitStats();
        boolean[] answers = KbitWalk.run(13, 5, queries, stats);
        for (int step = 0; step < queries.length; step++) {
            System.out.println("bit " + queries[step] + " " + (answers[step] ? "set" : "clear"));
        }
        System.out.println("counters " + stats);
        System.out.println("oracle agrees " + Arrays.equals(KbitOracle.run(13, 5, queries), answers));
        System.out.println("mask of bit three " + Mask.bit(3) + ", mask of five bits " + Mask.ones(5));
        System.out.println("342 16 -> " + Q342.isPowerOfFour(16));
        System.out.println("342 5 -> " + Q342.isPowerOfFour(5));
        System.out.println("342 1 -> " + Q342.isPowerOfFour(1));
        System.out.println("868 22 -> " + Q868.binaryGap(22));
        System.out.println("868 8 -> " + Q868.binaryGap(8));
        System.out.println("868 5 -> " + Q868.binaryGap(5));
    }
}
