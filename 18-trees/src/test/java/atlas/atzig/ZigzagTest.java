package atlas.atzig;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ZigzagTest {

    private static ZigNode lesson() {
        return new ZigNode(1,
                new ZigNode(2, new ZigNode(4), new ZigNode(5)),
                new ZigNode(3, null, new ZigNode(6)));
    }

    @Test
    void theLessonAlternatesDirection() {
        Zigzag walk = new Zigzag();
        assertEquals(List.of(List.of(1), List.of(3, 2), List.of(4, 5, 6)), walk.byFlip(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.queueMax());
        assertEquals(1, walk.flips());
        assertEquals(3, walk.levels());
    }

    @Test
    void theDepthWalkAgreesWithTheFlipWalk() {
        Zigzag walk = new Zigzag();
        assertEquals(List.of(List.of(1), List.of(3, 2), List.of(4, 5, 6)), walk.byDepth(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(2, walk.maxDepth());
        assertEquals(2, walk.frontInserts());
        assertEquals(2, walk.flips());
    }

    @Test
    void anEmptyTreeHasNoLevel() {
        Zigzag walk = new Zigzag();
        assertTrue(walk.byFlip(null).isEmpty());
        assertTrue(walk.byDepth(null).isEmpty());
        assertEquals(0, walk.visits());
        assertEquals(0, walk.flips());
    }

    @Test
    void aSingleNodeIsOneLevel() {
        Zigzag walk = new Zigzag();
        assertEquals(List.of(List.of(7)), walk.byFlip(new ZigNode(7)));
        assertEquals(List.of(List.of(7)), walk.byDepth(new ZigNode(7)));
        assertEquals(0, walk.flips());
    }

    @Test
    void aChainNeverAlternates() {
        Zigzag walk = new Zigzag();
        ZigNode root = new ZigNode(1, new ZigNode(2, new ZigNode(3), null), null);
        assertEquals(List.of(List.of(1), List.of(2), List.of(3)), walk.byFlip(root));
        assertEquals(1, walk.flips(), "the odd level is still reversed, though one value cannot change order");
        assertEquals(List.of(List.of(1), List.of(2), List.of(3)), walk.byDepth(root));
        assertEquals(1, walk.frontInserts());
    }

    @Test
    void aFullLevelReadsBackwardsOnTheSecondLevel() {
        Zigzag walk = new Zigzag();
        ZigNode root = new ZigNode(1,
                new ZigNode(2, new ZigNode(4), new ZigNode(5)),
                new ZigNode(3, new ZigNode(6), new ZigNode(7)));
        assertEquals(List.of(List.of(1), List.of(3, 2), List.of(4, 5, 6, 7)), walk.byFlip(root));
        assertEquals(4, walk.queueMax());
        assertEquals(List.of(List.of(1), List.of(3, 2), List.of(4, 5, 6, 7)), walk.byDepth(root));
        assertEquals(2, walk.frontInserts());
    }

    @Test
    void theCountersResetBetweenWalks() {
        Zigzag walk = new Zigzag();
        walk.byFlip(lesson());
        assertEquals(0, walk.byFlip(null).size());
        assertEquals(0, walk.visits());
        assertEquals(0, walk.queueMax());
        assertEquals(0, walk.flips());
        assertEquals(0, walk.levels());
    }

    @Test
    void onlyTheOddLevelsAreReversed() {
        Zigzag walk = new Zigzag();
        List<List<Integer>> found = walk.byFlip(lesson());
        assertEquals(List.of(1), found.get(0));
        assertEquals(List.of(3, 2), found.get(1));
        assertEquals(List.of(4, 5, 6), found.get(2));
    }

    @Test
    void everyLevelAgreesWithTheArrayForm() {
        Random random = new Random(1817);
        Zigzag walk = new Zigzag();
        for (int round = 0; round < 150; round++) {
            ZigNode root = randomTree(random, random.nextInt(12) + 1);
            List<List<Integer>> expected = ZigOracle.zigzag(slotsOf(root));
            assertEquals(expected, walk.byFlip(root), "by flip " + round);
            assertEquals(expected, walk.byDepth(root), "by depth " + round);
        }
    }

    static ZigNode randomTree(Random random, int size) {
        List<ZigNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new ZigNode(random.nextInt(50)));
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

    static Integer[] slotsOf(ZigNode root) {
        List<ZigNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        int max = 0;
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            ZigNode node = queue.get(at);
            int index = where.get(at);
            at++;
            while (values.size() <= index) {
                values.add(null);
            }
            values.set(index, node.value);
            if (index > max) {
                max = index;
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
        return values.toArray(new Integer[0]);
    }
}
