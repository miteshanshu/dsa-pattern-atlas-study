package atlas.atmin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MinimumTest {

    private static MinNode lesson() {
        return new MinNode(1, new MinNode(2, new MinNode(4), new MinNode(5)), new MinNode(3));
    }

    static MinNode oneChild() {
        return new MinNode(1, new MinNode(2, new MinNode(4), new MinNode(5)), null);
    }

    static MinNode rightChain() {
        return new MinNode(2, null, new MinNode(3, null, new MinNode(4, null, new MinNode(5, null, new MinNode(6)))));
    }

    @Test
    void theLessonIsTwoDeepAtTheShortestLeaf() {
        Minimum walk = new Minimum();
        assertEquals(2, walk.byQueue(lesson()));
        assertEquals(3, walk.visits());
        assertEquals(2, walk.queueMax());
        assertEquals(2, walk.levels());
    }

    @Test
    void theRecursionAgreesWithTheQueue() {
        Minimum walk = new Minimum();
        assertEquals(2, walk.byRecursion(lesson()));
        assertEquals(5, walk.visits());
    }

    @Test
    void anEmptyTreeIsZeroDeep() {
        Minimum walk = new Minimum();
        assertEquals(0, walk.byQueue(null));
        assertEquals(0, walk.byRecursion(null));
        assertEquals(0, walk.visits());
    }

    @Test
    void aSingleNodeIsOneDeep() {
        Minimum walk = new Minimum();
        assertEquals(1, walk.byQueue(new MinNode(7)));
        assertEquals(1, walk.byRecursion(new MinNode(7)));
    }

    @Test
    void aSingleChildIsNotALeaf() {
        Minimum walk = new Minimum();
        assertEquals(3, walk.byQueue(oneChild()));
        assertEquals(3, walk.byRecursion(oneChild()));
    }

    @Test
    void theQueueStopsBeforeTheWholeTreeIsRead() {
        Minimum walk = new Minimum();
        walk.byQueue(lesson());
        assertTrue(walk.visits() < 5, "the queue reads three nodes of five");
        walk.byRecursion(lesson());
        assertEquals(5, walk.visits(), "the recursion reads every node");
    }

    @Test
    void aChainIsAsLongAsItsNodes() {
        Minimum walk = new Minimum();
        assertEquals(5, walk.byQueue(rightChain()));
        assertEquals(5, walk.byRecursion(rightChain()));
    }

    @Test
    void theCountersResetBetweenWalks() {
        Minimum walk = new Minimum();
        walk.byQueue(lesson());
        assertEquals(0, walk.byQueue(null));
        assertEquals(0, walk.visits());
        assertEquals(0, walk.levels());
    }

    @Test
    void everyMinimumAgreesWithTheArrayForm() {
        Random random = new Random(1824);
        Minimum walk = new Minimum();
        for (int round = 0; round < 150; round++) {
            MinNode root = randomTree(random, random.nextInt(12) + 1);
            int expected = MinOracle.minDepth(slotsOf(root));
            assertEquals(expected, walk.byQueue(root), "by queue " + round);
            assertEquals(expected, walk.byRecursion(root), "by recursion " + round);
        }
    }

    static MinNode randomTree(Random random, int size) {
        List<MinNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new MinNode(random.nextInt(50)));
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

    static Integer[] slotsOf(MinNode root) {
        List<MinNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            MinNode node = queue.get(at);
            int index = where.get(at);
            at++;
            while (values.size() <= index) {
                values.add(null);
            }
            values.set(index, node.value);
            if (node.left != null) {
                queue.add(node.left);
                where.add(2 * index + 1);
            }
            if (node.right != null) {
                queue.add(node.right);
                where.add(2 * index + 2);
            }
        }
        return values.toArray(new Integer[0]);
    }
}
