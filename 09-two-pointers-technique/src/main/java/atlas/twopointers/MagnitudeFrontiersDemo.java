package atlas.twopointers;

import java.util.Arrays;

public final class MagnitudeFrontiersDemo {
    private MagnitudeFrontiersDemo() {}
    public static void main(String[] args) {
        int[] values = {-6, -2, 0, 3, 5};
        var out = MagnitudeFrontiers.endpoints(values);
        System.out.println("input: " + Arrays.toString(values));
        System.out.println("endpoint squares: " + Arrays.toString(out.values()));
        System.out.println("comparisons=" + out.work().comparisons() + ", writes=" + out.work().writes());
        System.out.println("split merge: " + Arrays.toString(MagnitudeFrontiers.splitMerge(values).values()));
        System.out.println("closest 3 to 1: " + Arrays.toString(MagnitudeFrontiers.closest(values, 3, 1)));
        System.out.println("third distance in [1,6,1]: " + PairDistanceRanks.kth(new int[] {1, 6, 1}, 3));
        System.out.println("minimum int squared: " + MagnitudeFrontiers.endpoints(new int[] {Integer.MIN_VALUE}).values()[0]);
    }
}
