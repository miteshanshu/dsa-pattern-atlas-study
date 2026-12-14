package atlas.attreerep;

import java.util.List;

/** The 18.02 lesson: one tree in both forms, the round trip, and the two practice problems. */
public final class RepDemo {

    private RepDemo() {
    }

    private static String text(List<Integer> values) {
        StringBuilder line = new StringBuilder("[");
        for (int at = 0; at < values.size(); at++) {
            if (at > 0) {
                line.append(", ");
            }
            line.append(values.get(at));
        }
        return line.append(']').toString();
    }

    public static void main(String[] args) {
        ArrayTree complete = new ArrayTree(new Integer[] {4, 2, 7, 1, 3, 6, 9});
        System.out.println("lesson: slots " + complete.slots() + " size " + complete.size());
        System.out.println("children: 0 -> " + complete.leftOf(0) + " " + complete.rightOf(0)
                + ", 3 -> " + complete.leftOf(3) + " " + complete.rightOf(3));
        System.out.println("parents: 6 -> " + complete.parentOf(6) + ", 1 -> " + complete.parentOf(1)
                + ", 0 -> " + complete.parentOf(0));
        BinNode root = complete.toNodes();
        ArrayTree back = ArrayTree.fromNodes(root);
        System.out.println("round trip: slots " + back.slots() + " size " + back.size()
                + " agree " + (back.slots() == complete.slots() && back.size() == complete.size()));
        ArrayTree sparse = new ArrayTree(new Integer[] {1, 2, null, 3});
        BinNode sparseRoot = sparse.toNodes();
        System.out.println("sparse: slots " + sparse.slots() + " size " + sparse.size()
                + " nodes " + RepOracle.nodes(sparseRoot) + " level order " + text(RepOracle.levelOrder(sparseRoot)));
        System.out.println("226 first -> " + text(RepOracle.levelOrder(Q226.invertTree(
                new ArrayTree(new Integer[] {4, 2, 7, 1, 3, 6, 9}).toNodes()))));
        System.out.println("226 second -> " + text(RepOracle.levelOrder(Q226.invertTree(
                new ArrayTree(new Integer[] {2, 1, 3}).toNodes()))));
        System.out.println("226 empty -> " + text(RepOracle.levelOrder(Q226.invertTree(null))));
        System.out.println("617 first -> " + text(RepOracle.levelOrder(Q617.mergeTrees(
                new ArrayTree(new Integer[] {1, 3, 2, 5}).toNodes(),
                new ArrayTree(new Integer[] {2, 1, 3, null, 4, null, 7}).toNodes()))));
        System.out.println("617 second -> " + text(RepOracle.levelOrder(Q617.mergeTrees(
                new ArrayTree(new Integer[] {1}).toNodes(),
                new ArrayTree(new Integer[] {1, 2}).toNodes()))));
    }
}
