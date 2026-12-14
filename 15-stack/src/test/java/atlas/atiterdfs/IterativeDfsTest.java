package atlas.atiterdfs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class IterativeDfsTest {
    private static TreeNode lesson() {
        return TreeNode.of(1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9);
    }

    private static TreeNode randomTree(Random random, int nodes) {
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

    @Test
    void theLessonPreorderVisitsRootThenLeftThenRight() {
        IterativeDfs dfs = new IterativeDfs();
        assertEquals(List.of(1, 2, 4, 5, 6, 7, 3, 8, 9), dfs.preorder(lesson()));
    }

    @Test
    void theLessonInorderVisitsTheLeftSubtreeFirst() {
        IterativeDfs dfs = new IterativeDfs();
        assertEquals(List.of(4, 2, 6, 5, 7, 1, 3, 9, 8), dfs.inorder(lesson()));
    }

    @Test
    void theLessonPostorderVisitsTheChildrenBeforeTheParent() {
        IterativeDfs dfs = new IterativeDfs();
        assertEquals(List.of(4, 6, 7, 5, 2, 9, 8, 3, 1), dfs.postorder(lesson()));
    }

    @Test
    void theLessonCountsEveryPushAndPopOnce() {
        IterativeDfs dfs = new IterativeDfs();
        dfs.preorder(lesson());
        DfsStats stats = dfs.stats();
        assertEquals(9, stats.visits());
        assertEquals(9, stats.pushes());
        assertEquals(9, stats.pops());
        assertEquals(3, stats.depth());
        assertEquals(9, stats.size());
    }

    @Test
    void anEmptyTreeGivesEmptyWalksAndZeroDepth() {
        IterativeDfs dfs = new IterativeDfs();
        assertTrue(dfs.preorder(null).isEmpty());
        assertTrue(dfs.inorder(null).isEmpty());
        assertTrue(dfs.postorder(null).isEmpty());
        assertTrue(dfs.preorderNary(null).isEmpty());
        assertEquals(0, dfs.maxDepth(null));
        assertEquals(0, dfs.stats().visits());
    }

    @Test
    void aSingleNodeIsItsOwnThreeOrders() {
        IterativeDfs dfs = new IterativeDfs();
        TreeNode only = new TreeNode(7);
        assertEquals(List.of(7), dfs.preorder(only));
        assertEquals(List.of(7), dfs.inorder(only));
        assertEquals(List.of(7), dfs.postorder(only));
        assertEquals(1, dfs.maxDepth(only));
    }

    @Test
    void theThreeOrdersAgreeWithTheRecursiveWalksOnRandomTrees() {
        Random random = new Random(1525);
        IterativeDfs dfs = new IterativeDfs();
        for (int round = 0; round < 60; round++) {
            TreeNode root = randomTree(random, 1 + random.nextInt(40));
            assertEquals(DfsOracle.preorder(root), dfs.preorder(root));
            assertEquals(DfsOracle.inorder(root), dfs.inorder(root));
            assertEquals(DfsOracle.postorder(root), dfs.postorder(root));
            assertEquals(DfsOracle.maxDepth(root), dfs.maxDepth(root));
        }
    }

    @Test
    void everyWalkVisitsEveryNodeExactlyOnce() {
        Random random = new Random(20251225);
        IterativeDfs dfs = new IterativeDfs();
        for (int round = 0; round < 40; round++) {
            TreeNode root = randomTree(random, 1 + random.nextInt(30));
            int size = TreeNode.size(root);
            dfs.reset();
            assertEquals(size, dfs.preorder(root).size());
            assertEquals(size, dfs.stats().visits());
            dfs.reset();
            assertEquals(size, dfs.inorder(root).size());
            assertEquals(size, dfs.stats().visits());
            dfs.reset();
            assertEquals(size, dfs.postorder(root).size());
            assertEquals(size, dfs.stats().visits());
        }
    }

    @Test
    void aDeepChainWalksWithoutTheCallStack() {
        TreeNode root = new TreeNode(1);
        TreeNode walk = root;
        for (int value = 2; value <= 100; value++) {
            walk.right = new TreeNode(value);
            walk = walk.right;
        }
        IterativeDfs dfs = new IterativeDfs();
        assertEquals(100, dfs.maxDepth(root));
        assertEquals(100, dfs.preorder(root).size());
        assertEquals(100, dfs.postorder(root).size());
    }

    @Test
    void theNaryPreorderAgreesWithTheRecursiveWalk() {
        IterativeDfs dfs = new IterativeDfs();
        assertEquals(List.of(1, 3, 5, 6, 2, 4), dfs.preorderNary(NaryNode.of(1, null, 3, 2, 4, null, 5, 6)));
        assertEquals(List.of(1, 2, 3, 6, 7, 11, 14, 4, 8, 12, 5, 9, 13, 10),
                dfs.preorderNary(NaryNode.of(1, null, 2, 3, 4, 5, null, null, 6, 7, null, 8, null, 9, 10,
                        null, null, 11, null, 12, null, 13, null, null, 14)));
    }

    @Test
    void theGraphWalkReachesEveryNodeTheRecursionReaches() {
        List<List<Integer>> adjacency = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            adjacency.add(new ArrayList<>());
        }
        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 3}, {3, 4}, {5, 6}};
        for (int[] edge : edges) {
            adjacency.get(edge[0]).add(edge[1]);
            adjacency.get(edge[1]).add(edge[0]);
        }
        IterativeDfs dfs = new IterativeDfs();
        List<Integer> order = dfs.walkGraph(0, adjacency);
        assertEquals(5, order.size());
        assertEquals(DfsOracle.reachable(0, adjacency), new java.util.LinkedHashSet<>(order));
        assertTrue(!order.contains(5) && !order.contains(7));
        assertEquals(order.size(), dfs.stats().visits());
    }

    @Test
    void resettingClearsEveryCount() {
        IterativeDfs dfs = new IterativeDfs();
        dfs.postorder(lesson());
        dfs.reset();
        DfsStats stats = dfs.stats();
        assertEquals(0, stats.visits());
        assertEquals(0, stats.pushes());
        assertEquals(0, stats.pops());
        assertEquals(0, stats.depth());
    }
}
