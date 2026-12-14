package atlas.rangefit;

/** Prints the row's own lesson and both practice problems. */
public final class RangeFitDemo {

    private RangeFitDemo() {
    }

    public static void main(String[] args) {
        System.out.println("raised to: " + RangeFit.raiseTo(
                new int[] {2, 2, 3, 8}, 5));
        System.out.println("raised to with no budget: " + RangeFit.raiseTo(
                new int[] {2, 2, 3, 8}, 0));
        System.out.println("q1889 first: " + Q1889.minWastedSpace(
                new int[] {2, 3, 5}, new int[][] {{4, 8}, {2, 8}}));
        System.out.println("q1889 second: " + Q1889.minWastedSpace(
                new int[] {2, 3, 5}, new int[][] {{1, 4}, {2, 3}, {3, 4}}));
        System.out.println("q1889 third: " + Q1889.minWastedSpace(
                new int[] {3, 5, 8, 10, 11, 12},
                new int[][] {{12}, {11, 9}, {10, 5, 14}}));
        System.out.println("q2967 first: " + Q2967.minimumCost(
                new int[] {1, 2, 3, 4, 5}));
        System.out.println("q2967 second: " + Q2967.minimumCost(
                new int[] {10, 12, 13, 14, 15}));
        System.out.println("q2967 third: " + Q2967.minimumCost(
                new int[] {22, 33, 22, 33, 22}));
    }
}
