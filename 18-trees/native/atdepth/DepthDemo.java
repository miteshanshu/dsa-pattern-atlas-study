package atlas.atdepth;

/** The 18.08 lesson: one tree measured both ways, and the two practice problems. */
public final class DepthDemo {

    private DepthDemo() {
    }

    private static DepthNode lesson() {
        return new DepthNode(1,
                new DepthNode(2, new DepthNode(4), new DepthNode(5)),
                new DepthNode(3, null, new DepthNode(6)));
    }

    public static void main(String[] args) {
        Depth walk = new Depth();
        int recursion = walk.byRecursion(lesson());
        System.out.println("lesson: by recursion depth " + recursion + " visits " + walk.visits() + " deepest " + walk.deepest());
        int queue = walk.byQueue(lesson());
        System.out.println("lesson: by queue depth " + queue + " visits " + walk.visits()
                + " queue max " + walk.queueMax() + " levels " + walk.levels());
        System.out.println("agree " + (recursion == queue));
        System.out.println("104 first -> " + Q104.maxDepth(DepthOracle.fromSlots(new Integer[] {3, 9, 20, null, null, 15, 7})));
        System.out.println("104 second -> " + Q104.maxDepth(DepthOracle.fromSlots(new Integer[] {1, null, 2})));
        System.out.println("104 empty -> " + Q104.maxDepth(null));
        System.out.println("543 first -> " + new Q543().diameterOfBinaryTree(DepthOracle.fromSlots(new Integer[] {1, 2, 3, 4, 5})));
        System.out.println("543 second -> " + new Q543().diameterOfBinaryTree(DepthOracle.fromSlots(new Integer[] {1, 2})));
        System.out.println("oracle -> depth " + DepthOracle.depth(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " diameter " + DepthOracle.diameter(new Integer[] {1, 2, 3, 4, 5, null, 6}));
    }
}
