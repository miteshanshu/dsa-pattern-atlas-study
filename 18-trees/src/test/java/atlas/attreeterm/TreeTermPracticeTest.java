package atlas.attreeterm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;
import org.junit.jupiter.api.Test;

class TreeTermPracticeTest {

    private static TreeNode tree(Integer[] levelOrder) {
        if (levelOrder.length == 0 || levelOrder[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(levelOrder[0]);
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int at = 1;
        while (!queue.isEmpty() && at < levelOrder.length) {
            TreeNode node = queue.remove();
            if (at < levelOrder.length && levelOrder[at] != null) {
                node.left = new TreeNode(levelOrder[at]);
                queue.add(node.left);
            }
            at++;
            if (at < levelOrder.length && levelOrder[at] != null) {
                node.right = new TreeNode(levelOrder[at]);
                queue.add(node.right);
            }
            at++;
        }
        return root;
    }

    private static int leftLeavesByHand(TreeNode root) {
        int total = 0;
        Deque<TreeNode> stack = new ArrayDeque<>();
        Deque<Boolean> fromLeft = new ArrayDeque<>();
        if (root != null) {
            stack.push(root);
            fromLeft.push(Boolean.FALSE);
        }
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            boolean isLeft = fromLeft.pop();
            if (node.left == null && node.right == null) {
                if (isLeft) {
                    total += node.value;
                }
                continue;
            }
            if (node.right != null) {
                stack.push(node.right);
                fromLeft.push(Boolean.FALSE);
            }
            if (node.left != null) {
                stack.push(node.left);
                fromLeft.push(Boolean.TRUE);
            }
        }
        return total;
    }

    @Test
    void official2236Examples() {
        assertTrue(Q2236.checkTree(new TreeNode(10, new TreeNode(4), new TreeNode(6))));
        assertFalse(Q2236.checkTree(new TreeNode(5, new TreeNode(3), new TreeNode(1))));
    }

    @Test
    void official2236Edges() {
        assertTrue(Q2236.checkTree(new TreeNode(3, new TreeNode(1), new TreeNode(2))));
        assertTrue(Q2236.checkTree(new TreeNode(0, new TreeNode(0), new TreeNode(0))));
        assertThrows(IllegalArgumentException.class, () -> Q2236.checkTree(null));
        assertThrows(IllegalArgumentException.class, () -> Q2236.checkTree(new TreeNode(1)));
        assertThrows(IllegalArgumentException.class, () -> Q2236.checkTree(new TreeNode(1, new TreeNode(2), null)));
        assertThrows(IllegalArgumentException.class, () -> Q2236.checkTree(
                new TreeNode(1, new TreeNode(2, new TreeNode(3), null), new TreeNode(4))));
    }

    @Test
    void official404Example() {
        assertEquals(24, Q404.sumOfLeftLeaves(tree(new Integer[] {3, 9, 20, null, null, 15, 7})));
        assertEquals(0, Q404.sumOfLeftLeaves(tree(new Integer[] {1})));
    }

    @Test
    void official404Edges() {
        assertEquals(0, Q404.sumOfLeftLeaves(null));
        assertEquals(9, Q404.sumOfLeftLeaves(tree(new Integer[] {1, 9})));
        assertEquals(0, Q404.sumOfLeftLeaves(tree(new Integer[] {1, null, 9})));
        assertEquals(4, Q404.sumOfLeftLeaves(tree(new Integer[] {1, 2, 3, 4})));
    }

    @Test
    void aRightLeafIsNotCounted() {
        assertEquals(2, Q404.sumOfLeftLeaves(tree(new Integer[] {1, 2, 3})));
        assertEquals(4, Q404.sumOfLeftLeaves(tree(new Integer[] {1, 2, 3, 4})));
        assertEquals(9, Q404.sumOfLeftLeaves(tree(new Integer[] {1, 2, 3, 4, null, 5})));
    }

    @Test
    void q2236AgreesWithTheSumOnTwoHundredRandomTrees() {
        Random random = new Random(1801);
        for (int round = 0; round < 200; round++) {
            int root = random.nextInt(50);
            int left = random.nextInt(50);
            int right = random.nextInt(50);
            assertEquals(root == left + right, Q2236.checkTree(new TreeNode(root, new TreeNode(left), new TreeNode(right))),
                    root + " " + left + " " + right);
        }
    }

    @Test
    void q404AgreesWithAWalkOnTwoHundredRandomTrees() {
        Random random = new Random(1802);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(15) + 1;
            Integer[] levelOrder = new Integer[size];
            levelOrder[0] = random.nextInt(20) + 1;
            for (int at = 1; at < size; at++) {
                levelOrder[at] = random.nextInt(4) == 0 ? null : random.nextInt(20) + 1;
            }
            TreeNode root = tree(levelOrder);
            assertEquals(leftLeavesByHand(root), Q404.sumOfLeftLeaves(root), "size " + size);
        }
    }
}
