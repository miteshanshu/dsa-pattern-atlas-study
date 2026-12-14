package atlas.subsets;

import java.util.List;

/** Prints actual results of the include or exclude class and the official examples of the practice problems. */
public final class SubsetDemo {
    private SubsetDemo() { }

    public static void main(String[] args) {
        System.out.println("plain " + IncludeExclude.text(IncludeExclude.all(new int[] {1, 2, 3})));
        System.out.println("loop " + IncludeExclude.text(IncludeExclude.recordEveryCall(new int[] {1, 2, 3})));
        System.out.println("loopCalls(3)=" + IncludeExclude.loopCalls(3) + " loopCalls(16)=" + IncludeExclude.loopCalls(16));
        int[] dup = {1, 2, 2};
        System.out.println("distinct [1,2,2] " + IncludeExclude.text(IncludeExclude.distinct(dup)) + " calls=" + IncludeExclude.distinctCallCount(dup) + " plain=" + IncludeExclude.all(dup).size());
        int[] four = {1, 2, 3, 4};
        System.out.println("withSum [1,2,3,4] 5 " + IncludeExclude.text(IncludeExclude.withSum(four, 5)) + " calls=" + IncludeExclude.withSumCalls(four, 5) + " calls(target 0)=" + IncludeExclude.withSumCalls(four, 0) + " calls(target 11)=" + IncludeExclude.withSumCalls(four, 11));
        BuyChocolates b = new BuyChocolates();
        System.out.println("2706 example1 answer=" + b.buyTwo(new int[] {1, 2, 2}, 3));
        System.out.println("2706 example2 answer=" + b.buyTwo(new int[] {3, 2, 3}, 3));
        ConcatLength c = new ConcatLength();
        System.out.println("1239 example1 answer=" + c.longestUnique(List.of("un", "iq", "ue")));
        System.out.println("1239 example2 answer=" + c.longestUnique(List.of("cha", "r", "act", "ers")));
        System.out.println("1239 example3 answer=" + c.longestUnique(List.of("abcdefghijklmnopqrstuvwxyz")));
        TransferRequests t = new TransferRequests();
        System.out.println("1601 example1 answer=" + t.maxRequests(5, new int[][] {{0, 1}, {1, 0}, {0, 1}, {1, 2}, {2, 0}, {3, 4}}));
        System.out.println("1601 example2 answer=" + t.maxRequests(3, new int[][] {{0, 0}, {1, 2}, {2, 1}}));
        System.out.println("1601 example3 answer=" + t.maxRequests(4, new int[][] {{0, 3}, {3, 1}, {1, 2}, {2, 0}}));
    }
}
