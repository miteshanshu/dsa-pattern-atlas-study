package atlas.trees;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import atlas.trees.TreeTraversal.TreeNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class TreeTest {
    static TreeNode random(Random r, int n, int range) {
        if (n == 0) return null;
        TreeNode root = new TreeNode(r.nextInt(2 * range + 1) - range);
        List<TreeNode> open = new ArrayList<>();
        open.add(root);
        for (int i = 1; i < n; i++) {
            TreeNode parent = open.get(r.nextInt(open.size()));
            TreeNode child = new TreeNode(r.nextInt(2 * range + 1) - range);
            if (parent.left == null && (parent.right != null || r.nextBoolean())) parent.left = child;
            else if (parent.right == null) parent.right = child;
            else parent.left = child;
            open.add(child);
            open.removeIf(x -> x.left != null && x.right != null);
        }
        return root;
    }

    /** Runs a check on a thread with a 64 MB stack, so a chain of 5000 calls is tested at its official size without depending on the default stack of the test thread. */
    static void withBigStack(Runnable check) {
        Throwable[] failure = new Throwable[1];
        Thread t = new Thread(null, () -> {
            try {
                check.run();
            } catch (Throwable e) {
                failure[0] = e;
            }
        }, "deep", 64L << 20);
        t.start();
        try {
            t.join();
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
        if (failure[0] instanceof Error) throw (Error) failure[0];
        if (failure[0] instanceof RuntimeException) throw (RuntimeException) failure[0];
    }

    @Test
    void ordersOfTheLessonTree() {
        TreeNode t = TreeBuild.fromLevelOrder(1, 2, 3);
        assertEquals(List.of(1, 2, 3), TreeTraversal.preorder(t));
        assertEquals(List.of(2, 1, 3), TreeTraversal.inorder(t));
        assertEquals(List.of(2, 3, 1), TreeTraversal.postorder(t));
        assertEquals(List.of("enter 1", "enter 2", "between 2", "leave 2", "between 1", "enter 3", "between 3", "leave 3", "leave 1"), TreeTraversal.trace(t));
        assertEquals(7, TreeTraversal.callsByRunning(t));
        assertEquals(List.of(), TreeTraversal.preorder(null));
        assertEquals(1, TreeTraversal.callsByRunning(null));
        assertEquals(List.of(1, 2, 3), TreeTraversal.preorder(TreeBuild.fromLevelOrder(1, null, 2, 3)));
    }

    @Test
    void levelOrderFormRoundTrips() {
        Integer[] form = {1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9};
        assertEquals(java.util.Arrays.asList(form), TreeBuild.toLevelOrder(TreeBuild.fromLevelOrder(form)));
        assertNull(TreeBuild.fromLevelOrder());
        assertEquals(List.of(), TreeBuild.toLevelOrder(null));
    }

    @Test
    void recursiveOrdersMatchTheStackOracles() {
        Random r = new Random(1214);
        for (int rep = 0; rep < 600; rep++) {
            TreeNode t = random(r, r.nextInt(40), 9);
            assertEquals(TreeOracle.preorder(t), TreeTraversal.preorder(t));
            assertEquals(TreeOracle.inorder(t), TreeTraversal.inorder(t));
            assertEquals(TreeOracle.postorder(t), TreeTraversal.postorder(t));
            int n = TreeTraversal.size(t);
            assertEquals(2L * n + 1, TreeTraversal.callsByRunning(t));
            assertEquals(3 * n, TreeTraversal.trace(t).size());
        }
    }

    @Test
    void depthOfFiveThousandIsSafe() {
        TreeNode left = TreeBuild.chain(5000, 7, true);
        assertEquals(5000, TreeTraversal.height(left));
        assertEquals(5000, TreeTraversal.preorder(left).size());
        assertEquals(5000, TreeTraversal.postorder(left).size());
        assertEquals(10001, TreeTraversal.callsByRunning(left));
        TreeNode right = TreeBuild.chain(5000, 7, false);
        assertEquals(5000, TreeTraversal.inorder(right).size());
    }
}
