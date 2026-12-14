package atlas.atin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class InorderTest {

    private static InNode lesson() {
        return new InNode(1,
                new InNode(2, new InNode(4), new InNode(5)),
                new InNode(3, null, new InNode(6)));
    }

    private static int count(InNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + count(node.left) + count(node.right);
    }

    private static int height(InNode node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }

    @Test
    void theLessonWalksLeftNodeRight() {
        Inorder walk = new Inorder();
        assertEquals(List.of(4, 2, 5, 1, 3, 6), walk.recursive(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.maxDepth());
    }

    @Test
    void theStackWalkAgreesWithTheRecursion() {
        Inorder walk = new Inorder();
        assertEquals(List.of(4, 2, 5, 1, 3, 6), walk.iterative(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(6, walk.pushes());
        assertEquals(3, walk.maxStack());
    }

    @Test
    void theThreadedWalkAgreesAndLeavesTheTreeAsItWas() {
        InNode root = lesson();
        Inorder walk = new Inorder();
        assertEquals(List.of(4, 2, 5, 1, 3, 6), walk.morris(root));
        assertEquals(2, walk.threadsMade());
        assertEquals(2, walk.threadsRemoved());
        assertEquals(6, count(root));
        assertEquals(2, height(root));
        assertNull(root.left.right.right);
    }

    @Test
    void anEmptyTreeWalksNothing() {
        Inorder walk = new Inorder();
        assertTrue(walk.recursive(null).isEmpty());
        assertTrue(walk.iterative(null).isEmpty());
        assertTrue(walk.morris(null).isEmpty());
        assertEquals(0, walk.visits());
    }

    @Test
    void aSingleNodeWalksItself() {
        Inorder walk = new Inorder();
        assertEquals(List.of(7), walk.recursive(new InNode(7)));
        assertEquals(List.of(7), walk.iterative(new InNode(7)));
        assertEquals(List.of(7), walk.morris(new InNode(7)));
        assertEquals(0, walk.threadsMade());
    }

    @Test
    void aLeftChainWalksFromTheBottomUp() {
        InNode chain = new InNode(1, new InNode(2, new InNode(3), null), null);
        Inorder walk = new Inorder();
        assertEquals(List.of(3, 2, 1), walk.recursive(chain));
        assertEquals(List.of(3, 2, 1), walk.iterative(chain));
        assertEquals(List.of(3, 2, 1), walk.morris(chain));
        assertEquals(2, walk.threadsMade());
    }

    @Test
    void theCountersResetBetweenWalks() {
        Inorder walk = new Inorder();
        walk.iterative(lesson());
        assertEquals(6, walk.pushes());
        walk.morris(new InNode(9));
        assertEquals(0, walk.threadsMade());
        assertEquals(1, walk.visits());
    }

    @Test
    void theThreadedWalkMakesOneThreadPerLeftEdge() {
        Inorder walk = new Inorder();
        walk.morris(lesson());
        assertTrue(walk.threadsMade() == walk.threadsRemoved());
        assertTrue(walk.threadsMade() <= walk.visits());
    }

    @Test
    void theOracleAgreesOnThreeHundredRandomTrees() {
        Random random = new Random(1804);
        Inorder walk = new Inorder();
        for (int round = 0; round < 300; round++) {
            int size = random.nextInt(12) + 1;
            List<InNode> nodes = new ArrayList<>();
            for (int value = 1; value <= size; value++) {
                nodes.add(new InNode(random.nextInt(50)));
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
            InNode root = nodes.get(0);
            List<Integer> expected = InOracle.inorder(slotsOf(root));
            assertEquals(expected, walk.recursive(root), "recursive size " + size);
            assertEquals(expected, walk.iterative(root), "iterative size " + size);
            assertEquals(expected, walk.morris(root), "morris size " + size);
            assertEquals(size, count(root), "threads left behind in size " + size);
        }
    }

    private static Integer[] slotsOf(InNode root) {
        List<InNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        int widest = -1;
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        for (int at = 0; at < queue.size(); at++) {
            InNode node = queue.get(at);
            int index = where.get(at);
            while (values.size() <= index) {
                values.add(null);
            }
            values.set(index, node.value);
            if (index > widest) {
                widest = index;
            }
            if (node.left != null) {
                queue.add(node.left);
                where.add(2 * index + 1);
            }
            if (node.right != null) {
                queue.add(node.right);
                where.add(2 * index + 2);
            }
        }
        Integer[] slots = new Integer[widest + 1];
        for (int index = 0; index < slots.length; index++) {
            slots[index] = index < values.size() ? values.get(index) : null;
        }
        return slots;
    }
}
