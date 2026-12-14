package atlas.atmorris;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MorTest {

    static MorNode balanced(int height) {
        return build(1, (1 << height) - 1);
    }

    static MorNode build(int low, int high) {
        if (low > high) {
            return null;
        }
        int mid = (low + high) / 2;
        return new MorNode(mid, build(low, mid - 1), build(mid + 1, high));
    }

    static MorNode insert(MorNode node, int value) {
        if (node == null) {
            return new MorNode(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);
        }
        return node;
    }

    static int[] plainInorder(MorNode node) {
        List<Integer> values = new ArrayList<>();
        collect(node, values);
        int[] out = new int[values.size()];
        for (int at = 0; at < out.length; at++) {
            out[at] = values.get(at);
        }
        return out;
    }

    static void collect(MorNode node, List<Integer> values) {
        if (node == null) {
            return;
        }
        collect(node.left, values);
        values.add(node.value);
        collect(node.right, values);
    }

    @Test
    void theSevenNodeTreeReadsInOrder() {
        Morris walk = new Morris();
        int[] values = walk.inorder(balanced(4));
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, values);
        assertEquals(7, walk.threads());
        assertEquals(7, walk.unthreads());
        assertEquals(22, walk.steps());
    }

    @Test
    void theTreeIsUnchangedAfterTheWalk() {
        MorNode tree = balanced(3);
        String before = Morris.shape(tree);
        new Morris().inorder(tree);
        assertEquals(before, Morris.shape(tree));
    }

    @Test
    void aRightChainNeedsFewThreads() {
        Morris walk = new Morris();
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6, 7},
                walk.inorder(Morris.searchTree(new int[] {1, 2, 3, 4, 5, 6, 7})));
        assertEquals(0, walk.threads());
        assertEquals(7, walk.steps());
    }

    @Test
    void aLeftChainThreadsEveryLeftChild() {
        Morris walk = new Morris();
        assertArrayEquals(new int[] {1, 2, 3}, walk.inorder(Morris.fromSlots(new Integer[] {3, 2, null, 1, null})));
        assertEquals(2, walk.threads());
        assertEquals(5, walk.steps());
    }

    @Test
    void aSingleNodeIsReadWithNoThread() {
        Morris walk = new Morris();
        assertArrayEquals(new int[] {9}, walk.inorder(new MorNode(9)));
        assertEquals(0, walk.threads());
        assertEquals(1, walk.steps());
    }

    @Test
    void anEmptyTreeReadsNothing() {
        Morris walk = new Morris();
        assertEquals(0, walk.inorder(null).length);
        assertEquals(0, walk.steps());
        assertEquals(0, walk.threads());
    }

    @Test
    void theCountersResetBetweenWalks() {
        Morris walk = new Morris();
        walk.inorder(balanced(4));
        walk.inorder(new MorNode(1));
        assertEquals(0, walk.threads());
        assertEquals(1, walk.steps());
    }

    @Test
    void everyThreadIsGivenBack() {
        Morris walk = new Morris();
        walk.inorder(balanced(4));
        assertEquals(walk.threads(), walk.unthreads());
        walk.inorder(Morris.fromSlots(new Integer[] {3, 2, null, 1, null}));
        assertEquals(walk.threads(), walk.unthreads());
    }

    @Test
    void theWalkAgreesWithAPlainInorderOnRandomSearchTrees() {
        Random random = new Random(1827);
        for (int round = 0; round < 150; round++) {
            MorNode tree = null;
            int size = 1 + random.nextInt(14);
            for (int step = 0; step < size; step++) {
                tree = insert(tree, 1 + random.nextInt(30));
            }
            Morris walk = new Morris();
            assertArrayEquals(plainInorder(tree), walk.inorder(tree));
            assertEquals(walk.threads(), walk.unthreads());
        }
    }
}
