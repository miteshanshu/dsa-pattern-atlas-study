package atlas.atmaskdp;

/** 698. Partition to K Equal Sum Subsets. */
public final class Q698 {

    private Q698() {
    }

    public static boolean canPartitionKSubsets(int[] values, int groups) {
        return MaskDpWalk.canPartition(values, groups);
    }
}
