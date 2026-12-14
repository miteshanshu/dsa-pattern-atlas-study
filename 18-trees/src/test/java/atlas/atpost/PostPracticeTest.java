package atlas.atpost;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PostPracticeTest {

    private static PostNode tree(Integer[] levelOrder) {
        return PostOracle.fromLevelOrder(levelOrder);
    }

    private static List<Integer> values(PostNode root) {
        List<Integer> out = new ArrayList<>();
        List<PostNode> queue = new ArrayList<>();
        if (root != null) {
            queue.add(root);
        }
        for (int at = 0; at < queue.size(); at++) {
            PostNode node = queue.get(at);
            out.add(node.value);
            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }
        return out;
    }

    private static PostNode copy(PostNode node) {
        if (node == null) {
            return null;
        }
        return new PostNode(node.value, copy(node.left), copy(node.right));
    }

    @Test
    void official872Examples() {
        assertTrue(Q872.leafSimilar(
                tree(new Integer[] {3, 5, 1, 6, 2, 9, 8, null, null, 7, 4}),
                tree(new Integer[] {3, 5, 1, 6, 7, 4, 2, null, null, null, null, null, null, 9, 8})));
        assertFalse(Q872.leafSimilar(tree(new Integer[] {1, 2, 3}), tree(new Integer[] {1, 3, 2})));
    }

    @Test
    void official872Edges() {
        assertTrue(Q872.leafSimilar(null, null));
        assertFalse(Q872.leafSimilar(null, new PostNode(1)));
        assertTrue(Q872.leafSimilar(new PostNode(4), new PostNode(4)));
        assertFalse(Q872.leafSimilar(new PostNode(4), new PostNode(5)));
    }

    @Test
    void official1325Examples() {
        assertEquals(List.of(1, 3, 4), values(Q1325.removeLeafNodes(tree(new Integer[] {1, 2, 3, 2, null, 2, 4}), 2)));
        assertEquals(List.of(1, 3, 2), values(Q1325.removeLeafNodes(tree(new Integer[] {1, 3, 3, 3, 2}), 3)));
    }

    @Test
    void official1325Edges() {
        assertNull(Q1325.removeLeafNodes(null, 5));
        assertNull(Q1325.removeLeafNodes(new PostNode(5), 5));
        assertEquals(List.of(5), values(Q1325.removeLeafNodes(new PostNode(5), 6)));
        assertEquals(List.of(2, 2), values(Q1325.removeLeafNodes(tree(new Integer[] {2, 2, 3}), 3)));
    }

    @Test
    void q872AgreesWithTheLeafListsOnTwoHundredRandomPairs() {
        Random random = new Random(1812);
        for (int round = 0; round < 200; round++) {
            PostNode first = randomTree(random, random.nextInt(10) + 1);
            PostNode second = randomTree(random, random.nextInt(10) + 1);
            assertEquals(PostOracle.leaves(first).equals(PostOracle.leaves(second)),
                    Q872.leafSimilar(first, second), "round " + round);
        }
    }

    @Test
    void q1325RemovesRepeatedlyOnTwoHundredRandomTrees() {
        Random random = new Random(1813);
        for (int round = 0; round < 200; round++) {
            int target = random.nextInt(5);
            PostNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(values(stripAll(copy(root), target)), values(Q1325.removeLeafNodes(copy(root), target)),
                    "round " + round);
        }
    }

    private static PostNode stripAll(PostNode root, int target) {
        PostNode current = root;
        while (true) {
            List<PostNode> queue = new ArrayList<>();
            List<PostNode> above = new ArrayList<>();
            List<PostNode> doomed = new ArrayList<>();
            List<PostNode> doomedAbove = new ArrayList<>();
            if (current != null) {
                queue.add(current);
                above.add(null);
            }
            for (int at = 0; at < queue.size(); at++) {
                PostNode node = queue.get(at);
                if (node.left == null && node.right == null && node.value == target) {
                    doomed.add(node);
                    doomedAbove.add(above.get(at));
                    continue;
                }
                if (node.left != null) {
                    queue.add(node.left);
                    above.add(node);
                }
                if (node.right != null) {
                    queue.add(node.right);
                    above.add(node);
                }
            }
            if (doomed.isEmpty()) {
                return current;
            }
            for (int at = 0; at < doomed.size(); at++) {
                PostNode node = doomed.get(at);
                PostNode parent = doomedAbove.get(at);
                if (parent == null) {
                    current = null;
                } else if (parent.left == node) {
                    parent.left = null;
                } else if (parent.right == node) {
                    parent.right = null;
                }
            }
        }
    }

    @Test
    void q1325KeepsLeavesThatDoNotMatch() {
        assertEquals(List.of(1, 2), values(Q1325.removeLeafNodes(tree(new Integer[] {1, 2, 3}), 3)));
    }

    private static PostNode randomTree(Random random, int size) {
        List<PostNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new PostNode(random.nextInt(5)));
        }
        for (int value = 2; value <= size; value++) {
            int placed = 0;
            while (placed == 0) {
                int above = random.nextInt(value - 1);
                if (nodes.get(above).left == null && random.nextBoolean()) {
                    nodes.get(above).left = nodes.get(value - 1);
                    placed = 1;
                } else if (nodes.get(above).right == null) {
                    nodes.get(above).right = nodes.get(value - 1);
                    placed = 1;
                }
            }
        }
        return nodes.get(0);
    }
}
