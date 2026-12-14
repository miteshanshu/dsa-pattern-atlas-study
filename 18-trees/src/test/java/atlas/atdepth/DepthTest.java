package atlas.atdepth;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DepthTest {

    private static DepthNode lesson() {
        return new DepthNode(1,
                new DepthNode(2, new DepthNode(4), new DepthNode(5)),
                new DepthNode(3, null, new DepthNode(6)));
    }

    @Test
    void theLessonIsThreeDeep() {
        Depth walk = new Depth();
        assertEquals(3, walk.byRecursion(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.deepest());
    }

    @Test
    void theQueueAgreesWithTheRecursion() {
        Depth walk = new Depth();
        assertEquals(3, walk.byQueue(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.queueMax());
        assertEquals(3, walk.levels());
    }

    @Test
    void anEmptyTreeIsZeroDeep() {
        Depth walk = new Depth();
        assertEquals(0, walk.byRecursion(null));
        assertEquals(0, walk.byQueue(null));
        assertEquals(0, walk.visits());
    }

    @Test
    void aSingleNodeIsOneDeep() {
        Depth walk = new Depth();
        assertEquals(1, walk.byRecursion(new DepthNode(7)));
        assertEquals(1, walk.byQueue(new DepthNode(7)));
    }

    @Test
    void aChainIsAsDeepAsItsNodes() {
        Depth walk = new Depth();
        DepthNode root = new DepthNode(1, new DepthNode(2, new DepthNode(3), null), null);
        assertEquals(3, walk.byRecursion(root));
        assertEquals(3, walk.byQueue(root));
        assertEquals(1, walk.queueMax());
    }

    @Test
    void theQueueMaxIsNotTheDepth() {
        Depth walk = new Depth();
        DepthNode full = new DepthNode(1, new DepthNode(2, new DepthNode(4), new DepthNode(5)),
                new DepthNode(3, new DepthNode(6), new DepthNode(7)));
        assertEquals(3, walk.byQueue(full));
        assertEquals(4, walk.queueMax());
    }

    @Test
    void theCountersResetBetweenWalks() {
        Depth walk = new Depth();
        walk.byRecursion(lesson());
        assertEquals(0, walk.byQueue(null));
        assertEquals(0, walk.visits());
        assertEquals(0, walk.levels());
        assertEquals(0, walk.deepest());
    }

    @Test
    void aLeftChainAndARightChainAgree() {
        Depth walk = new Depth();
        DepthNode left = new DepthNode(1, new DepthNode(2, new DepthNode(3), null), null);
        DepthNode right = new DepthNode(1, null, new DepthNode(2, null, new DepthNode(3)));
        assertEquals(walk.byRecursion(left), walk.byRecursion(right));
        assertEquals(walk.byQueue(left), walk.byQueue(right));
    }

    @Test
    void everyDepthAgreesWithTheArrayForm() {
        Random random = new Random(1820);
        Depth walk = new Depth();
        for (int round = 0; round < 150; round++) {
            DepthNode root = randomTree(random, random.nextInt(12) + 1);
            int expected = DepthOracle.depth(slotsOf(root));
            assertEquals(expected, walk.byRecursion(root), "by recursion " + round);
            assertEquals(expected, walk.byQueue(root), "by queue " + round);
        }
    }

    static DepthNode randomTree(Random random, int size) {
        List<DepthNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new DepthNode(random.nextInt(50)));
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

    static Integer[] slotsOf(DepthNode root) {
        List<DepthNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            DepthNode node = queue.get(at);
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
