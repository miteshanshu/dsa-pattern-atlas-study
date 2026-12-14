package atlas.atsim;

/** The 18.22 lesson: the simultaneous walk on two trees, and the two problems. */
public final class SimDemo {

    private SimDemo() {
    }

    private static SimNode lesson() {
        return new SimNode(1,
                new SimNode(2, new SimNode(4), new SimNode(5)),
                new SimNode(3, null, new SimNode(6)));
    }

    private static SimNode lastLeafChanged() {
        return new SimNode(1,
                new SimNode(2, new SimNode(4), new SimNode(5)),
                new SimNode(3, null, new SimNode(7)));
    }

    private static SimNode shallow() {
        return new SimNode(1, new SimNode(2), null);
    }

    private static SimNode deeper() {
        return new SimNode(1, null, new SimNode(2));
    }

    public static void main(String[] args) {
        SimSame check = new SimSame();
        System.out.println("lesson: tree with its copy " + check.same(lesson(), check.copy(lesson()))
                + " pairs " + check.pairs());
        System.out.println("lesson: last leaf changed " + check.same(lesson(), lastLeafChanged())
                + " pairs " + check.pairs());
        System.out.println("lesson: 1/2 against 1/null,2 " + check.same(shallow(), deeper())
                + " pairs " + check.pairs());
        System.out.println("lesson: part found in the tree " + check.subtree(lesson(), new SimNode(3, null, new SimNode(6)))
                + " pairs " + check.pairs());
        System.out.println("100 first -> " + Q100.isSameTree(
                SimOracle.fromQueue(new Integer[] {1, 2, 3}), SimOracle.fromQueue(new Integer[] {1, 2, 3})));
        System.out.println("100 second -> " + Q100.isSameTree(
                SimOracle.fromQueue(new Integer[] {1, 2}), SimOracle.fromQueue(new Integer[] {1, null, 2})));
        System.out.println("100 third -> " + Q100.isSameTree(
                SimOracle.fromQueue(new Integer[] {1, 2, 1}), SimOracle.fromQueue(new Integer[] {1, 1, 2})));
        System.out.println("572 first -> " + Q572.isSubtree(
                SimOracle.fromQueue(new Integer[] {3, 4, 5, 1, 2}), SimOracle.fromQueue(new Integer[] {4, 1, 2})));
        System.out.println("572 second -> " + Q572.isSubtree(
                SimOracle.fromQueue(new Integer[] {3, 4, 5, 1, 2, null, null, null, null, 0}),
                SimOracle.fromQueue(new Integer[] {4, 1, 2})));
        System.out.println("oracle -> same " + SimOracle.same(new Integer[] {1, 2, 3}, new Integer[] {1, 2, 3})
                + " shape " + SimOracle.same(new Integer[] {1, 2}, new Integer[] {1, null, 2})
                + " subtree " + SimOracle.subtree(new Integer[] {3, 4, 5, 1, 2}, new Integer[] {4, 1, 2}));
    }
}
