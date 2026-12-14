package atlas.trees;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import atlas.trees.TreeTraversal.TreeNode;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class TreePracticeTest {
    private static TreeNode copy(TreeNode n) {
        if (n == null) return null;
        TreeNode c = new TreeNode(n.val);
        c.left = copy(n.left);
        c.right = copy(n.right);
        return c;
    }

    @Test
    void preorderExamplesAndTheStackOracle() {
        PreorderTraversal p = new PreorderTraversal();
        assertEquals(List.of(1, 2, 3), p.preorderTraversal(TreeBuild.fromLevelOrder(1, null, 2, 3)));
        assertEquals(List.of(1, 2, 4, 5, 6, 7, 3, 8, 9), p.preorderTraversal(TreeBuild.fromLevelOrder(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9)));
        assertEquals(List.of(), p.preorderTraversal(null));
        assertEquals(List.of(1), p.preorderTraversal(new TreeNode(1)));
        Random r = new Random(144);
        for (int rep = 0; rep < 500; rep++) {
            TreeNode t = TreeTest.random(r, r.nextInt(101), 100);
            assertEquals(TreeOracle.preorder(t), p.preorderTraversal(t));
        }
        assertEquals(100, p.preorderTraversal(TreeBuild.chain(100, -100, false)).size());
    }

    @Test
    void pathSumExamplesAndTheStackOracle() {
        PathSumTwo s = new PathSumTwo();
        assertEquals(List.of(List.of(5, 4, 11, 2), List.of(5, 8, 4, 5)), s.pathSum(TreeBuild.fromLevelOrder(5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1), 22));
        assertEquals(List.of(), s.pathSum(TreeBuild.fromLevelOrder(1, 2, 3), 5));
        assertEquals(List.of(), s.pathSum(TreeBuild.fromLevelOrder(1, 2), 0));
        assertEquals(List.of(), s.pathSum(null, 0));
        assertEquals(List.of(List.of(-3)), s.pathSum(new TreeNode(-3), -3));
        Random r = new Random(113);
        for (int rep = 0; rep < 800; rep++) {
            TreeNode t = TreeTest.random(r, r.nextInt(60), 4);
            int target = r.nextInt(25) - 10;
            assertEquals(TreeOracle.pathsWithSum(t, target), s.pathSum(t, target), "target=" + target);
        }
    }

    @Test
    void pathSumAtTheLargestDepth() {
        TreeTest.withBigStack(this::pathSumDeep);
    }

    private void pathSumDeep() {
        PathSumTwo s = new PathSumTwo();
        TreeNode chain = TreeBuild.chain(5000, 1, true);
        List<List<Integer>> got = s.pathSum(chain, 5000);
        assertEquals(1, got.size());
        assertEquals(5000, got.get(0).size());
        assertEquals(List.of(), s.pathSum(chain, 4999));
        assertEquals(TreeOracle.pathsWithSum(chain, 5000), got);
    }

    @Test
    void deleteLeavesExamplesAndTheRepeatingOracle() {
        DeleteLeaves d = new DeleteLeaves();
        assertEquals(java.util.Arrays.asList(1, null, 3, null, 4), TreeBuild.toLevelOrder(d.removeLeafNodes(TreeBuild.fromLevelOrder(1, 2, 3, 2, null, 2, 4), 2)));
        assertEquals(java.util.Arrays.asList(1, 3, null, null, 2), TreeBuild.toLevelOrder(d.removeLeafNodes(TreeBuild.fromLevelOrder(1, 3, 3, 3, 2), 3)));
        assertEquals(List.of(1), TreeBuild.toLevelOrder(d.removeLeafNodes(TreeBuild.fromLevelOrder(1, 2, null, 2, null, 2), 2)));
        assertNull(d.removeLeafNodes(new TreeNode(5), 5));
        Random r = new Random(1325);
        for (int rep = 0; rep < 800; rep++) {
            TreeNode t = TreeTest.random(r, 1 + r.nextInt(60), 3);
            int target = 1 + r.nextInt(3);
            TreeNode a = copy(t);
            TreeNode b = copy(t);
            assertEquals(TreeBuild.toLevelOrder(TreeOracle.deleteLeavesByRepeating(a, target)), TreeBuild.toLevelOrder(d.removeLeafNodes(b, target)), "target=" + target);
        }
    }

    @Test
    void deleteLeavesAtTheLargestDepth() {
        TreeTest.withBigStack(this::deleteLeavesDeep);
    }

    private void deleteLeavesDeep() {
        DeleteLeaves d = new DeleteLeaves();
        assertNull(d.removeLeafNodes(TreeBuild.chain(3000, 1, true), 1));
        TreeNode kept = d.removeLeafNodes(TreeBuild.chain(3000, 2, false), 1);
        assertEquals(3000, TreeTraversal.size(kept));
    }
}
