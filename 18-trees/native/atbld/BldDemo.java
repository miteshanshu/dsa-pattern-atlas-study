package atlas.atbld;

/** The 18.23 lesson: building a tree from two traversals, and the two problems. */
public final class BldDemo {

    private BldDemo() {
    }

    public static void main(String[] args) {
        BldTree builder = new BldTree();
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};
        int[] postorder = {9, 15, 7, 20, 3};

        BldNode first = builder.fromPreorderAndInorder(preorder, inorder);
        System.out.println("lesson: preorder and inorder " + BldTree.shape(first)
                + " nodes " + builder.nodes() + " lookups " + builder.lookups() + " mapped " + builder.mapped());
        BldNode second = builder.fromInorderAndPostorder(inorder, postorder);
        System.out.println("lesson: inorder and postorder " + BldTree.shape(second)
                + " nodes " + builder.nodes() + " lookups " + builder.lookups());
        System.out.println("lesson: the two builds agree " + BldTree.shape(first).equals(BldTree.shape(second)));
        System.out.println("lesson: slots " + java.util.Arrays.toString(BldTree.slots(first)));
        System.out.println("lesson: empty pair " + BldTree.shape(builder.fromPreorderAndInorder(new int[0], new int[0]))
                + " nodes " + builder.nodes());
        BldNode chain = builder.fromPreorderAndInorder(new int[] {1, 2, 3}, new int[] {3, 2, 1});
        System.out.println("lesson: left chain " + BldTree.shape(chain)
                + " nodes " + builder.nodes() + " lookups " + builder.lookups());
        System.out.println("lesson: single node " + BldTree.shape(builder.fromPreorderAndInorder(new int[] {-1}, new int[] {-1})));
        System.out.println("105 first -> " + BldTree.shape(Q105.buildTree(new int[] {3, 9, 20, 15, 7}, new int[] {9, 3, 15, 20, 7})));
        System.out.println("105 second -> " + BldTree.shape(Q105.buildTree(new int[] {-1}, new int[] {-1})));
        System.out.println("106 first -> " + BldTree.shape(Q106.buildTree(new int[] {9, 3, 15, 20, 7}, new int[] {9, 15, 7, 20, 3})));
        System.out.println("106 second -> " + BldTree.shape(Q106.buildTree(new int[] {-1}, new int[] {-1})));
        System.out.println("oracle -> pre-in " + BldOracle.fromPreorderAndInorder(preorder, inorder)
                + " in-post " + BldOracle.fromInorderAndPostorder(inorder, postorder));
    }
}
