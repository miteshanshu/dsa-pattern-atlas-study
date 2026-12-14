package atlas.atlevel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LevelOrderTest {

    private static LevelNode lesson() {
        return new LevelNode(1,
                new LevelNode(2, new LevelNode(4), new LevelNode(5)),
                new LevelNode(3, null, new LevelNode(6)));
    }

    @Test
    void theLessonReadsThreeLevels() {
        LevelOrder walk = new LevelOrder();
        assertEquals(List.of(List.of(1), List.of(2, 3), List.of(4, 5, 6)), walk.bySize(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.queueMax());
        assertEquals(3, walk.levels());
    }

    @Test
    void theMarkerWalkAgreesWithTheSizeWalk() {
        LevelOrder walk = new LevelOrder();
        assertEquals(List.of(List.of(1), List.of(2, 3), List.of(4, 5, 6)), walk.byMarker(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.markers());
        assertEquals(4, walk.queueMax());
    }

    @Test
    void anEmptyTreeHasNoLevel() {
        LevelOrder walk = new LevelOrder();
        assertTrue(walk.bySize(null).isEmpty());
        assertTrue(walk.byMarker(null).isEmpty());
        assertEquals(0, walk.visits());
        assertEquals(0, walk.markers());
    }

    @Test
    void aSingleNodeIsOneLevel() {
        LevelOrder walk = new LevelOrder();
        assertEquals(List.of(List.of(7)), walk.bySize(new LevelNode(7)));
        assertEquals(List.of(List.of(7)), walk.byMarker(new LevelNode(7)));
        assertEquals(1, walk.levels());
    }

    @Test
    void aChainHasOneNodePerLevel() {
        LevelNode chain = new LevelNode(1, new LevelNode(2, new LevelNode(3), null), null);
        LevelOrder walk = new LevelOrder();
        assertEquals(List.of(List.of(1), List.of(2), List.of(3)), walk.bySize(chain));
        assertEquals(1, walk.queueMax());
        assertEquals(3, walk.levels());
    }

    @Test
    void aWideLevelFillsTheQueue() {
        LevelNode root = new LevelNode(1,
                new LevelNode(2, new LevelNode(4), new LevelNode(5)),
                new LevelNode(3, new LevelNode(6), new LevelNode(7)));
        LevelOrder walk = new LevelOrder();
        assertEquals(List.of(List.of(1), List.of(2, 3), List.of(4, 5, 6, 7)), walk.bySize(root));
        assertEquals(4, walk.queueMax());
    }

    @Test
    void theCountersResetBetweenWalks() {
        LevelOrder walk = new LevelOrder();
        walk.byMarker(lesson());
        assertEquals(3, walk.markers());
        walk.bySize(new LevelNode(9));
        assertEquals(0, walk.markers());
        assertEquals(1, walk.visits());
    }

    @Test
    void theLevelsAreInReadingOrder() {
        LevelNode root = new LevelNode(1, new LevelNode(2), new LevelNode(3));
        LevelOrder walk = new LevelOrder();
        List<List<Integer>> levels = walk.bySize(root);
        assertEquals(2, levels.size());
        assertEquals(List.of(1), levels.get(0));
        assertEquals(List.of(2, 3), levels.get(1));
    }

    @Test
    void theOracleAgreesOnThreeHundredRandomTrees() {
        Random random = new Random(1806);
        LevelOrder walk = new LevelOrder();
        for (int round = 0; round < 300; round++) {
            int size = random.nextInt(12) + 1;
            List<LevelNode> nodes = new ArrayList<>();
            for (int value = 1; value <= size; value++) {
                nodes.add(new LevelNode(random.nextInt(50)));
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
            LevelNode root = nodes.get(0);
            List<List<Integer>> expected = LevelOracle.levels(slotsOf(root));
            assertEquals(expected, walk.bySize(root), "by size " + size);
            assertEquals(expected, walk.byMarker(root), "by marker " + size);
        }
    }

    private static Integer[] slotsOf(LevelNode root) {
        List<LevelNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        int widest = -1;
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        for (int at = 0; at < queue.size(); at++) {
            LevelNode node = queue.get(at);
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
