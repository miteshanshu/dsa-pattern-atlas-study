package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The two practice problems of the row, their edges, and a cross-check on random trees. */
class DeletePracticeTest {

    private static final Integer[] SMALL = new Integer[] {5, 3, 6, 2, 4, null, 7};

    @Test
    void deleteReplacesWithTheSuccessor() {
        assertArrayEquals(new Integer[] {5, 4, 6, 2, null, null, 7},
                BstNode.toQueue(Q450.deleteNode(BstNode.fromQueue(SMALL), 3)));
    }

    @Test
    void deleteOfAMissingKeyChangesNothing() {
        assertArrayEquals(SMALL, BstNode.toQueue(Q450.deleteNode(BstNode.fromQueue(SMALL), 0)));
        assertArrayEquals(new Integer[] {}, BstNode.toQueue(Q450.deleteNode(null, 0)));
    }

    @Test
    void deleteOfALeafAndOfTheRoot() {
        assertArrayEquals(new Integer[] {5, 3, 6, null, 4, null, 7},
                BstNode.toQueue(Q450.deleteNode(BstNode.fromQueue(SMALL), 2)));
        assertArrayEquals(new Integer[] {6, 3, 7, 2, 4},
                BstNode.toQueue(Q450.deleteNode(BstNode.fromQueue(SMALL), 5)));
    }

    @Test
    void descriptionsBuildTheDescribedTree() {
        assertArrayEquals(new Integer[] {50, 20, 80, 15, 17, 19},
                BstNode.toQueue(Q2196.createBinaryTree(new int[][] {{20, 15, 1}, {20, 17, 0}, {50, 20, 1}, {50, 80, 0}, {80, 19, 1}})));
        assertArrayEquals(new Integer[] {1, 2, null, null, 3, 4},
                BstNode.toQueue(Q2196.createBinaryTree(new int[][] {{1, 2, 1}, {2, 3, 0}, {3, 4, 1}})));
    }

    @Test
    void descriptionsGiveARootAndAChain() {
        assertArrayEquals(new Integer[] {1}, BstNode.toQueue(Q2196.createBinaryTree(new int[][] {{1, 2, 0}}).left == null
                ? new BstNode(1) : Q2196.createBinaryTree(new int[][] {{2, 1, 1}})));
        assertArrayEquals(new Integer[] {2, 1}, BstNode.toQueue(Q2196.createBinaryTree(new int[][] {{2, 1, 1}})));
        assertArrayEquals(new Integer[] {2, null, 1}, BstNode.toQueue(Q2196.createBinaryTree(new int[][] {{2, 1, 0}})));
    }

    @Test
    void descriptionsKeepEveryDescribedLink() {
        BstNode root = Q2196.createBinaryTree(new int[][] {{1, 2, 1}, {1, 3, 0}, {2, 4, 1}, {3, 5, 0}});
        assertEquals(1, root.value);
        assertEquals(2, root.left.value);
        assertEquals(3, root.right.value);
        assertEquals(4, root.left.left.value);
        assertEquals(5, root.right.right.value);
        assertEquals(5, BstEngine.wrapping(root).size());
    }

    @Test
    void deleteMatchesTheFilteredOrderOnRandomTrees() {
        Random random = new Random(1904);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(20);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(60);
            }
            BstEngine tree = BstEngine.of(values);
            int[] order = tree.inorder();
            int target = order[random.nextInt(order.length)];
            BstNode root = Q450.deleteNode(tree.root(), target);
            int[] expected = Arrays.stream(order).filter(v -> v != target).toArray();
            assertArrayEquals(expected, BstEngine.wrapping(root).inorder());
            assertTrue(BstEngine.wrapping(root).isValidBounded());
        }
    }
}
