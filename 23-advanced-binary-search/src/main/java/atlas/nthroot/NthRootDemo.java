package atlas.nthroot;

/** Prints every number the chapter 23.13 pages quote. */
public final class NthRootDemo {

    private NthRootDemo() {
    }

    public static void main(String[] args) {
        System.out.println("root of 27 by 3: " + NthRoot.integerRoot(27, 3));
        System.out.println("root of 28 by 3: " + NthRoot.integerRoot(28, 3));
        System.out.println("root of a quintillion by 2: " + NthRoot.integerRoot(1000000000000000000L, 2));
        System.out.printf("real root of 27 by 3: %.6f%n", NthRoot.realRoot(27, 3, 60));
        System.out.printf("real root of 2 by 2: %.6f%n", NthRoot.realRoot(2, 2, 60));
        System.out.println("q483 first: " + Q483.smallestGoodBase("13"));
        System.out.println("q483 second: " + Q483.smallestGoodBase("4681"));
        System.out.println("q483 third: " + Q483.smallestGoodBase("1000000000000000000"));
        System.out.println("q400 first: " + Q400.findNthDigit(3));
        System.out.println("q400 second: " + Q400.findNthDigit(11));
        System.out.println("q400 third: " + Q400.findNthDigit(10));
    }
}
