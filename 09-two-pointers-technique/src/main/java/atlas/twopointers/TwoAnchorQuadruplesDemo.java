package atlas.twopointers;

import java.util.Arrays;

public final class TwoAnchorQuadruplesDemo {
    private TwoAnchorQuadruplesDemo() {}
    public static void main(String[] args) {
        int[] values = {1, 0, -1, 0, -2, 2};
        System.out.println("Input " + Arrays.toString(values));
        System.out.println("Equal zero occurrences " + TwoAnchorQuadruples.equalByPointers(values, 0));
        System.out.println("Pair-prefix occurrences " + TwoAnchorQuadruples.equalByPairPrefix(values, 0));
        System.out.println("Below zero " + TwoAnchorQuadruples.below(values, 0));
        System.out.println("Inclusive -1 to 1 " + TwoAnchorQuadruples.inRange(values, -1, 1));
        System.out.println("Five zeros " + TwoAnchorQuadruples.equalByPointers(new int[5], 0));
        System.out.println("Full-int sum " + TwoAnchorQuadruples.equalByPointers(
                new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE},
                4L * Integer.MAX_VALUE));
    }
}
