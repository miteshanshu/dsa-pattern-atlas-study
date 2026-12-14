package atlas.atdailytemp;

import java.util.Arrays;

/** Prints the lesson temperatures on both routes, the three shapes and the official examples of both problems. */
public final class DailyTemperaturesDemo {
    private DailyTemperaturesDemo() {
    }

    public static void main(String[] args) {
        int[] lesson = {60, 65, 62, 70, 66, 64, 72, 68};
        System.out.println("lesson " + Arrays.toString(lesson));
        TempResult scan = DailyTemperatures.brute(lesson);
        System.out.println("brute  " + Arrays.toString(scan.waits()) + " reads " + scan.reads());
        TempResult stack = DailyTemperatures.stack(lesson);
        System.out.println("stack  " + Arrays.toString(stack.waits()) + " pushes " + stack.pushes()
                + " pops " + stack.pops() + " waiting " + stack.waiting() + " total " + stack.total());
        int[] rising = {50, 55, 60};
        TempResult up = DailyTemperatures.stack(rising);
        System.out.println("rising " + Arrays.toString(rising) + " waits " + Arrays.toString(up.waits()) + " pops " + up.pops());
        int[] falling = {60, 55, 50};
        TempResult down = DailyTemperatures.stack(falling);
        System.out.println("falling " + Arrays.toString(falling) + " waits " + Arrays.toString(down.waits()) + " pops " + down.pops());
        int[] equal = {70, 70, 70};
        TempResult flat = DailyTemperatures.stack(equal);
        System.out.println("equal " + Arrays.toString(equal) + " waits " + Arrays.toString(flat.waits()) + " pops " + flat.pops());
        System.out.println("2818 first gives " + Q2818.maxScore(new int[] {8, 3, 9, 3, 8}, 2)
                + ", second gives " + Q2818.maxScore(new int[] {19, 12, 14, 6, 10, 18}, 3));
        System.out.println("1574 first gives " + Q1574.findLengthOfShortestSubarray(new int[] {1, 2, 3, 10, 4, 2, 3, 5})
                + ", second gives " + Q1574.findLengthOfShortestSubarray(new int[] {5, 4, 3, 2, 1})
                + ", third gives " + Q1574.findLengthOfShortestSubarray(new int[] {1, 2, 3}));
    }
}
