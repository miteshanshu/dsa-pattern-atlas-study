package atlas.window;

import java.util.Arrays;

public final class SlidingMedianDemo {
    public static void main(String[] args) {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        TwoHeapsLazyMedian.Trace a = TwoHeapsLazyMedian.trace(nums, 3);
        OrderedMultisetMedian.Trace b = OrderedMultisetMedian.trace(nums, 3);
        System.out.println("heaps=" + a.medians() + " discarded=" + a.discarded() + " moves=" + a.moves() + " maxEntries=" + a.maxEntries());
        System.out.println("sets=" + b.medians() + " moves=" + b.moves() + " maxDistinct=" + b.maxDistinct());
        System.out.println("oracle=" + Arrays.toString(SlidingMedianOracle.medians(nums, 3)));
    }
}
