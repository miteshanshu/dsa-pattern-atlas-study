package atlas.atkset;

import java.util.Arrays;
import java.util.List;

/** The lesson's writes into one value, the oracle beside it and the official examples of both problems. */
public final class SetDemo {

    private SetDemo() {
    }

    public static void main(String[] args) {
        int[] positions = {1, 4, 3};
        System.out.println("lesson: thirteen over five bits, then set bit one, bit four, bit three");
        SetStats stats = new SetStats();
        int[] results = SetWalk.run(13, 5, positions, stats);
        for (int step = 0; step < positions.length; step++) {
            System.out.println("set bit " + positions[step] + " -> " + results[step + 1]
                    + (results[step + 1] == results[step] ? " unchanged" : " changed"));
        }
        System.out.println("counters " + stats);
        System.out.println("oracle agrees " + Arrays.equals(SetOracle.run(13, 5, positions), results));
        System.out.println("mask of bit one " + Mask.bit(1) + ", mask of five bits " + Mask.ones(5));
        System.out.println("2859 first -> " + Q2859.sumIndicesWithKSetBits(List.of(5, 10, 1, 5, 2), 1));
        System.out.println("2859 second -> " + Q2859.sumIndicesWithKSetBits(List.of(4, 3, 2, 1), 2));
        System.out.println("1404 first -> " + Q1404.numSteps("1101"));
        System.out.println("1404 second -> " + Q1404.numSteps("10"));
        System.out.println("1404 third -> " + Q1404.numSteps("1"));
    }
}
