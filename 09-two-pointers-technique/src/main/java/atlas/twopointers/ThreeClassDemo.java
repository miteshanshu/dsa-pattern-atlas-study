package atlas.twopointers;

import java.util.Arrays;

public final class ThreeClassDemo {
    private ThreeClassDemo() {}
    public static void main(String[] args) {
        int[] values = {99, 2, 0, 2, 1, 1, 0, -99};
        System.out.println("before=" + Arrays.toString(values));
        System.out.println("bounds=" + ThreeClassRanges.colorsChecked(values, 1, 7));
        System.out.println("after=" + Arrays.toString(values));
        int[] skipBug = {1, 2, 0};
        System.out.println("recheck=" + ThreeClassRanges.partition(skipBug, 0, 3, 1));
        System.out.println("recheck array=" + Arrays.toString(skipBug));
        var a = new ThreeClassRanges.Item(2, "a");
        var b = new ThreeClassRanges.Item(2, "b");
        var c = new ThreeClassRanges.Item(1, "c");
        var items = new ThreeClassRanges.Item[] {a, b, c};
        System.out.println("stable=" + Arrays.toString(ThreeClassRanges.stableCopy(items, 1)));
        ThreeClassRanges.partitionItems(items, 1);
        System.out.println("unstable=" + Arrays.toString(items));
    }
}
