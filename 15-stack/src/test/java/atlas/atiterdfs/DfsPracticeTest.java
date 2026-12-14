package atlas.atiterdfs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DfsPracticeTest {
    @Test
    void thePostorderFrom145AnswersItsOfficialExamples() {
        Q145 q = new Q145();
        assertEquals(List.of(3, 2, 1), q.postorderTraversal(TreeNode.of(1, null, 2, 3)));
        assertEquals(List.of(4, 6, 7, 5, 2, 9, 8, 3, 1),
                q.postorderTraversal(TreeNode.of(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9)));
        assertEquals(List.of(), q.postorderTraversal(TreeNode.of()));
        assertEquals(List.of(1), q.postorderTraversal(TreeNode.of(1)));
    }

    @Test
    void thePreorderFrom589AnswersItsOfficialExamples() {
        Q589 q = new Q589();
        assertEquals(List.of(1, 3, 5, 6, 2, 4), q.preorder(NaryNode.of(1, null, 3, 2, 4, null, 5, 6)));
        assertEquals(List.of(1, 2, 3, 6, 7, 11, 14, 4, 8, 12, 5, 9, 13, 10),
                q.preorder(NaryNode.of(1, null, 2, 3, 4, 5, null, null, 6, 7, null, 8, null, 9, 10,
                        null, null, 11, null, 12, null, 13, null, null, 14)));
        assertEquals(List.of(), q.preorder(null));
    }

    @Test
    void thePostorderFrom145AgreesWithTheRecursionOnRandomTrees() {
        Random random = new Random(145);
        Q145 q = new Q145();
        for (int round = 0; round < 60; round++) {
            TreeNode root = randomBinary(random, 1 + random.nextInt(40));
            assertEquals(DfsOracle.postorder(root), q.postorderTraversal(root));
        }
    }

    @Test
    void thePreorderFrom589AgreesWithTheRecursionOnRandomTrees() {
        Random random = new Random(589);
        Q589 q = new Q589();
        for (int round = 0; round < 60; round++) {
            NaryNode root = randomNary(random, 1 + random.nextInt(30));
            assertEquals(DfsOracle.preorderNary(root), q.preorder(root));
        }
    }

    private static TreeNode randomBinary(Random random, int nodes) {
        TreeNode root = new TreeNode(1);
        List<TreeNode> all = new ArrayList<>();
        all.add(root);
        for (int value = 2; value <= nodes; value++) {
            TreeNode parent = all.get(random.nextInt(all.size()));
            TreeNode child = new TreeNode(value);
            if (parent.left == null && (parent.right != null || random.nextBoolean())) {
                parent.left = child;
            } else if (parent.right == null) {
                parent.right = child;
            } else {
                parent.left = child;
            }
            all.add(child);
        }
        return root;
    }

    private static NaryNode randomNary(Random random, int nodes) {
        NaryNode root = new NaryNode(1);
        List<NaryNode> all = new ArrayList<>();
        all.add(root);
        for (int value = 2; value <= nodes; value++) {
            NaryNode parent = all.get(random.nextInt(all.size()));
            NaryNode child = new NaryNode(value);
            parent.children.add(child);
            all.add(child);
        }
        return root;
    }
}
