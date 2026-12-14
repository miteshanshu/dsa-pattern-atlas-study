package atlas.attop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class TopTest {

    static TopNode lesson() {
        return new TopNode(1,
                new TopNode(2, new TopNode(4), new TopNode(5)),
                new TopNode(3, null, new TopNode(6)));
    }

    @Test
    void theLessonTopViewIsFiveWide() {
        Views walk = new Views();
        assertEquals(List.of(4, 2, 1, 3, 6), walk.top(lesson()));
        assertEquals(-2, walk.lowest());
        assertEquals(2, walk.highest());
        assertEquals(6, walk.visits());
    }

    @Test
    void theLessonBottomViewReplacesTheSharedDistance() {
        Views walk = new Views();
        assertEquals(List.of(4, 2, 5, 3, 6), walk.bottom(lesson()));
        assertEquals(6, walk.visits());
    }

    @Test
    void anEmptyTreeHasNoView() {
        Views walk = new Views();
        assertTrue(walk.top(null).isEmpty());
        assertTrue(walk.bottom(null).isEmpty());
        assertEquals(0, walk.visits());
    }

    @Test
    void aSingleNodeIsBothViews() {
        Views walk = new Views();
        assertEquals(List.of(7), walk.top(new TopNode(7)));
        assertEquals(List.of(7), walk.bottom(new TopNode(7)));
    }

    @Test
    void aChainGivesEveryDistanceOnce() {
        Views walk = new Views();
        TopNode chain = new TopNode(1, new TopNode(2, new TopNode(3), null), null);
        assertEquals(List.of(3, 2, 1), walk.top(chain));
        assertEquals(List.of(3, 2, 1), walk.bottom(chain));
        assertEquals(-2, walk.lowest());
    }

    @Test
    void theCountersResetBetweenWalks() {
        Views walk = new Views();
        walk.top(lesson());
        assertEquals(6, walk.visits());
        walk.top(null);
        assertEquals(0, walk.visits());
        assertEquals(0, walk.lowest());
    }

    @Test
    void everyTopViewAgreesWithTheArrayForm() {
        Random random = new Random(1861);
        Views walk = new Views();
        for (int round = 0; round < 150; round++) {
            TopNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(TopOracle.top(slotsOf(root)), walk.top(root), "round " + round);
        }
    }

    @Test
    void everyBottomViewAgreesWithTheArrayForm() {
        Random random = new Random(1862);
        Views walk = new Views();
        for (int round = 0; round < 150; round++) {
            TopNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(TopOracle.bottom(slotsOf(root)), walk.bottom(root), "round " + round);
        }
    }

    @Test
    void everyBestLevelAgreesWithTheArrayForm() {
        Random random = new Random(1863);
        for (int round = 0; round < 150; round++) {
            TopNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(TopOracle.bestLevel(slotsOf(root)), Q1161.maxLevelSum(root), "round " + round);
        }
    }

    static TopNode randomTree(Random random, int size) {
        List<TopNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new TopNode(value));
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

    static Integer[] slotsOf(TopNode root) {
        List<TopNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            TopNode node = queue.get(at);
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
