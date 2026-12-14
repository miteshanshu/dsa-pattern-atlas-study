package atlas.attoggle;

import java.util.Arrays;

/** The lesson's toggles, the oracle beside it and the official examples of both problems. */
public final class ToggleDemo {

    private ToggleDemo() {
    }

    public static void main(String[] args) {
        int[] positions = {1, 4, 3};
        System.out.println("lesson: thirteen over five bits, then toggle bit one, bit four, bit three");
        ToggleStats stats = new ToggleStats();
        int[] results = ToggleWalk.run(13, 5, positions, stats);
        for (int step = 0; step < positions.length; step++) {
            boolean wasSet = (results[step] & Mask.bit(positions[step])) == Mask.bit(positions[step]);
            System.out.println("toggle bit " + positions[step] + " -> " + results[step + 1]
                    + (wasSet ? " set to clear" : " clear to set"));
        }
        System.out.println("counters " + stats);
        System.out.println("oracle agrees " + Arrays.equals(ToggleOracle.run(13, 5, positions), results));
        int[] twice = ToggleWalk.run(13, 5, new int[] {2, 2}, new ToggleStats());
        System.out.println("twice back to thirteen " + (twice[2] == 13));
        System.out.println("389 first -> " + Q389.findTheDifference("abcd", "abcde"));
        System.out.println("389 second -> " + Q389.findTheDifference("", "y"));
        System.out.println("2425 first -> " + Q2425.xorAllNums(new int[] {2, 1, 3}, new int[] {10, 2, 5, 0}));
        System.out.println("2425 second -> " + Q2425.xorAllNums(new int[] {1, 2}, new int[] {3, 4}));
    }
}
