package atlas.atdp;

/** The 18.12 lesson: one tree solved by a table from every subtree, and the two problems. */
public final class DpDemo {

    private DpDemo() {
    }

    private static DpNode lesson() {
        return new DpNode(3, new DpNode(2, null, new DpNode(3)), new DpNode(3, null, new DpNode(1)));
    }

    public static void main(String[] args) {
        TreeDp walk = new TreeDp();
        int haul = walk.rob(lesson());
        System.out.println("lesson: rob " + haul + " visits " + walk.visits() + " states " + walk.states());
        System.out.println("lesson: coins " + walk.coins(DpOracle.fromSlots(new Integer[] {3, 0, 0})) + " visits " + walk.visits());
        System.out.println("337 first -> " + Q337.rob(DpOracle.fromSlots(new Integer[] {3, 2, 3, null, 3, null, 1})));
        System.out.println("337 second -> " + Q337.rob(DpOracle.fromSlots(new Integer[] {3, 4, 5, 1, 3, null, 1})));
        System.out.println("979 first -> " + new Q979().distributeCoins(DpOracle.fromSlots(new Integer[] {3, 0, 0})));
        System.out.println("979 second -> " + new Q979().distributeCoins(DpOracle.fromSlots(new Integer[] {0, 3, 0})));
        System.out.println("oracle -> rob " + DpOracle.rob(new Integer[] {3, 2, 3, null, 3, null, 1})
                + " coins " + DpOracle.coins(new Integer[] {0, 3, 0}));
    }
}
