package atlas.atlca;

/** The 18.15 lesson: one tree asked two ways, and the two problems. */
public final class LcaDemo {

    private LcaDemo() {
    }

    private static LcaNode lesson() {
        return new LcaNode(1,
                new LcaNode(2, new LcaNode(4), new LcaNode(5)),
                new LcaNode(3, null, new LcaNode(6)));
    }

    private static LcaNode search() {
        return LcaOracle.fromSlots(new Integer[] {6, 2, 8, 0, 4, 7, 9, null, null, 3, 5});
    }

    public static void main(String[] args) {
        Lca walk = new Lca();
        System.out.println("lesson: 4 and 5 -> " + walk.byRecursion(lesson(), 4, 5) + " visits " + walk.visits());
        System.out.println("lesson: 4 and 6 -> " + walk.byRecursion(lesson(), 4, 6) + " visits " + walk.visits());
        System.out.println("lesson: parent map 4 and 6 -> " + walk.byParentMap(lesson(), 4, 6) + " visits " + walk.visits()
                + " mapped " + walk.mapped() + " steps " + walk.steps());
        System.out.println("235 first -> " + Q235.lowestCommonAncestor(search(), 2, 8));
        System.out.println("235 second -> " + Q235.lowestCommonAncestor(search(), 2, 4));
        System.out.println("235 third -> " + Q235.lowestCommonAncestor(LcaOracle.fromSlots(new Integer[] {2, 1}), 2, 1));
        System.out.println("1123 first -> " + Q1123.lcaDeepestLeaves(LcaOracle.fromSlots(new Integer[] {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4})));
        System.out.println("1123 second -> " + Q1123.lcaDeepestLeaves(LcaOracle.fromSlots(new Integer[] {1})));
        System.out.println("1123 third -> " + Q1123.lcaDeepestLeaves(LcaOracle.fromSlots(new Integer[] {0, 1, 3, null, 2})));
        System.out.println("oracle -> 4 and 6 " + LcaOracle.lowest(new Integer[] {1, 2, 3, 4, 5, null, 6}, 4, 6)
                + " deepest " + LcaOracle.deepestLeaves(new Integer[] {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4}));
    }
}
