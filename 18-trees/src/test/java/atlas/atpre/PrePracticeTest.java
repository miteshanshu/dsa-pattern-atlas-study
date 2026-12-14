package atlas.atpre;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PrePracticeTest {

    private static PreNode tree(Integer[] levelOrder) {
        return PreOracle.fromLevelOrder(levelOrder);
    }

    private static List<String> pathsByHand(PreNode root) {
        List<String> paths = new ArrayList<>();
        List<PreNode> stack = new ArrayList<>();
        List<String> sofar = new ArrayList<>();
        if (root != null) {
            stack.add(root);
            sofar.add(Integer.toString(root.value));
        }
        while (!stack.isEmpty()) {
            PreNode node = stack.remove(stack.size() - 1);
            String here = sofar.remove(sofar.size() - 1);
            if (node.left == null && node.right == null) {
                paths.add(here);
                continue;
            }
            if (node.right != null) {
                stack.add(node.right);
                sofar.add(here + "->" + node.right.value);
            }
            if (node.left != null) {
                stack.add(node.left);
                sofar.add(here + "->" + node.left.value);
            }
        }
        return paths;
    }

    @Test
    void official144Examples() {
        assertEquals(List.of(1, 2, 3), Q144.preorderTraversal(tree(new Integer[] {1, null, 2, 3})));
        assertEquals(List.of(1, 2, 4, 5, 6, 7, 3, 8, 9), Q144.preorderTraversal(tree(
                new Integer[] {1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9})));
        assertTrue(Q144.preorderTraversal(tree(new Integer[] {})).isEmpty());
        assertEquals(List.of(1), Q144.preorderTraversal(tree(new Integer[] {1})));
    }

    @Test
    void official144Edges() {
        assertTrue(Q144.preorderTraversal(null).isEmpty());
        assertEquals(List.of(2, 3), Q144.preorderTraversal(tree(new Integer[] {2, null, 3})));
        assertEquals(List.of(1, 2, 3), Q144.preorderTraversal(tree(new Integer[] {1, 2, 3})));
        assertEquals(List.of(5, 4, 6), Q144.preorderTraversal(tree(new Integer[] {5, 4, null, null, 6})));
    }

    @Test
    void official257Examples() {
        assertEquals(List.of("1->2->5", "1->3"), Q257.binaryTreePaths(tree(new Integer[] {1, 2, 3, null, 5})));
        assertEquals(List.of("1"), Q257.binaryTreePaths(tree(new Integer[] {1})));
    }

    @Test
    void official257Edges() {
        assertTrue(Q257.binaryTreePaths(null).isEmpty());
        assertEquals(List.of("1->2"), Q257.binaryTreePaths(tree(new Integer[] {1, 2})));
        assertEquals(List.of("1->2", "1->3"), Q257.binaryTreePaths(tree(new Integer[] {1, 2, 3})));
    }

    @Test
    void onePathIsWrittenPerLeaf() {
        PreNode root = tree(new Integer[] {1, 2, 3, 4, 5, 6, 7});
        assertEquals(4, Q257.binaryTreePaths(root).size());
        assertEquals(List.of("1->2->4", "1->2->5", "1->3->6", "1->3->7"), Q257.binaryTreePaths(root));
    }

    @Test
    void q144AgreesWithTheOracleOnTwoHundredRandomTrees() {
        Random random = new Random(1806);
        for (int round = 0; round < 200; round++) {
            PreNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(PreOracle.preorder(PreOracle.slots(root)), Q144.preorderTraversal(root), "round " + round);
        }
    }

    @Test
    void q257AgreesWithAQueueOnTwoHundredRandomTrees() {
        Random random = new Random(1807);
        for (int round = 0; round < 200; round++) {
            PreNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(pathsByHand(root), Q257.binaryTreePaths(root), "round " + round);
        }
    }

    private static PreNode randomTree(Random random, int size) {
        List<PreNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new PreNode(random.nextInt(20)));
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
