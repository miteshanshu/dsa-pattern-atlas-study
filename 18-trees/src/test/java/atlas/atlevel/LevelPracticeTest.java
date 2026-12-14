package atlas.atlevel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LevelPracticeTest {

    private static LevelNode tree(Integer[] levelOrder) {
        return LevelOracle.fromLevelOrder(levelOrder);
    }

    @Test
    void official102Examples() {
        assertEquals(List.of(List.of(3), List.of(9, 20), List.of(15, 7)),
                Q102.levelOrder(tree(new Integer[] {3, 9, 20, null, null, 15, 7})));
        assertEquals(List.of(List.of(1)), Q102.levelOrder(tree(new Integer[] {1})));
        assertTrue(Q102.levelOrder(tree(new Integer[] {})).isEmpty());
    }

    @Test
    void official102Edges() {
        assertTrue(Q102.levelOrder(null).isEmpty());
        assertEquals(List.of(List.of(2), List.of(3)), Q102.levelOrder(tree(new Integer[] {2, null, 3})));
        assertEquals(List.of(List.of(1), List.of(2, 3)), Q102.levelOrder(tree(new Integer[] {1, 2, 3})));
    }

    @Test
    void official637Examples() {
        assertEquals(List.of(3.0, 14.5, 11.0), Q637.averageOfLevels(tree(new Integer[] {3, 9, 20, null, null, 15, 7})));
        assertEquals(List.of(3.0, 14.5, 11.0), Q637.averageOfLevels(tree(new Integer[] {3, 9, 20, 15, 7})));
    }

    @Test
    void official637Edges() {
        assertTrue(Q637.averageOfLevels(null).isEmpty());
        assertEquals(List.of(5.0), Q637.averageOfLevels(new LevelNode(5)));
        assertEquals(List.of(1.0, 2.5), Q637.averageOfLevels(tree(new Integer[] {1, 2, 3})));
    }

    @Test
    void q102AgreesWithTheOracleOnTwoHundredRandomTrees() {
        Random random = new Random(1815);
        for (int round = 0; round < 200; round++) {
            LevelNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(LevelOracle.levels(slotsOf(root)), Q102.levelOrder(root), "round " + round);
        }
    }

    @Test
    void q637AveragesAgreeWithTheSumsOnTwoHundredRandomTrees() {
        Random random = new Random(1816);
        for (int round = 0; round < 200; round++) {
            LevelNode root = randomTree(random, random.nextInt(12) + 1);
            List<List<Integer>> levels = LevelOracle.levels(slotsOf(root));
            List<Double> expected = new ArrayList<>();
            for (List<Integer> level : levels) {
                long sum = 0;
                for (int value : level) {
                    sum += value;
                }
                expected.add((double) sum / level.size());
            }
            assertEquals(expected, Q637.averageOfLevels(root), "round " + round);
        }
    }

    @Test
    void q637KeepsTheLevelWidths() {
        assertEquals(3, Q637.averageOfLevels(tree(new Integer[] {3, 9, 20, null, null, 15, 7})).size());
        assertEquals(List.of(3.0), Q637.averageOfLevels(tree(new Integer[] {3, 9, 20, 15, 7})).subList(0, 1));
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

    private static LevelNode randomTree(Random random, int size) {
        List<LevelNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new LevelNode(random.nextInt(20)));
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
}
