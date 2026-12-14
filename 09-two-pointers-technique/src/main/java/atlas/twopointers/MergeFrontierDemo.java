package atlas.twopointers;

import java.util.Arrays;

public final class MergeFrontierDemo {
    private MergeFrontierDemo() {}
    public static void main(String[] args) {
        int[] left = {1, 4, 4, 10}, right = {2, 4, 9};
        var out = MergeFrontiers.fresh(left, right);
        System.out.println("fresh " + Arrays.toString(out.values()) + " " + out.work());
        int[] shifted = {1, 4, 4, 10, 77, 88, 99, 123};
        int[] backward = shifted.clone();
        System.out.println("shift " + MergeFrontiers.shiftIntoPrefix(shifted, 4, right, 3));
        System.out.println("back " + MergeFrontiers.spareTail(backward, 4, right, 3));
        System.out.println("destination " + Arrays.toString(backward));
        var a = new MergeFrontiers.Item[] {new MergeFrontiers.Item(4, "L", 0)};
        var b = new MergeFrontiers.Item[] {new MergeFrontiers.Item(4, "R", 0)};
        var into = new MergeFrontiers.Item[] {a[0], null};
        MergeFrontiers.spareTailItems(into, 1, b, 1);
        System.out.println("stable " + Arrays.toString(into));
    }
}
