package atlas.atdp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DpTest {

    static DpNode lesson() {
        return new DpNode(3, new DpNode(2, null, new DpNode(3)), new DpNode(3, null, new DpNode(1)));
    }

    @Test
    void theLessonHaulIsSeven() {
        TreeDp walk = new TreeDp();
        assertEquals(7, walk.rob(lesson()));
        assertEquals(5, walk.visits());
        assertEquals(5, walk.states());
    }

    @Test
    void theLessonCoinsNeedTwoMoves() {
        TreeDp walk = new TreeDp();
        assertEquals(2, walk.coins(DpOracle.fromSlots(new Integer[] {3, 0, 0})));
        assertEquals(3, walk.visits());
    }

    @Test
    void anEmptyTreeAnswersZero() {
        TreeDp walk = new TreeDp();
        assertEquals(0, walk.rob(null));
        assertEquals(0, walk.coins(null));
        assertEquals(0, walk.visits());
    }

    @Test
    void aSingleHouseIsItsOwnValue() {
        TreeDp walk = new TreeDp();
        assertEquals(5, walk.rob(new DpNode(5)));
        assertEquals(0, walk.coins(new DpNode(1)));
    }

    @Test
    void aChainNeverTakesTwoInARow() {
        TreeDp walk = new TreeDp();
        DpNode chain = new DpNode(3, new DpNode(2, new DpNode(1), null), null);
        assertEquals(4, walk.rob(chain));
    }

    @Test
    void theCountersResetBetweenWalks() {
        TreeDp walk = new TreeDp();
        walk.rob(lesson());
        assertEquals(0, walk.rob(null));
        assertEquals(0, walk.visits());
        assertEquals(0, walk.states());
    }

    @Test
    void everyHaulAgreesWithTheArrayForm() {
        Random random = new Random(1835);
        TreeDp walk = new TreeDp();
        for (int round = 0; round < 150; round++) {
            DpNode root = randomTree(random, random.nextInt(12) + 1, 9);
            assertEquals(DpOracle.rob(slotsOf(root)), walk.rob(root), "round " + round);
        }
    }

    @Test
    void everyCoinCountAgreesWithTheArrayForm() {
        Random random = new Random(1836);
        TreeDp walk = new TreeDp();
        for (int round = 0; round < 150; round++) {
            DpNode root = randomTree(random, random.nextInt(12) + 1, 3);
            assertEquals(DpOracle.coins(slotsOf(root)), walk.coins(root), "round " + round);
        }
    }

    @Test
    void theTableIsNotTheAnswer() {
        TreeDp walk = new TreeDp();
        assertEquals(7, walk.rob(lesson()));
        assertEquals(5, walk.states(), "one table per node, not one number per node");
    }

    static DpNode randomTree(Random random, int size, int bound) {
        List<DpNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new DpNode(random.nextInt(bound + 1)));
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

    static Integer[] slotsOf(DpNode root) {
        List<DpNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            DpNode node = queue.get(at);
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
