package atlas.attreerep;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RepPracticeTest {

    private static BinNode tree(Integer[] levelOrder) {
        return new ArrayTree(levelOrder).toNodes();
    }

    private static List<Integer> order(BinNode root) {
        return RepOracle.levelOrder(root);
    }

    @Test
    void official226Examples() {
        assertEquals(List.of(4, 7, 2, 9, 6, 3, 1), order(Q226.invertTree(tree(new Integer[] {4, 2, 7, 1, 3, 6, 9}))));
        assertEquals(List.of(2, 3, 1), order(Q226.invertTree(tree(new Integer[] {2, 1, 3}))));
        assertNull(Q226.invertTree(null));
    }

    @Test
    void official226Edges() {
        assertEquals(List.of(1), order(Q226.invertTree(tree(new Integer[] {1}))));
        BinNode chain = new BinNode(1, new BinNode(2, new BinNode(3), null), null);
        BinNode inverted = Q226.invertTree(chain);
        assertEquals(1, inverted.value);
        assertNull(inverted.left);
        assertEquals(2, inverted.right.value);
        assertEquals(3, inverted.right.right.value);
    }

    @Test
    void official617Examples() {
        assertEquals(List.of(3, 4, 5, 5, 4, 7), order(Q617.mergeTrees(
                tree(new Integer[] {1, 3, 2, 5}), tree(new Integer[] {2, 1, 3, null, 4, null, 7}))));
        assertEquals(List.of(2, 2), order(Q617.mergeTrees(tree(new Integer[] {1}), tree(new Integer[] {1, 2}))));
    }

    @Test
    void official617Edges() {
        BinNode only = tree(new Integer[] {5, 6});
        assertSame(only, Q617.mergeTrees(only, null));
        assertSame(only, Q617.mergeTrees(null, only));
        assertNull(Q617.mergeTrees(null, null));
        assertEquals(List.of(0), order(Q617.mergeTrees(tree(new Integer[] {0}), tree(new Integer[] {0}))));
    }

    @Test
    void theInversionSwapsEveryPairOfChildren() {
        BinNode root = tree(new Integer[] {4, 2, 7, 1, 3, 6, 9});
        Map<Integer, Integer> leftBefore = new HashMap<>();
        Map<Integer, Integer> rightBefore = new HashMap<>();
        recordPairs(root, leftBefore, rightBefore);
        Q226.invertTree(root);
        Map<Integer, Integer> leftAfter = new HashMap<>();
        Map<Integer, Integer> rightAfter = new HashMap<>();
        recordPairs(root, leftAfter, rightAfter);
        for (int value : leftBefore.keySet()) {
            assertEquals(rightBefore.get(value), leftAfter.get(value), "left of " + value);
            assertEquals(leftBefore.get(value), rightAfter.get(value), "right of " + value);
        }
    }

    private static void recordPairs(BinNode node, Map<Integer, Integer> left, Map<Integer, Integer> right) {
        if (node == null) {
            return;
        }
        left.put(node.value, node.left == null ? null : node.left.value);
        right.put(node.value, node.right == null ? null : node.right.value);
        recordPairs(node.left, left, right);
        recordPairs(node.right, left, right);
    }

    @Test
    void q226IsItsOwnInverseOnTwoHundredRandomTrees() {
        Random random = new Random(1803);
        for (int round = 0; round < 200; round++) {
            BinNode root = randomTree(random, random.nextInt(12) + 1);
            List<Integer> before = order(root);
            Q226.invertTree(Q226.invertTree(root));
            assertEquals(before, order(root), "size " + before.size());
        }
    }

    @Test
    void q617AgreesWithASumByHandOnTwoHundredRandomTrees() {
        Random random = new Random(1804);
        for (int round = 0; round < 200; round++) {
            BinNode first = randomTree(random, random.nextInt(8) + 1);
            BinNode second = randomTree(random, random.nextInt(8) + 1);
            List<Integer> byHand = new ArrayList<>();
            sumByHand(first, second, byHand);
            assertEquals(byHand, order(Q617.mergeTrees(first, second)), "round " + round);
        }
    }

    private static void sumByHand(BinNode first, BinNode second, List<Integer> out) {
        List<BinNode> left = new ArrayList<>();
        List<BinNode> right = new ArrayList<>();
        if (first != null || second != null) {
            left.add(first);
            right.add(second);
        }
        for (int at = 0; at < left.size(); at++) {
            BinNode one = left.get(at);
            BinNode two = right.get(at);
            out.add((one == null ? 0 : one.value) + (two == null ? 0 : two.value));
            BinNode oneLeft = one == null ? null : one.left;
            BinNode twoLeft = two == null ? null : two.left;
            BinNode oneRight = one == null ? null : one.right;
            BinNode twoRight = two == null ? null : two.right;
            if (oneLeft != null || twoLeft != null) {
                left.add(oneLeft);
                right.add(twoLeft);
            }
            if (oneRight != null || twoRight != null) {
                left.add(oneRight);
                right.add(twoRight);
            }
        }
    }

    private static BinNode randomTree(Random random, int size) {
        List<BinNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new BinNode(random.nextInt(20)));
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
