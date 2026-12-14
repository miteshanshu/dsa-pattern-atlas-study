package atlas.atlevel;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LevelWalkTest {

    private static TreeNode randomTree(Random random, int nodes, int depth) {
        if (nodes <= 0 || depth > 5) {
            return null;
        }
        TreeNode root = new TreeNode(random.nextInt(41) - 20);
        int left = random.nextInt(nodes);
        root.setLeft(randomTree(random, left, depth + 1));
        root.setRight(randomTree(random, nodes - 1 - left, depth + 1));
        return root;
    }

    @Test
    void lessonRowsAndCounters() {
        LevelStats stats = new LevelStats();
        List<List<Integer>> rows = LevelWalk.levels(TreeNode.of(3, 9, 20, null, null, 15, 7), stats);
        assertEquals(List.of(List.of(3), List.of(9, 20), List.of(15, 7)), rows);
        assertEquals("enqueued 5 dequeued 5 levels 3 widest 2", stats.toString());
        assertEquals(5, stats.enqueued());
        assertEquals(3, stats.levels());
        assertEquals(2, stats.widest());
    }

    @Test
    void singleNodeIsOneRow() {
        LevelStats stats = new LevelStats();
        assertEquals(List.of(List.of(1)), LevelWalk.levels(TreeNode.of(1), stats));
        assertEquals("enqueued 1 dequeued 1 levels 1 widest 1", stats.toString());
    }

    @Test
    void emptyTreeHasNoRows() {
        LevelStats stats = new LevelStats();
        assertTrue(LevelWalk.levels(null, stats).isEmpty());
        assertEquals(0, stats.levels());
        assertEquals(0, stats.enqueued());
    }

    @Test
    void skewedTreeGrowsOneRowAtATime() {
        LevelStats stats = new LevelStats();
        List<List<Integer>> rows = LevelWalk.levels(TreeNode.of(1, 2, null, 3), stats);
        assertEquals(List.of(List.of(1), List.of(2), List.of(3)), rows);
        assertEquals(3, stats.levels());
        assertEquals(1, stats.widest());
    }

    @Test
    void randomTreesAgreeWithTheDepthOracle() {
        Random random = new Random(1614);
        for (int trial = 0; trial < 150; trial++) {
            TreeNode root = randomTree(random, random.nextInt(14), 0);
            List<List<Integer>> rows = LevelWalk.levels(root);
            assertEquals(LevelWalkOracle.levels(root), rows);
            assertEquals(rows.size(), root == null ? 0 : rows.size());
        }
    }

    @Test
    void everyValueAppearsOnceInItsOwnRow() {
        Random random = new Random(2026);
        for (int trial = 0; trial < 50; trial++) {
            TreeNode root = randomTree(random, 1 + random.nextInt(20), 0);
            List<List<Integer>> rows = LevelWalk.levels(root);
            List<Integer> flat = new ArrayList<>();
            for (List<Integer> row : rows) {
                assertTrue(!row.isEmpty());
                flat.addAll(row);
            }
            assertEquals(LevelWalkOracle.levels(root).stream().flatMap(List::stream).toList(), flat);
        }
    }

    @Test
    void theQueueRefusesANullNodeAndAnEmptyPoll() {
        NodeQueue queue = new NodeQueue();
        assertThrows(IllegalArgumentException.class, () -> queue.offer(null));
        assertThrows(IllegalStateException.class, () -> queue.poll());
        TreeNode node = new TreeNode(4);
        queue.offer(node);
        assertTrue(!queue.isEmpty());
        assertEquals(node, queue.poll());
        assertTrue(queue.isEmpty());
        assertEquals(1, queue.offers());
        assertEquals(1, queue.polls());
        assertEquals(1, queue.peak());
    }

    @Test
    void nullCountersAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> LevelWalk.levels(TreeNode.of(1), null));
    }
}
