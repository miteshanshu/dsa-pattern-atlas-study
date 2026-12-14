package atlas.atdpc;

import java.util.Arrays;

/** Prints the lesson table, both routes, the oracle and both problems' official examples. */
public final class BitDpDemo {

    private BitDpDemo() {
    }

    public static void main(String[] args) {
        System.out.println("lesson: counting bits from zero to five");
        System.out.println("table " + Arrays.toString(BitDpWalk.byHalving(5)));
        System.out.println("halving " + BitDpWalk.countByHalving(5));
        System.out.println("dropping " + BitDpWalk.countByDropLowest(5));
        System.out.println("oracle " + BitDpOracle.total(5));
        System.out.println("all agree " + (BitDpWalk.countByHalving(5).equals(BitDpWalk.countByDropLowest(5))
                && BitDpWalk.countByHalving(5).total() == BitDpOracle.total(5)));
        System.out.println("191 first -> " + Q191.hammingWeight(11));
        System.out.println("191 second -> " + Q191.hammingWeight(128));
        System.out.println("191 third -> " + Q191.hammingWeight(2147483645));
        System.out.println("762 first -> " + Q762.countPrimeSetBits(6, 10));
        System.out.println("762 second -> " + Q762.countPrimeSetBits(10, 15));
    }
}
