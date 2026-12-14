package atlas.atmin;

import java.util.ArrayList;
import java.util.List;

/** Prints the two sweeps with their counters, the oracle, and the official examples of both problems. */
public final class MinDemo {
    private MinDemo() {}

    private static String text(int[] values) {
        List<String> parts = new ArrayList<>();
        for (int value : values) {
            parts.add(Integer.toString(value));
        }
        return String.join(" ", parts);
    }

    public static void main(String[] args) {
        int[] values = {1, 3, -1, -3, 5, 3, 6, 7};
        WindowMin sweep = new WindowMin(values, 3);
        System.out.println("window  " + text(values) + " width 3");
        System.out.println("minima  " + text(sweep.sweep()));
        System.out.println("counts  " + sweep.stats());
        System.out.println("oracle  " + text(new WindowMinOracle().sweep(values, 3)));
        int[] rising = {1, 2, 3, 4, 5};
        WindowMin second = new WindowMin(rising, 2);
        System.out.println("window  " + text(rising) + " width 2");
        System.out.println("minima  " + text(second.sweep()));
        System.out.println("counts  " + second.stats());
        Q1984 scores = new Q1984();
        System.out.println("1984    " + scores.minimumDifference(new int[] {90}, 1)
                + " " + scores.minimumDifference(new int[] {9, 4, 1, 7}, 2));
        Q2379 blocks = new Q2379();
        System.out.println("2379    " + blocks.minimumRecolors("WBBWWBBWBW", 7)
                + " " + blocks.minimumRecolors("WBWBBBW", 2));
    }
}
