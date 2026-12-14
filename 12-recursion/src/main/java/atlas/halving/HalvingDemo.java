package atlas.halving;

/** Prints actual results of the halving class and the official examples of the practice problems. */
public final class HalvingDemo {
    private HalvingDemo() { }

    public static void main(String[] args) {
        int[] seven = {1, 3, 5, 7, 9, 11, 13};
        System.out.println("indexOf(seven,9)=" + HalvingSearch.indexOf(seven, 9) + " indexOf(seven,4)=" + HalvingSearch.indexOf(seven, 4) + " firstAtLeast(seven,8)=" + HalvingSearch.firstAtLeast(seven, 8));
        for (String e : HalvingSearch.trace(seven, 9)) System.out.println("found trace " + e);
        for (String e : HalvingSearch.trace(seven, 4)) System.out.println("missing trace " + e);
        System.out.println("maxCalls(7)=" + HalvingSearch.maxCalls(7) + " maxCalls(1000)=" + HalvingSearch.maxCalls(1000) + " maxCalls(1000000000)=" + HalvingSearch.maxCalls(1_000_000_000));
        System.out.println("firstTrue(0,100,x*x>=50)=" + HalvingSearch.firstTrue(0, 100, x -> x * x >= 50) + " probes=" + HalvingSearch.probes(0, 100, x -> x * x >= 50));
        System.out.println("441 n=5 answer=" + new ArrangingCoins().arrangeCoins(5));
        System.out.println("441 n=8 answer=" + new ArrangingCoins().arrangeCoins(8));
        System.out.println("540 nums=[1, 1, 2, 3, 3, 4, 4, 8, 8] answer=" + new SingleSortedElement().singleNonDuplicate(new int[] {1, 1, 2, 3, 3, 4, 4, 8, 8}));
        System.out.println("540 nums=[3, 3, 7, 7, 10, 11, 11] answer=" + new SingleSortedElement().singleNonDuplicate(new int[] {3, 3, 7, 7, 10, 11, 11}));
        System.out.println("793 k=0 answer=" + new FactorialZeroes().preimageSizeFZF(0));
        System.out.println("793 k=5 answer=" + new FactorialZeroes().preimageSizeFZF(5));
        System.out.println("793 k=3 answer=" + new FactorialZeroes().preimageSizeFZF(3));
    }
}
