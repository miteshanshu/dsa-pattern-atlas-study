package atlas.atiterdfs;

/** Prints the lesson tree, the three walks, the graph walk and the two practice problems. */
public final class DfsDemo {
    private DfsDemo() {}

    public static void main(String[] args) {
        TreeNode lesson = TreeNode.of(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9);
        IterativeDfs dfs = new IterativeDfs();
        System.out.println("lesson  tree 1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9");
        System.out.println("pre     " + dfs.preorder(lesson));
        System.out.println("counts  " + dfs.stats());
        dfs.reset();
        System.out.println("in      " + dfs.inorder(lesson));
        System.out.println("counts  " + dfs.stats());
        dfs.reset();
        System.out.println("post    " + dfs.postorder(lesson));
        System.out.println("counts  " + dfs.stats());
        dfs.reset();
        System.out.println("depth   " + dfs.maxDepth(lesson));
        NaryNode nary = NaryNode.of(1, null, 3, 2, 4, null, 5, 6);
        dfs.reset();
        System.out.println("589     " + dfs.preorderNary(nary));
        System.out.println("counts  " + dfs.stats());
        Q145 q145 = new Q145();
        System.out.println("145     " + q145.postorderTraversal(TreeNode.of(1, null, 2, 3)));
        System.out.println("145 big " + q145.postorderTraversal(TreeNode.of(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9)));
        System.out.println("145 none " + q145.postorderTraversal(null));
        Q589 q589 = new Q589();
        System.out.println("589 a   " + q589.preorder(NaryNode.of(1, null, 3, 2, 4, null, 5, 6)));
        System.out.println("589 b   " + q589.preorder(NaryNode.of(1, null, 2, 3, 4, 5, null, null, 6, 7, null, 8, null, 9, 10, null, null, 11, null, 12, null, 13, null, null, 14)));
    }
}
