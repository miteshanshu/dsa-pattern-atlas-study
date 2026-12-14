package atlas.atbst;

/** Prints the eleventh row's lesson counters and both practice problems. */
public final class LcaDemo {

    private LcaDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        BstLca lca = new BstLca();
        BstNode lesson = BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
        int[][] pairs = {{20, 40}, {20, 70}, {60, 80}, {40, 50}, {50, 80}};
        for (int[] pair : pairs) {
            lca.reset();
            Integer answer = lca.lca(lesson, pair[0], pair[1]);
            System.out.println("lesson lca " + pair[0] + "," + pair[1] + " value " + answer
                    + " steps " + lca.steps() + " path " + java.util.Arrays.toString(lca.visited()));
        }
        lca.reset();
        System.out.println("lesson paths 20,70 value " + lca.lcaByPaths(lesson, 20, 70)
                + " steps " + lca.steps());
        lca.reset();
        System.out.println("recursive 60,80 value " + lca.lcaRecursive(lesson, 60, 80)
                + " steps " + lca.steps());
        lca.reset();
        System.out.println("lesson lca 10,15 value " + lca.lca(lesson, 10, 15)
                + " steps " + lca.steps() + " path " + java.util.Arrays.toString(lca.visited()));
        lca.reset();
        System.out.println("lesson paths 10,15 value " + lca.lcaByPaths(lesson, 10, 15)
                + " steps " + lca.steps());
        System.out.println("lesson routes 20,40 " + lca.routes(lesson, 20, 40));
        System.out.println("lesson routes 60,80 " + lca.routes(lesson, 60, 80));
        BstNode empty = null;
        lca.reset();
        System.out.println("empty lca 20,40 value " + lca.lca(empty, 20, 40) + " steps " + lca.steps());
        System.out.println("empty routes 20,40 " + lca.routes(empty, 20, 40));

        BstNode small = BstNode.fromQueue(new Integer[] {6, 2, 8, 0, 4, 7, 9, null, null, 3, 5});
        System.out.println("235 first " + Q235.lowestCommonAncestor(small, 2, 8).value);
        System.out.println("235 second " + Q235.lowestCommonAncestor(small, 2, 4).value);
        System.out.println("235 third " + Q235.lowestCommonAncestor(BstNode.fromQueue(new Integer[] {2, 1}), 2, 1).value);
        BstNode general = BstNode.fromQueue(new Integer[] {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4});
        System.out.println("236 first " + Q236.lowestCommonAncestor(general, 5, 1).value);
        System.out.println("236 second " + Q236.lowestCommonAncestor(general, 5, 4).value);
        System.out.println("236 third " + Q236.lowestCommonAncestor(BstNode.fromQueue(new Integer[] {1, 2}), 1, 2).value);
    }
}
