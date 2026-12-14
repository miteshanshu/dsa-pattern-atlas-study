package atlas.atmono;

import java.util.ArrayList;
import java.util.List;

/** Prints the two sweeps with their counters, the oracle, and the official examples of both problems. */
public final class WindowDemo {
    private WindowDemo() {}

    private static String text(int[] values) {
        List<String> parts = new ArrayList<>();
        for (int value : values) {
            parts.add(Integer.toString(value));
        }
        return String.join(" ", parts);
    }

    public static void main(String[] args) {
        int[] values = {1, 3, -1, -3, 5, 3, 6, 7};
        WindowMax sweep = new WindowMax(values, 3);
        System.out.println("window  " + text(values) + " width 3");
        System.out.println("maxima  " + text(sweep.sweep()));
        System.out.println("counts  " + sweep.stats());
        System.out.println("oracle  " + text(new WindowMaxOracle().sweep(values, 3)));
        int[] falling = {5, 4, 3, 2, 1};
        WindowMax second = new WindowMax(falling, 2);
        System.out.println("window  " + text(falling) + " width 2");
        System.out.println("maxima  " + text(second.sweep()));
        System.out.println("counts  " + second.stats());
        Q853 fleet = new Q853();
        System.out.println("853     " + fleet.carFleet(12, new int[] {10, 8, 0, 5, 3}, new int[] {2, 4, 1, 1, 3})
                + " " + fleet.carFleet(10, new int[] {3}, new int[] {3})
                + " " + fleet.carFleet(100, new int[] {0, 2, 4}, new int[] {4, 2, 1}));
        Q1695 erasure = new Q1695();
        System.out.println("1695    " + erasure.maximumUniqueSubarray(new int[] {4, 2, 4, 5, 6})
                + " " + erasure.maximumUniqueSubarray(new int[] {5, 2, 1, 2, 5, 2, 1, 2, 5}));
    }
}
