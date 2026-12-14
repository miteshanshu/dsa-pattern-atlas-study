package atlas.factorial;

/** Walks the lesson example and the three practice examples, checking each against a direct oracle. */
public final class LinearRecursionDemo {
    private LinearRecursionDemo() { }

    public static void main(String[] args) {
        System.out.println("factorial(5)=" + LinearRecursion.factorial(5) + " oracle=" + LinearRecursionOracle.factorialBig(5));
        for (String event : LinearRecursion.factorialTrace(3)) System.out.println("trace " + event);
        System.out.println("maxStackDepth(factorial(3))=" + LinearRecursion.maxStackDepth(LinearRecursion.factorialTrace(3)));
        System.out.println("factorialMod(20,1000000007)=" + LinearRecursion.factorialMod(20, 1_000_000_007) + " oracle=" + LinearRecursionOracle.factorialModBig(20, 1_000_000_007));
        System.out.println("trailingZeros(25)=" + LinearRecursion.trailingZeros(25) + " oracle=" + LinearRecursionOracle.trailingZerosByDigits(25));

        int[] zeros = {3, 5, 0};
        for (int n : zeros) System.out.println("172 n=" + n + " answer=" + new TrailingZeroes().trailingZeroes(n));
        int[] arranged = {5, 100};
        for (int n : arranged) System.out.println("1175 n=" + n + " answer=" + new PrimeArrangements().numPrimeArrangements(n));
        int[] orders = {1, 2, 3};
        for (int n : orders) System.out.println("1359 n=" + n + " answer=" + new PickupDelivery().countOrders(n));
    }
}
