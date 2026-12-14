package atlas.atmaskdp;

/** Prints the lesson table, the oracle, the partition route and both problems' official examples. */
public final class MaskDpDemo {

    private MaskDpDemo() {
    }

    public static void main(String[] args) {
        int[][] cost = {{1, 2}, {2, 3}};
        System.out.println("lesson: two rows, two columns");
        System.out.println("costs [1, 2] and [2, 3]");
        System.out.println("assign " + MaskDpWalk.assign(cost));
        System.out.println("oracle " + MaskDpOracle.assign(cost));
        System.out.println("all agree " + (MaskDpWalk.assign(cost).best() == MaskDpOracle.assign(cost)));
        System.out.println("partition [4, 3, 2, 3, 5, 2, 1] into four -> " + MaskDpWalk.canPartition(new int[] {4, 3, 2, 3, 5, 2, 1}, 4));
        System.out.println("partition [1, 2, 3, 4] into three -> " + MaskDpWalk.canPartition(new int[] {1, 2, 3, 4}, 3));
        System.out.println("1879 first -> " + Q1879.minimumXORSum(new int[] {1, 2}, new int[] {2, 3}));
        System.out.println("1879 second -> " + Q1879.minimumXORSum(new int[] {1, 0, 3}, new int[] {5, 3, 4}));
        System.out.println("698 first -> " + Q698.canPartitionKSubsets(new int[] {4, 3, 2, 3, 5, 2, 1}, 4));
        System.out.println("698 second -> " + Q698.canPartitionKSubsets(new int[] {1, 2, 3, 4}, 3));
    }
}
