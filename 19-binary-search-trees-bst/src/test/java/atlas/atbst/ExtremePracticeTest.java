package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The two practice problems of the row, their edges, and a cross-check on random arrays. */
class ExtremePracticeTest {

    @Test
    void secondMinimumOnTheOfficialExamples() {
        assertEquals(5, Q671.findSecondMinimumValue(BstNode.fromQueue(new Integer[] {2, 2, 5, null, null, 5, 7})));
        assertEquals(-1, Q671.findSecondMinimumValue(BstNode.fromQueue(new Integer[] {2, 2, 2})));
    }

    @Test
    void secondMinimumOnSmallTrees() {
        assertEquals(-1, Q671.findSecondMinimumValue(null));
        assertEquals(-1, Q671.findSecondMinimumValue(BstNode.fromQueue(new Integer[] {5})));
        assertEquals(3, Q671.findSecondMinimumValue(BstNode.fromQueue(new Integer[] {2, 2, 3})));
        assertEquals(4, Q671.findSecondMinimumValue(BstNode.fromQueue(new Integer[] {1, 1, 4, 1, 1, 4, 5})));
    }

    @Test
    void maximumTreeOnTheOfficialExamples() {
        assertArrayEquals(new Integer[] {6, 3, 5, null, 2, 0, null, null, 1},
                BstNode.toQueue(Q654.constructMaximumBinaryTree(new int[] {3, 2, 1, 6, 0, 5})));
        assertArrayEquals(new Integer[] {3, null, 2, null, 1},
                BstNode.toQueue(Q654.constructMaximumBinaryTree(new int[] {3, 2, 1})));
    }

    @Test
    void maximumTreeOnTheEdges() {
        assertArrayEquals(new Integer[] {}, BstNode.toQueue(Q654.constructMaximumBinaryTree(new int[] {})));
        assertArrayEquals(new Integer[] {5}, BstNode.toQueue(Q654.constructMaximumBinaryTree(new int[] {5})));
        assertArrayEquals(new Integer[] {5, 4, null, 3},
                BstNode.toQueue(Q654.constructMaximumBinaryTree(new int[] {3, 4, 5})));
    }

    @Test
    void maximumTreeKeepsEveryValueInItsOwnOrder() {
        int[] values = new int[] {3, 2, 1, 6, 0, 5};
        BstNode root = Q654.constructMaximumBinaryTree(values);
        assertArrayEquals(values, BstEngine.wrapping(root).inorder());
        assertEquals(6, BstEngine.wrapping(root).size());
        assertEquals(6, root.value);
    }

    @Test
    void maximumTreePutsTheMaximumAtEveryRoot() {
        Random random = new Random(1905);
        for (int round = 0; round < 100; round++) {
            int size = 1 + random.nextInt(15);
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = random.nextInt(50);
            }
            BstNode root = Q654.constructMaximumBinaryTree(values);
            int max = Arrays.stream(values).max().orElseThrow();
            assertEquals(max, root.value);
            assertEquals(size, BstEngine.wrapping(root).size());
            assertArrayEquals(values, BstEngine.wrapping(root).inorder());
        }
    }

    @Test
    void secondMinimumMatchesABruteForceOnSpecialTrees() {
        Random random = new Random(1905);
        for (int round = 0; round < 150; round++) {
            int rootValue = random.nextInt(10);
            BstNode root = special(rootValue, 1 + random.nextInt(3), random);
            int expected = -1;
            for (int value : BstEngine.wrapping(root).inorder()) {
                if (value > rootValue && (expected == -1 || value < expected)) {
                    expected = value;
                }
            }
            assertEquals(expected, Q671.findSecondMinimumValue(root));
        }
    }

    private static BstNode special(int value, int depth, Random random) {
        BstNode node = new BstNode(value);
        if (depth == 0) {
            return node;
        }
        if (random.nextBoolean()) {
            node.left = special(value + random.nextInt(4), depth - 1, random);
        }
        if (random.nextBoolean()) {
            node.right = special(value + random.nextInt(4), depth - 1, random);
        }
        return node;
    }
}
