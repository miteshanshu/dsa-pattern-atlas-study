package atlas.atlrv;

/** The 18.20 lesson: the two views by level and by depth, and the two problems. */
public final class LrvDemo {

    private LrvDemo() {
    }

    private static LrvNode lesson() {
        return new LrvNode(1,
                new LrvNode(2, new LrvNode(4), new LrvNode(5)),
                new LrvNode(3, null, new LrvNode(6)));
    }

    public static void main(String[] args) {
        LrvViews walk = new LrvViews();
        System.out.println("lesson: left by level " + walk.leftByLevel(lesson())
                + " levels " + walk.levels() + " visits " + walk.visits());
        System.out.println("lesson: right by level " + walk.rightByLevel(lesson()) + " visits " + walk.visits());
        System.out.println("lesson: left by depth " + walk.leftByDepth(lesson())
                + " levels " + walk.levels() + " visits " + walk.visits());
        System.out.println("lesson: right by depth " + walk.rightByDepth(lesson()) + " visits " + walk.visits());
        System.out.println("1609 first -> " + Q1609.isEvenOddTree(LrvOracle.fromQueue(
                new Integer[] {1, 10, 4, 3, null, 7, 9, 12, 8, 6, null, null, 2})));
        System.out.println("1609 second -> " + Q1609.isEvenOddTree(LrvOracle.fromQueue(new Integer[] {5, 4, 2, 3, 3, 7})));
        System.out.println("1609 third -> " + Q1609.isEvenOddTree(LrvOracle.fromQueue(new Integer[] {5, 9, 1, 3, 5, 7})));
        System.out.println("1448 first -> " + Q1448.goodNodes(LrvOracle.fromQueue(new Integer[] {3, 1, 4, 3, null, 1, 5})));
        System.out.println("1448 second -> " + Q1448.goodNodes(LrvOracle.fromQueue(new Integer[] {3, 3, null, 4, 2})));
        System.out.println("1448 third -> " + Q1448.goodNodes(LrvOracle.fromQueue(new Integer[] {1})));
        System.out.println("oracle -> left " + LrvOracle.leftView(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " right " + LrvOracle.rightView(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " evenOdd " + LrvOracle.evenOdd(new Integer[] {1, 10, 4, 3, null, 7, 9})
                + " good " + LrvOracle.goodNodes(new Integer[] {3, 1, 4, 3, null, 1, 5}));
    }
}
