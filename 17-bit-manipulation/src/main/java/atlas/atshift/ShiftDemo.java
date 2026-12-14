package atlas.atshift;

import java.util.Arrays;

/** The lesson's chain of shifts, the oracle beside it and the official examples of both problems. */
public final class ShiftDemo {

    private ShiftDemo() {
    }

    public static void main(String[] args) {
        int[] moves = {1, 1, -2, -1};
        System.out.println("lesson: thirteen over five bits, then left one, left one, right two, right one");
        ShiftStats stats = new ShiftStats();
        int[] results = ShiftWalk.run(13, 5, moves, stats);
        for (int step = 0; step <= moves.length; step++) {
            System.out.println("step " + step + " " + (step == 0 ? "start" : (moves[step - 1] > 0 ? "left " : "right ") + Math.abs(moves[step - 1])) + " " + results[step]);
        }
        System.out.println("counters " + stats);
        System.out.println("oracle agrees " + Arrays.equals(ShiftOracle.run(13, 5, moves), results));
        System.out.println("width of thirteen " + Shift.widthOf(13) + ", width of one " + Shift.widthOf(1));
        System.out.println("2220 first -> " + Q2220.minBitFlips(10, 7));
        System.out.println("2220 second -> " + Q2220.minBitFlips(3, 4));
        System.out.println("693 first -> " + Q693.hasAlternatingBits(5));
        System.out.println("693 second -> " + Q693.hasAlternatingBits(7));
        System.out.println("693 third -> " + Q693.hasAlternatingBits(11));
    }
}
