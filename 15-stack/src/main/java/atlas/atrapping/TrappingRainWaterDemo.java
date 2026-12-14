package atlas.atrapping;

import java.util.Arrays;

/** Prints the lesson bars on all three routes, the three shapes and the official examples of both problems. */
public final class TrappingRainWaterDemo {
    private TrappingRainWaterDemo() {
    }

    public static void main(String[] args) {
        int[] lesson = {4, 2, 0, 3, 2, 5};
        System.out.println("lesson " + Arrays.toString(lesson));
        TrapResult scan = TrappingRainWater.brute(lesson);
        System.out.println("brute  water " + scan.water() + " reads " + scan.reads());
        TrapResult stack = TrappingRainWater.stack(lesson);
        System.out.println("stack  water " + stack.water() + " pushes " + stack.pushes()
                + " pops " + stack.pops() + " waiting " + stack.waiting() + " reads " + stack.reads());
        TrapResult pointers = TrappingRainWater.twoPointers(lesson);
        System.out.println("pointers water " + pointers.water() + " reads " + pointers.reads());
        int[] rising = {1, 2, 3};
        int[] falling = {3, 2, 1};
        int[] valley = {3, 0, 3};
        System.out.println("rising " + Arrays.toString(rising) + " water " + TrappingRainWater.stack(rising).water()
                + " pops " + TrappingRainWater.stack(rising).pops());
        System.out.println("falling " + Arrays.toString(falling) + " water " + TrappingRainWater.stack(falling).water()
                + " pops " + TrappingRainWater.stack(falling).pops());
        System.out.println("valley " + Arrays.toString(valley) + " water " + TrappingRainWater.stack(valley).water()
                + " pops " + TrappingRainWater.stack(valley).pops());
        System.out.println("456 first gives " + Q456.find132pattern(new int[] {1, 2, 3, 4})
                + ", second gives " + Q456.find132pattern(new int[] {3, 1, 4, 2}));
        System.out.println("948 first gives " + Q948.bagOfTokensScore(new int[] {100}, 50)
                + ", second gives " + Q948.bagOfTokensScore(new int[] {200, 100}, 150));
    }
}
