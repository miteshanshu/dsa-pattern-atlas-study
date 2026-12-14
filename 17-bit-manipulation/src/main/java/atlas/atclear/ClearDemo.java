package atlas.atclear;

import java.util.Arrays;

/** The lesson's clears, the oracle beside it and the official examples of both problems. */
public final class ClearDemo {

    private ClearDemo() {
    }

    public static void main(String[] args) {
        int[] positions = {1, 2, 3};
        System.out.println("lesson: thirteen over five bits, then clear bit one, bit two, bit three");
        ClearStats stats = new ClearStats();
        int[] results = ClearWalk.run(13, 5, positions, stats);
        for (int step = 0; step < positions.length; step++) {
            System.out.println("clear bit " + positions[step] + " -> " + results[step + 1]
                    + (results[step + 1] == results[step] ? " unchanged" : " changed"));
        }
        System.out.println("counters " + stats);
        System.out.println("oracle agrees " + Arrays.equals(ClearOracle.run(13, 5, positions), results));
        System.out.println("mask of bit three " + Mask.bit(3) + ", clear mask inside five bits " + Mask.clearMask(3, 5));
        System.out.println("260 first -> " + Arrays.toString(Q260.singleNumber(new int[] {1, 2, 1, 3, 2, 5})));
        System.out.println("137 first -> " + Q137.singleNumber(new int[] {2, 2, 3, 2}));
        System.out.println("137 second -> " + Q137.singleNumber(new int[] {0, 1, 0, 1, 0, 1, 99}));
    }
}
