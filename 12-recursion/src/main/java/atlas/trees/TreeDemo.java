package atlas.trees;

import atlas.trees.TreeTraversal.TreeNode;

/** Prints actual results of the traversal class and the official examples of the practice problems. */
public final class TreeDemo {
    private TreeDemo() { }

    public static void main(String[] args) {
        TreeNode three = TreeBuild.fromLevelOrder(1, 2, 3);
        System.out.println("three " + TreeBuild.toLevelOrder(three) + " pre=" + TreeTraversal.preorder(three) + " in=" + TreeTraversal.inorder(three) + " post=" + TreeTraversal.postorder(three) + " calls=" + TreeTraversal.callsByRunning(three));
        System.out.println("trace " + TreeTraversal.trace(three));
        TreeNode big = TreeBuild.fromLevelOrder(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9);
        System.out.println("big pre=" + TreeTraversal.preorder(big) + " in=" + TreeTraversal.inorder(big) + " post=" + TreeTraversal.postorder(big));
        System.out.println("big size=" + TreeTraversal.size(big) + " height=" + TreeTraversal.height(big) + " calls=" + TreeTraversal.callsByRunning(big));
        System.out.println("empty pre=" + TreeTraversal.preorder(null) + " calls=" + TreeTraversal.callsByRunning(null));
        PreorderTraversal p = new PreorderTraversal();
        System.out.println("144 example1 answer=" + p.preorderTraversal(TreeBuild.fromLevelOrder(1, null, 2, 3)));
        System.out.println("144 example2 answer=" + p.preorderTraversal(big));
        System.out.println("144 example3 answer=" + p.preorderTraversal(null));
        PathSumTwo s = new PathSumTwo();
        System.out.println("113 example1 answer=" + s.pathSum(TreeBuild.fromLevelOrder(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1), 22));
        System.out.println("113 example2 answer=" + s.pathSum(TreeBuild.fromLevelOrder(1, 2, 3), 5));
        System.out.println("113 example3 answer=" + s.pathSum(TreeBuild.fromLevelOrder(1, 2), 0));
        DeleteLeaves d = new DeleteLeaves();
        System.out.println("1325 example1 answer=" + TreeBuild.toLevelOrder(d.removeLeafNodes(TreeBuild.fromLevelOrder(1, 2, 3, 2, null, 2, 4), 2)));
        System.out.println("1325 example2 answer=" + TreeBuild.toLevelOrder(d.removeLeafNodes(TreeBuild.fromLevelOrder(1, 3, 3, 3, 2), 3)));
        System.out.println("1325 example3 answer=" + TreeBuild.toLevelOrder(d.removeLeafNodes(TreeBuild.fromLevelOrder(1, 2, null, 2, null, 2), 2)));
    }
}
