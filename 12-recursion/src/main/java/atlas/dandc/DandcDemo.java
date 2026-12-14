package atlas.dandc;

import atlas.trees.TreeBuild;
import java.util.Arrays;
import java.util.List;

/** Prints actual results of the lesson classes and the official examples of the practice problems. */
public final class DandcDemo {
    private DandcDemo() { }

    public static void main(String[] args) {
        int[] a = {5, 2, 4, 1, 3};
        for (String line : DivideConquer.trace(a)) System.out.println("trace " + line);
        DivideConquer.Sorted s = DivideConquer.sort(a);
        System.out.println("lesson sort " + Arrays.toString(s.values()) + " calls=" + s.calls() + " comparisons=" + s.comparisons() + " depth=" + s.depth());
        System.out.println("lesson maximum " + DivideConquer.maximum(a));
        System.out.println("lesson inversions " + DivideConquer.inversions(a));
        System.out.println("lesson wrong combine " + Arrays.toString(DivideConquer.mergeDroppingTail(new int[] {1, 2}, new int[] {3, 4, 5})));
        DivideConquer.Sorted big = DivideConquer.sort(new int[1024]);
        System.out.println("lesson sort 1024 zeros calls=" + big.calls() + " depth=" + big.depth() + " comparisons=" + big.comparisons());
        System.out.println("617 example1 answer=" + TreeBuild.toLevelOrder(new MergeTrees().mergeTrees(
            TreeBuild.fromLevelOrder(1, 3, 2, 5), TreeBuild.fromLevelOrder(2, 1, 3, null, 4, null, 7))));
        System.out.println("617 example2 answer=" + TreeBuild.toLevelOrder(new MergeTrees().mergeTrees(
            TreeBuild.fromLevelOrder(1), TreeBuild.fromLevelOrder(1, 2))));
        List<Integer> r1 = new DifferentWays().diffWaysToCompute("2-1-1");
        System.out.println("241 example1 answer=" + r1);
        List<Integer> r2 = new DifferentWays().diffWaysToCompute("2*3-4*5");
        r2.sort(null);
        System.out.println("241 example2 answer=" + r2);
        CreateMaximumNumber c = new CreateMaximumNumber();
        System.out.println("321 example1 answer=" + Arrays.toString(c.maxNumber(new int[] {3, 4, 6, 5}, new int[] {9, 1, 2, 5, 8, 3}, 5)));
        System.out.println("321 example2 answer=" + Arrays.toString(c.maxNumber(new int[] {6, 7}, new int[] {6, 0, 4}, 5)));
        System.out.println("321 example3 answer=" + Arrays.toString(c.maxNumber(new int[] {3, 9}, new int[] {8, 9}, 3)));
    }
}
