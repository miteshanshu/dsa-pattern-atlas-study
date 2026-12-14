package atlas.atrun;

/** The 18.13 lesson: one tree walked with a running state, and the two problems. */
public final class RunDemo {

    private RunDemo() {
    }

    private static RunNode lesson() {
        return new RunNode(1,
                new RunNode(2, new RunNode(4), new RunNode(5)),
                new RunNode(3, null, new RunNode(6)));
    }

    public static void main(String[] args) {
        Running walk = new Running();
        System.out.println("lesson: sum 8 hits " + walk.hits(lesson(), 8) + " visits " + walk.visits() + " leaves " + walk.leaves());
        System.out.println("lesson: paths " + walk.pseudoPalindromic(lesson()) + " visits " + walk.visits() + " leaves " + walk.leaves());
        System.out.println("lesson: max diff " + walk.maxDifference(lesson()) + " visits " + walk.visits());
        System.out.println("1457 first -> " + Q1457.pseudoPalindromicPaths(RunOracle.fromSlots(new Integer[] {2, 3, 1, 3, 1, null, 1})));
        System.out.println("1457 second -> " + Q1457.pseudoPalindromicPaths(RunOracle.fromSlots(new Integer[] {2, 1, 1, 1, 3, null, null, null, null, null, 1})));
        System.out.println("1457 third -> " + Q1457.pseudoPalindromicPaths(RunOracle.fromSlots(new Integer[] {9})));
        System.out.println("1026 first -> " + Q1026.maxAncestorDiff(RunOracle.fromSlots(new Integer[] {8, 3, 10, 1, 6, null, 14, null, null, 4, 7, 13})));
        System.out.println("1026 second -> " + Q1026.maxAncestorDiff(RunOracle.fromSlots(new Integer[] {1, null, 2, null, null, null, 0, null, null, null, null, null, null, 3})));
        System.out.println("oracle -> hits " + RunOracle.hits(new Integer[] {1, 2, 3, 4, 5, null, 6}, 8)
                + " paths " + RunOracle.pseudoPalindromic(new Integer[] {2, 3, 1, 3, 1, null, 1})
                + " max diff " + RunOracle.maxDifference(new Integer[] {8, 3, 10, 1, 6, null, 14, null, null, 4, 7, 13}));
    }
}
