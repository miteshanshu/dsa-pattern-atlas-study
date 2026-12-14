package atlas.sorting;
import java.util.Arrays;
public final class DistributionBucketsDemo {
    private DistributionBucketsDemo() { }
    public static void main(String[] args) {
        int[] keys = {42, 7, 38, 7, 91, 15, 30};
        var trace = DistributionBuckets.trace(keys, 4);
        System.out.println("Distributed: " + trace.distributed());
        System.out.println("Locally sorted: " + trace.locallySorted());
        System.out.println("Original positions: " + Arrays.toString(DistributionBuckets.order(keys, 4)));
        System.out.println("Sorted keys: " + Arrays.toString(DistributionBuckets.sorted(keys, 4)));
    }
}
