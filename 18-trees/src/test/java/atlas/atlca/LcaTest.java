package atlas.atlca;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LcaTest {

    static LcaNode lesson() {
        return new LcaNode(1,
                new LcaNode(2, new LcaNode(4), new LcaNode(5)),
                new LcaNode(3, null, new LcaNode(6)));
    }

    @Test
    void theLessonAnswersTwoForFourAndFive() {
        Lca walk = new Lca();
        assertEquals(2, walk.byRecursion(lesson(), 4, 5));
        assertEquals(6, walk.visits());
    }

    @Test
    void theLessonAnswersOneForFourAndSix() {
        Lca walk = new Lca();
        assertEquals(1, walk.byRecursion(lesson(), 4, 6));
        assertEquals(6, walk.visits());
    }

    @Test
    void theLessonParentMapAnswersTheSame() {
        Lca walk = new Lca();
        assertEquals(1, walk.byParentMap(lesson(), 4, 6));
        assertEquals(6, walk.visits());
        assertEquals(6, walk.mapped());
        assertEquals(6, walk.steps());
        assertEquals(2, walk.byParentMap(lesson(), 4, 5));
    }

    @Test
    void anEmptyTreeAnswersMinusOne() {
        Lca walk = new Lca();
        assertEquals(-1, walk.byRecursion(null, 1, 2));
        assertEquals(-1, walk.byParentMap(null, 1, 2));
        assertEquals(0, walk.visits());
    }

    @Test
    void aNodeIsItsOwnAncestor() {
        Lca walk = new Lca();
        assertEquals(7, walk.byRecursion(new LcaNode(7), 7, 7));
        assertEquals(2, walk.byRecursion(lesson(), 2, 4), "two is a descendant of itself");
    }

    @Test
    void aMissingValueIsReportedByTheParentMap() {
        Lca walk = new Lca();
        assertEquals(-1, walk.byParentMap(lesson(), 4, 99));
        assertEquals(4, walk.byRecursion(lesson(), 4, 99), "the recursion reports the one value it found");
        assertEquals(-1, LcaOracle.lowest(new Integer[] {1, 2, 3, 4, 5, null, 6}, 4, 99));
    }

    @Test
    void theCountersResetBetweenWalks() {
        Lca walk = new Lca();
        walk.byRecursion(lesson(), 4, 5);
        assertEquals(6, walk.visits());
        walk.byRecursion(null, 4, 5);
        assertEquals(0, walk.visits());
        walk.byParentMap(lesson(), 4, 5);
        assertEquals(6, walk.mapped());
    }

    @Test
    void everyRecursionAnswerAgreesWithTheArrayForm() {
        Random random = new Random(1847);
        Lca walk = new Lca();
        for (int round = 0; round < 150; round++) {
            int size = random.nextInt(12) + 1;
            LcaNode root = randomTree(random, size);
            int first = random.nextInt(size) + 1;
            int second = random.nextInt(size) + 1;
            assertEquals(LcaOracle.lowest(slotsOf(root), first, second), walk.byRecursion(root, first, second), "round " + round);
        }
    }

    @Test
    void everyParentMapAnswerAgreesWithTheArrayForm() {
        Random random = new Random(1848);
        Lca walk = new Lca();
        for (int round = 0; round < 150; round++) {
            int size = random.nextInt(12) + 1;
            LcaNode root = randomTree(random, size);
            int first = random.nextInt(size) + 1;
            int second = random.nextInt(size) + 1;
            assertEquals(LcaOracle.lowest(slotsOf(root), first, second), walk.byParentMap(root, first, second), "round " + round);
        }
    }

    static LcaNode randomTree(Random random, int size) {
        List<LcaNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new LcaNode(value));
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

    static Integer[] slotsOf(LcaNode root) {
        List<LcaNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            LcaNode node = queue.get(at);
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
