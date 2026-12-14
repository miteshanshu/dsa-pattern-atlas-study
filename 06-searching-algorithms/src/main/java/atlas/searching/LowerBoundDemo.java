package atlas.searching;

import java.util.Arrays;

public final class LowerBoundDemo {
    private LowerBoundDemo() { }
    public static void main(String[] args) {
        int[] values = {1, 3, 3, 3, 8, 12};
        System.out.println(LowerBound.inspect(values, 0, values.length, 3));
        System.out.println(LowerBound.iterative(values, 0, values.length, 13));
        System.out.println(LowerBoundJudge.firstBadVersion(Integer.MAX_VALUE, i -> i >= Integer.MAX_VALUE));
        System.out.println(Arrays.toString(LowerBoundJudge.successfulPairs(
                new int[]{5, 1, 3}, new int[]{1, 2, 3, 4, 5}, 7)));
    }
}
