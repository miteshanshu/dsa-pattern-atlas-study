package atlas.flatten;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class FlattenPracticeTest {
    private static Branch randomTree(Random random, int depth) {
        if (depth == 0 || random.nextInt(4) == 0) {
            return new Branch(random.nextInt(2));
        }
        return new Branch(random.nextInt(2), randomTree(random, depth - 1), randomTree(random, depth - 1));
    }

    private static int referenceSum(Branch node, int carried) {
        if (node == null) {
            return 0;
        }
        int next = (carried << 1) | node.value;
        if (node.left == null && node.right == null) {
            return next;
        }
        return referenceSum(node.left, next) + referenceSum(node.right, next);
    }

    private static void collectPaths(Branch node, int sum, List<Integer> out) {
        if (node == null) {
            return;
        }
        int next = sum + node.value;
        if (node.left == null && node.right == null) {
            out.add(next);
            return;
        }
        collectPaths(node.left, next, out);
        collectPaths(node.right, next, out);
    }

    @Test
    void sumOfRootToLeafFirstOfficialExample() {
        Branch root = new Branch(1, new Branch(0, new Branch(0), new Branch(1)), new Branch(1, new Branch(0), new Branch(1)));
        assertEquals(22, new RootToLeaf1022().sumRootToLeaf(root));
    }

    @Test
    void sumOfRootToLeafSingleZero() {
        assertEquals(0, new RootToLeaf1022().sumRootToLeaf(new Branch(0)));
    }

    @Test
    void sumOfRootToLeafAllOnes() {
        assertEquals(3, new RootToLeaf1022().sumRootToLeaf(new Branch(1, new Branch(1), null)));
    }

    @Test
    void sumOfRootToLeafAgreesWithAReference() {
        Random random = new Random(1022);
        for (int i = 0; i < 200; i++) {
            Branch root = randomTree(random, 4);
            assertEquals(referenceSum(root, 0), new RootToLeaf1022().sumRootToLeaf(root), "case " + i);
        }
    }

    @Test
    void pathSumFirstOfficialExample() {
        Branch root = new Branch(5, new Branch(4, new Branch(11, new Branch(7), new Branch(2)), null),
                new Branch(8, new Branch(13), new Branch(4, null, new Branch(1))));
        assertTrue(new PathSum112().hasPathSum(root, 22));
    }

    @Test
    void pathSumSecondOfficialExample() {
        assertFalse(new PathSum112().hasPathSum(new Branch(1, new Branch(2), new Branch(3)), 5));
    }

    @Test
    void pathSumEmptyTreeIsFalse() {
        assertFalse(new PathSum112().hasPathSum(null, 0));
    }

    @Test
    void pathSumAgreesWithTheCollectedPaths() {
        Random random = new Random(112);
        for (int i = 0; i < 200; i++) {
            Branch root = randomTree(random, 4);
            List<Integer> sums = new ArrayList<>();
            collectPaths(root, 0, sums);
            int target = random.nextInt(8);
            assertEquals(sums.contains(target), new PathSum112().hasPathSum(root, target), "case " + i);
        }
    }
}
