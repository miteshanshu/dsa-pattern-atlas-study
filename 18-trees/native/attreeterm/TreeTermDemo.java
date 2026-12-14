package atlas.attreeterm;

import java.util.List;

/** The 18.01 lesson: one small tree, its vocabulary, and the two practice problems. */
public final class TreeTermDemo {

    private TreeTermDemo() {
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3, null, new TreeNode(6)));
        TreeShape shape = new TreeShape(root);
        shape.measure();
        System.out.println("lesson: root " + shape.root().value + " nodes " + shape.nodes()
                + " leaves " + shape.leaves() + " height " + shape.height());
        System.out.println("parents: 4 -> " + shape.parentOf(4) + ", 5 -> " + shape.parentOf(5)
                + ", 6 -> " + shape.parentOf(6));
        List<Integer> belowTwo = shape.childrenOf(2);
        System.out.println("children: 2 -> " + belowTwo.get(0) + " " + belowTwo.get(1)
                + ", 3 -> " + shape.childrenOf(3).get(0));
        StringBuilder depths = new StringBuilder();
        StringBuilder heights = new StringBuilder();
        for (int value = 1; value <= 6; value++) {
            if (value > 1) {
                depths.append(' ');
                heights.append(' ');
            }
            depths.append(value).append('=').append(shape.depthOf(value));
            heights.append(value).append('=').append(shape.heightOf(value));
        }
        System.out.println("depths: " + depths);
        System.out.println("heights: " + heights);
        StringBuilder leaves = new StringBuilder();
        for (int value : shape.leavesInWalkOrder()) {
            if (leaves.length() > 0) {
                leaves.append(' ');
            }
            leaves.append(value);
        }
        System.out.println("leaves: " + leaves);
        int[] parent = {-1, 0, 0, 1, 1, 2};
        boolean agree = TreeOracle.leaves(parent) == shape.leaves()
                && TreeOracle.height(parent) == shape.height()
                && TreeOracle.root(parent) + 1 == shape.root().value;
        System.out.println("oracle: nodes " + parent.length + " leaves " + TreeOracle.leaves(parent)
                + " height " + TreeOracle.height(parent) + " agree " + agree);
        System.out.println("2236 first -> " + Q2236.checkTree(new TreeNode(10, new TreeNode(4), new TreeNode(6))));
        System.out.println("2236 second -> " + Q2236.checkTree(new TreeNode(5, new TreeNode(3), new TreeNode(1))));
        System.out.println("404 first -> " + Q404.sumOfLeftLeaves(new TreeNode(3, new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)))));
        System.out.println("404 second -> " + Q404.sumOfLeftLeaves(new TreeNode(1)));
    }
}
