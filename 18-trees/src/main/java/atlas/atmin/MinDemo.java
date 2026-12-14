package atlas.atmin;

/** The 18.09 lesson: one tree measured both ways, the one-child trap, and the two problems. */
public final class MinDemo {

    private MinDemo() {
    }

    private static MinNode lesson() {
        return new MinNode(1, new MinNode(2, new MinNode(4), new MinNode(5)), new MinNode(3));
    }

    private static MinNode oneChild() {
        return new MinNode(1, new MinNode(2, new MinNode(4), new MinNode(5)), null);
    }

    private static MinNode rightChain() {
        return new MinNode(2, null, new MinNode(3, null, new MinNode(4, null, new MinNode(5, null, new MinNode(6)))));
    }

    public static void main(String[] args) {
        Minimum walk = new Minimum();
        int queue = walk.byQueue(lesson());
        System.out.println("lesson: by queue " + queue + " visits " + walk.visits()
                + " queue max " + walk.queueMax() + " levels " + walk.levels());
        int recursion = walk.byRecursion(lesson());
        System.out.println("lesson: by recursion " + recursion + " visits " + walk.visits());
        System.out.println("agree " + (queue == recursion));
        System.out.println("one child: by queue " + walk.byQueue(oneChild()) + " by recursion " + walk.byRecursion(oneChild()));
        System.out.println("111 first -> " + Q111.minDepth(MinOracle.fromSlots(new Integer[] {3, 9, 20, null, null, 15, 7})));
        System.out.println("111 second -> " + Q111.minDepth(rightChain()));
        System.out.println("111 empty -> " + Q111.minDepth(null));
        System.out.println("110 first -> " + Q110.isBalanced(MinOracle.fromSlots(new Integer[] {3, 9, 20, null, null, 15, 7})));
        System.out.println("110 second -> " + Q110.isBalanced(MinOracle.fromSlots(new Integer[] {1, 2, 2, 3, 3, null, null, 4, 4})));
        System.out.println("110 empty -> " + Q110.isBalanced(null));
        System.out.println("oracle -> min " + MinOracle.minDepth(new Integer[] {1, 2, 3, 4, 5, null, null})
                + " balanced " + MinOracle.balanced(new Integer[] {1, 2, 3, 4, 5, null, null}));
    }
}
