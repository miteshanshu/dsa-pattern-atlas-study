package atlas.divisible;

/** Prints the row's worked examples next to the direct oracle, so the numbers can be checked by eye. */
public final class DivisibleDemo {
    private DivisibleDemo() { }

    public static void main(String[] args) {
        int[] a = {4, 5, 0, -2, -3, 1};
        long divisible = DivisibleSubarrays.countDivisible(a, 5);
        System.out.println("a=[4, 5, 0, -2, -3, 1] k=5");
        System.out.println("divisible=" + divisible + " oracle=" + DivisibleOracle.countDivisible(a, 5));
        int[] b = {23, 2, 4, 6, 7};
        boolean good = DivisibleSubarrays.hasGoodSubarray(b, 6);
        System.out.println("b=[23, 2, 4, 6, 7] k=6");
        System.out.println("good=" + good + " oracle=" + DivisibleOracle.hasGoodSubarray(b, 6));
        int[] c = {23, 2, 6, 4, 7};
        boolean other = DivisibleSubarrays.hasGoodSubarray(c, 13);
        System.out.println("c=[23, 2, 6, 4, 7] k=13");
        System.out.println("good=" + other + " oracle=" + DivisibleOracle.hasGoodSubarray(c, 13));
        int[] d = {3, 1, 4, 2};
        int remove = DivisibleSubarrays.minRemoval(d, 6);
        System.out.println("d=[3, 1, 4, 2] p=6");
        System.out.println("remove=" + remove + " oracle=" + DivisibleOracle.minRemoval(d, 6));
        int[] e = {6, 3, 5, 2};
        int again = DivisibleSubarrays.minRemoval(e, 9);
        System.out.println("e=[6, 3, 5, 2] p=9");
        System.out.println("remove=" + again + " oracle=" + DivisibleOracle.minRemoval(e, 9));
    }
}
