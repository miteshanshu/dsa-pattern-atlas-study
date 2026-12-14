package atlas.diffarray;

import java.util.Arrays;

/** Prints the row's worked examples next to the direct oracles. */
public final class DifferenceArrayDemo {
    private DifferenceArrayDemo() { }

    public static void main(String[] args) {
        int[][] updates = {{0, 2, 3}, {1, 4, 1}, {3, 5, 2}};
        System.out.println("n=6 updates=[[0,2,+3], [1,4,+1], [3,5,+2]]");
        System.out.println("result=" + Arrays.toString(DifferenceArray.applyUpdates(6, updates))
                + " oracle=" + Arrays.toString(DifferenceArrayOracle.applyUpdates(6, updates)));

        int[][] ranges1 = {{1, 2}, {3, 4}, {5, 6}};
        System.out.println("1893 ranges=[[1,2],[3,4],[5,6]] left=2 right=5 covered=" + DifferenceArray.isCovered(ranges1, 2, 5)
                + " oracle=" + DifferenceArrayOracle.isCovered(ranges1, 2, 5));
        int[][] ranges2 = {{1, 10}, {10, 20}};
        System.out.println("1893 ranges=[[1,10],[10,20]] left=21 right=21 covered=" + DifferenceArray.isCovered(ranges2, 21, 21)
                + " oracle=" + DifferenceArrayOracle.isCovered(ranges2, 21, 21));

        int[] nums1 = {1, 0, 1};
        int[][] q1 = {{0, 2}};
        System.out.println("3355 nums=[1, 0, 1] queries=[[0,2]] canZero=" + DifferenceArray.canZero(nums1, q1)
                + " oracle=" + DifferenceArrayOracle.canZero(nums1, q1));
        int[] nums2 = {4, 3, 2, 1};
        int[][] q2 = {{1, 3}, {0, 2}};
        System.out.println("3355 nums=[4, 3, 2, 1] queries=[[1,3],[0,2]] canZero=" + DifferenceArray.canZero(nums2, q2)
                + " oracle=" + DifferenceArrayOracle.canZero(nums2, q2));

        int[] p1 = {1, 2, 3, 4, 5};
        int[][] r1 = {{1, 3}, {0, 1}};
        System.out.println("1589 nums=[1, 2, 3, 4, 5] requests=[[1,3],[0,1]] max=" + DifferenceArray.maxSumAfterPermutation(p1, r1)
                + " oracle=" + DifferenceArrayOracle.maxSumAfterPermutation(p1, r1));
        int[] p2 = {1, 2, 3, 4, 5, 6};
        int[][] r2 = {{0, 1}};
        System.out.println("1589 nums=[1, 2, 3, 4, 5, 6] requests=[[0,1]] max=" + DifferenceArray.maxSumAfterPermutation(p2, r2)
                + " oracle=" + DifferenceArrayOracle.maxSumAfterPermutation(p2, r2));
        int[] p3 = {1, 2, 3, 4, 5, 10};
        int[][] r3 = {{0, 2}, {1, 3}, {1, 1}};
        System.out.println("1589 nums=[1, 2, 3, 4, 5, 10] requests=[[0,2],[1,3],[1,1]] max=" + DifferenceArray.maxSumAfterPermutation(p3, r3)
                + " oracle=" + DifferenceArrayOracle.maxSumAfterPermutation(p3, r3));
    }
}
