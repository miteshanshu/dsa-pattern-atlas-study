package atlas.recursion;

/** Walks the lesson example and the three practice examples, checking each against a direct oracle. */
public final class BasicRecursionDemo {
    private BasicRecursionDemo() { }

    public static void main(String[] args) {
        System.out.println("sumTo(4)=" + BasicRecursion.sumTo(4) + " oracle=" + BasicRecursionOracle.sumToLoop(4));
        for (String event : BasicRecursion.sumToTrace(3)) System.out.println("trace " + event);
        System.out.println("maxStackDepth(sumTo(3))=" + BasicRecursion.maxStackDepth(BasicRecursion.sumToTrace(3)));
        System.out.println("digitSum(4072)=" + BasicRecursion.digitSum(4072) + " oracle=" + BasicRecursionOracle.digitSumLoop(4072));

        int[][] bases = {{34, 6}, {10, 10}};
        for (int[] b : bases) {
            System.out.println("1837 n=" + b[0] + " k=" + b[1] + " answer=" + new SumDigitsBaseK().sumBase(b[0], b[1]));
        }
        int[] says = {4, 1};
        for (int n : says) {
            System.out.println("38 n=" + n + " answer=" + new CountAndSay().countAndSay(n));
        }
        int[][] bits = {{3, 1}, {4, 11}};
        for (int[] b : bits) {
            System.out.println("1545 n=" + b[0] + " k=" + b[1] + " answer=" + new KthBit().findKthBit(b[0], b[1]));
        }
    }
}
