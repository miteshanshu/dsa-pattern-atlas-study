package atlas.atmiss;

import java.util.Arrays;

/** Prints the lesson, both routes, the oracle and both problems' official examples. */
public final class MissDemo {

    private MissDemo() {
    }

    public static void main(String[] args) {
        int[] values = {3, 0, 1};
        System.out.println("lesson: three, zero, one over four slots");
        System.out.println("folding " + MissWalk.byXor(values));
        System.out.println("subtracting " + MissWalk.bySum(values));
        System.out.println("oracle " + MissOracle.missing("3 0 1"));
        System.out.println("both agree " + MissWalk.byXor(values).equals(MissWalk.bySum(values))
                + " and the oracle agrees " + (MissWalk.byXor(values).missing() == MissOracle.missing("3 0 1")));
        System.out.println("2433 first -> " + Arrays.toString(Q2433.findArray(new int[] {5, 2, 0, 3, 1})));
        System.out.println("2433 second -> " + Arrays.toString(Q2433.findArray(new int[] {13})));
        System.out.println("41 first -> " + Q41.firstMissingPositive(new int[] {1, 2, 0}));
        System.out.println("41 second -> " + Q41.firstMissingPositive(new int[] {3, 4, -1, 1}));
        System.out.println("41 third -> " + Q41.firstMissingPositive(new int[] {7, 8, 9, 11, 12}));
    }
}
