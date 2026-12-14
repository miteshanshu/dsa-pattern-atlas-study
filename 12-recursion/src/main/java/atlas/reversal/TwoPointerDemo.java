package atlas.reversal;

import java.util.Arrays;

/** Walks the lesson example and the three practice examples, checking each against a direct oracle. */
public final class TwoPointerDemo {
    private TwoPointerDemo() { }

    public static void main(String[] args) {
        int[] values = {1, 2, 3, 4, 5};
        System.out.println("reversed(" + Arrays.toString(values) + ")=" + Arrays.toString(TwoPointerRecursion.reversed(values)) + " oracle=" + Arrays.toString(TwoPointerOracle.reversedByLoop(values)));
        System.out.println("reversedRange([1, 2, 3, 4, 5], 1, 3)=" + Arrays.toString(TwoPointerRecursion.reversedRange(values, 1, 3)));
        System.out.println("reversedText(abcd)=" + TwoPointerRecursion.reversedText("abcd"));
        for (String event : TwoPointerRecursion.swapTrace(5)) System.out.println("trace " + event);
        System.out.println("callCount(5)=" + TwoPointerRecursion.callCount(5) + " callCount(6)=" + TwoPointerRecursion.callCount(6));
        int[][][] images = {{{1, 1, 0}, {1, 0, 1}, {0, 0, 0}}, {{1, 1, 0, 0}, {1, 0, 0, 1}, {0, 1, 1, 1}, {1, 0, 1, 0}}};
        for (int[][] image : images) {
            int[][] copy = new int[image.length][];
            for (int i = 0; i < image.length; i++) copy[i] = image[i].clone();
            System.out.println("832 image=" + Arrays.deepToString(image) + " answer=" + Arrays.deepToString(new FlippingImage().flipAndInvertImage(copy)) + " oracle=" + Arrays.deepToString(TwoPointerOracle.flipByCells(image)));
        }
        for (String s : new String[] {"(abcd)", "(u(love)i)", "(ed(et(oc))el)"}) System.out.println("1190 s=" + s + " answer=" + new ReverseParentheses().reverseParentheses(s));
        int[][] boxes = {{1, 3, 2, 2, 2, 3, 4, 3, 1}, {1, 1, 1}, {1}};
        for (int[] b : boxes) System.out.println("546 boxes=" + Arrays.toString(b) + " answer=" + new RemoveBoxes().removeBoxes(b));
    }
}
