package atlas.atbal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BalTest {

    private static BalNode lesson() {
        return new BalNode(1,
                new BalNode(2, new BalNode(4), new BalNode(5)),
                new BalNode(3, null, new BalNode(6)));
    }

    static BalNode lopsided() {
        return new BalNode(1, new BalNode(2, new BalNode(3, new BalNode(4), null), null), null);
    }

    @Test
    void theLessonIsBalanced() {
        BottomUp walk = new BottomUp();
        assertTrue(walk.balanced(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(0, walk.sentinelHits());
    }

    @Test
    void theLessonIsNotASearchTree() {
        BottomUp walk = new BottomUp();
        assertFalse(walk.searchTree(lesson()));
        assertEquals(6, walk.visits());
    }

    @Test
    void anEmptyTreeIsBoth() {
        BottomUp walk = new BottomUp();
        assertTrue(walk.balanced(null));
        assertTrue(walk.searchTree(null));
        assertEquals(0, walk.visits());
    }

    @Test
    void aSingleNodeIsBoth() {
        BottomUp walk = new BottomUp();
        assertTrue(walk.balanced(new BalNode(7)));
        assertTrue(walk.searchTree(new BalNode(7)));
    }

    @Test
    void aLopsidedTreeIsNotBalanced() {
        BottomUp walk = new BottomUp();
        assertFalse(walk.balanced(lopsided()));
        assertTrue(walk.sentinelHits() > 0, "the sentinel travels up");
    }

    @Test
    void aLeftChainIsASearchTreeButNotBalanced() {
        BottomUp walk = new BottomUp();
        BalNode chain = new BalNode(3, new BalNode(2, new BalNode(1), null), null);
        assertFalse(walk.balanced(chain));
        assertTrue(walk.searchTree(chain));
    }

    @Test
    void theCountersResetBetweenWalks() {
        BottomUp walk = new BottomUp();
        walk.balanced(lopsided());
        assertTrue(walk.balanced(null));
        assertEquals(0, walk.visits());
        assertEquals(0, walk.sentinelHits());
    }

    @Test
    void everyBalanceAgreesWithTheArrayForm() {
        Random random = new Random(1831);
        BottomUp walk = new BottomUp();
        for (int round = 0; round < 150; round++) {
            BalNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(BalOracle.balanced(slotsOf(root)), walk.balanced(root), "round " + round);
        }
    }

    @Test
    void everySearchTreeAgreesWithTheArrayForm() {
        Random random = new Random(1832);
        BottomUp walk = new BottomUp();
        for (int round = 0; round < 150; round++) {
            BalNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(BalOracle.searchTree(slotsOf(root)), walk.searchTree(root), "round " + round);
        }
    }

    static BalNode randomTreeUnique(Random random, int size) {
        List<BalNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new BalNode(value * 2));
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

    static BalNode randomTree(Random random, int size) {
        List<BalNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new BalNode(random.nextInt(40)));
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

    static Integer[] slotsOf(BalNode root) {
        List<BalNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            BalNode node = queue.get(at);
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
