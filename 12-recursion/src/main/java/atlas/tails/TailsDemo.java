package atlas.tails;

import atlas.trees.TreeBuild;

/** Prints actual results of the accumulator classes and the official examples of the practice problems. */
public final class TailsDemo {
    private TailsDemo() { }

    public static void main(String[] args) {
        System.out.println("lesson sum 5 plain=" + AccumulatorPassing.sumPlain(5) + " tail=" + AccumulatorPassing.sumTail(5) + " loop=" + AccumulatorPassing.sumLoop(5));
        System.out.println("lesson sum 5 plain trace=" + AccumulatorPassing.trace(5, false) + " tail trace=" + AccumulatorPassing.trace(5, true));
        System.out.println("lesson factorial 5=" + AccumulatorPassing.factorialTail(5) + " factorial 20=" + AccumulatorPassing.factorialTail(20));
        System.out.println("lesson reverse digits 1200=" + AccumulatorPassing.reverseDigitsTail(1200) + " 907=" + AccumulatorPassing.reverseDigitsTail(907));
        System.out.println("1290 example1 answer=" + new BinaryListValue().getDecimalValue(ListNode.of(1, 0, 1)));
        System.out.println("1290 example2 answer=" + new BinaryListValue().getDecimalValue(ListNode.of(0)));
        System.out.println("129 example1 answer=" + new RootLeafNumbers().sumNumbers(TreeBuild.fromLevelOrder(1, 2, 3)));
        System.out.println("129 example2 answer=" + new RootLeafNumbers().sumNumbers(TreeBuild.fromLevelOrder(4, 9, 0, 5, 1)));
        System.out.println("726 example1 answer=" + new CountOfAtoms().countOfAtoms("H2O"));
        System.out.println("726 example2 answer=" + new CountOfAtoms().countOfAtoms("Mg(OH)2"));
        System.out.println("726 example3 answer=" + new CountOfAtoms().countOfAtoms("K4(ON(SO3)2)2"));
    }
}
