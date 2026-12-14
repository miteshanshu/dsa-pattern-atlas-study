package atlas.searching;

import java.util.Arrays;

public final class UpperBoundDemo {
    private UpperBoundDemo() { }
    public static void main(String[] args) {
        int[] values = {1, 3, 3, 3, 8, 12};
        System.out.println(UpperBound.inspect(values, 0, values.length, 3));
        System.out.println(UpperBound.iterative(values, 0, values.length, Long.MAX_VALUE));
        System.out.println(UpperBoundJudge.nextGreatestLetter(new char[]{'x','x','y','y'}, 'z'));
        System.out.println(Arrays.toString(UpperBoundJudge.searchRange(values, 3)));
        System.out.println(UpperBoundJudge.distanceValue(new int[]{4,5,8}, new int[]{10,9,1,8}, 2));
    }
}
