package atlas.atvrt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class VrtTest {

    static VrtNode lesson() {
        return new VrtNode(1,
                new VrtNode(2, new VrtNode(4), new VrtNode(5)),
                new VrtNode(3, null, new VrtNode(6)));
    }

    @Test
    void theLessonReadsFiveColumns() {
        Columns walk = new Columns();
        assertEquals(List.of(List.of(4), List.of(2), List.of(1, 5), List.of(3), List.of(6)), walk.vertical(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.levels());
        assertEquals(-2, walk.lowest());
        assertEquals(2, walk.highest());
    }

    @Test
    void anEmptyTreeHasNoColumns() {
        Columns walk = new Columns();
        assertTrue(walk.vertical(null).isEmpty());
        assertEquals(0, walk.visits());
        assertEquals(0, walk.levels());
    }

    @Test
    void aSingleNodeIsOneColumn() {
        Columns walk = new Columns();
        assertEquals(List.of(List.of(7)), walk.vertical(new VrtNode(7)));
        assertEquals(0, walk.lowest());
        assertEquals(0, walk.highest());
    }

    @Test
    void aChainLeansToTheLeft() {
        Columns walk = new Columns();
        assertEquals(List.of(List.of(3), List.of(2), List.of(1)),
                walk.vertical(new VrtNode(1, new VrtNode(2, new VrtNode(3), null), null)));
        assertEquals(-2, walk.lowest());
    }

    @Test
    void aFullLevelSharesTheRootColumn() {
        Columns walk = new Columns();
        assertEquals(List.of(List.of(2), List.of(1), List.of(3)),
                walk.vertical(new VrtNode(1, new VrtNode(2), new VrtNode(3))));
        assertEquals(2, walk.levels());
    }

    @Test
    void theCountersResetBetweenWalks() {
        Columns walk = new Columns();
        walk.vertical(lesson());
        assertEquals(6, walk.visits());
        walk.vertical(null);
        assertEquals(0, walk.visits());
        assertEquals(0, walk.lowest());
    }

    @Test
    void everyVerticalOrderAgreesWithTheArrayForm() {
        Random random = new Random(1856);
        Columns walk = new Columns();
        for (int round = 0; round < 150; round++) {
            VrtNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(VrtOracle.vertical(slotsOf(root)), walk.vertical(root), "round " + round);
        }
    }

    @Test
    void everyWidthAgreesWithTheArrayForm() {
        Random random = new Random(1857);
        for (int round = 0; round < 150; round++) {
            VrtNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(VrtOracle.width(slotsOf(root)), Q662.widthOfBinaryTree(root), "round " + round);
        }
    }

    @Test
    void everyCompletenessAgreesWithTheArrayForm() {
        Random random = new Random(1858);
        for (int round = 0; round < 150; round++) {
            VrtNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(VrtOracle.complete(slotsOf(root)), Q958.isCompleteTree(root), "round " + round);
        }
    }

    static VrtNode randomTree(Random random, int size) {
        List<VrtNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new VrtNode(value));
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

    static Integer[] slotsOf(VrtNode root) {
        List<VrtNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            VrtNode node = queue.get(at);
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
