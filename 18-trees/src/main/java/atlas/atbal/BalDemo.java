package atlas.atbal;

/** The 18.11 lesson: one tree checked two ways from the leaves, and the two problems. */
public final class BalDemo {

    private BalDemo() {
    }

    private static BalNode lesson() {
        return new BalNode(1,
                new BalNode(2, new BalNode(4), new BalNode(5)),
                new BalNode(3, null, new BalNode(6)));
    }

    private static BalNode lopsided() {
        return new BalNode(1, new BalNode(2, new BalNode(3, new BalNode(4), null), null), null);
    }

    public static void main(String[] args) {
        BottomUp walk = new BottomUp();
        boolean balanced = walk.balanced(lesson());
        System.out.println("lesson: balanced " + balanced + " visits " + walk.visits() + " sentinel hits " + walk.sentinelHits());
        boolean searchTree = walk.searchTree(lesson());
        System.out.println("lesson: search tree " + searchTree + " visits " + walk.visits());
        System.out.println("lopsided: balanced " + walk.balanced(lopsided()) + " sentinel hits " + walk.sentinelHits());
        BalNode big = BalOracle.fromSlots(new Integer[] {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4});
        System.out.println("236 first -> " + Q236.lowestCommonAncestor(big, BalOracle.find(big, 5), BalOracle.find(big, 1)).value);
        System.out.println("236 second -> " + Q236.lowestCommonAncestor(big, BalOracle.find(big, 5), BalOracle.find(big, 4)).value);
        BalNode two = BalOracle.fromSlots(new Integer[] {1, 2});
        System.out.println("236 third -> " + Q236.lowestCommonAncestor(two, BalOracle.find(two, 1), BalOracle.find(two, 2)).value);
        System.out.println("98 first -> " + Q98.isValidBST(BalOracle.fromSlots(new Integer[] {2, 1, 3})));
        System.out.println("98 second -> " + Q98.isValidBST(BalOracle.fromSlots(new Integer[] {5, 1, 4, null, null, 3, 6})));
        System.out.println("oracle -> balanced " + BalOracle.balanced(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " search tree " + BalOracle.searchTree(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " lca " + BalOracle.lca(new Integer[] {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4}, 5, 4));
    }
}
