package atlas.combdup;

import java.util.Arrays;
import java.util.List;

/** Prints the numbers of the Combination Sum II lesson and the official examples of the three practice problems. */
public final class ComboDupDemo {
    private ComboDupDemo() { }

    public static void main(String[] args) {
        int[] repeated = {10, 1, 2, 7, 6, 1, 5};
        CombinationSumII.Result naive = CombinationSumII.naive(repeated, 8);
        CombinationSumII.Result distinct = CombinationSumII.distinct(repeated, 8);
        CombinationSumII.Result pickSkip = CombinationSumII.distinctByPickSkip(repeated, 8);
        System.out.println("lesson 10,1,2,7,6,1,5 target 8 naive=" + naive.combinations().size()
                + " distinct=" + distinct.combinations().size() + " pickSkip=" + pickSkip.combinations().size());
        System.out.println("lesson distinct order " + distinct.combinations());
        System.out.println("lesson calls=" + distinct.calls() + " depth=" + distinct.depth());
        int[] small = {2, 5, 2, 1, 2};
        System.out.println("lesson 2,5,2,1,2 target 5 answers=" + CombinationSumII.distinct(small, 5).combinations());
        System.out.println("lesson countDistinct(10,1,2,7,6,1,5 to 8)=" + CombinationSumII.countDistinct(repeated, 8));
        System.out.println("lesson countDistinct(2,5,2,1,2 to 5)=" + CombinationSumII.countDistinct(small, 5));
        List<String> lines = CombinationSumII.trace(new int[] {1, 1, 2, 5}, 3);
        System.out.println("lesson trace " + String.join(" | ", lines));
        System.out.println("350 example1 answer=" + Arrays.toString(IntersectionTwo.intersect(new int[] {1, 2, 2, 1}, new int[] {2, 2})));
        System.out.println("350 example2 answer=" + Arrays.toString(IntersectionTwo.intersect(new int[] {4, 9, 5}, new int[] {9, 4, 9, 8, 4})));
        System.out.println("2305 example1 answer=" + CookieFairness.distributeCookies(new int[] {8, 15, 10, 20, 8}, 2));
        System.out.println("2305 example2 answer=" + CookieFairness.distributeCookies(new int[] {6, 1, 3, 2, 2, 4, 1, 2}, 3));
        System.out.println("1723 example1 answer=" + JobSchedule.minimumTimeRequired(new int[] {3, 2, 3}, 3));
        System.out.println("1723 example2 answer=" + JobSchedule.minimumTimeRequired(new int[] {1, 2, 4, 7, 8}, 2));
    }
}
