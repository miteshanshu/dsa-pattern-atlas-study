package atlas.atbnd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BoundaryTest {

    static BndNode lesson() {
        return new BndNode(1,
                new BndNode(2, new BndNode(4), new BndNode(5)),
                new BndNode(3, null, new BndNode(6)));
    }

    @Test
    void theLessonBoundaryRunsAnticlockwise() {
        Boundary walk = new Boundary();
        assertEquals(List.of(1, 2, 4, 5, 6, 3), walk.boundary(lesson()));
        assertEquals(1, walk.lefts());
        assertEquals(3, walk.leaves());
        assertEquals(1, walk.rights());
    }

    @Test
    void anEmptyTreeHasNoBoundary() {
        Boundary walk = new Boundary();
        assertTrue(walk.boundary(null).isEmpty());
        assertEquals(0, walk.lefts());
        assertEquals(0, walk.leaves());
    }

    @Test
    void aSingleNodeIsItsOwnBoundary() {
        Boundary walk = new Boundary();
        assertEquals(List.of(7), walk.boundary(new BndNode(7)));
        assertEquals(0, walk.leaves(), "the root is not counted as a leaf of the boundary");
    }

    @Test
    void aChainOfTwoKeepsBothValues() {
        Boundary walk = new Boundary();
        assertEquals(List.of(1, 2), walk.boundary(new BndNode(1, new BndNode(2), null)));
        assertEquals(List.of(1, 2), walk.boundary(new BndNode(1, null, new BndNode(2))));
    }

    @Test
    void aFullLevelHasNoLeftOrRightEdge() {
        Boundary walk = new Boundary();
        assertEquals(List.of(1, 2, 3), walk.boundary(new BndNode(1, new BndNode(2), new BndNode(3))));
        assertEquals(0, walk.lefts());
        assertEquals(2, walk.leaves());
        assertEquals(0, walk.rights());
    }

    @Test
    void theCountersResetBetweenWalks() {
        Boundary walk = new Boundary();
        walk.boundary(lesson());
        assertEquals(3, walk.leaves());
        walk.boundary(null);
        assertEquals(0, walk.leaves());
    }

    @Test
    void everyBoundaryAgreesWithTheArrayForm() {
        Random random = new Random(1851);
        Boundary walk = new Boundary();
        for (int round = 0; round < 150; round++) {
            BndNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(BndOracle.boundary(slotsOf(root)), walk.boundary(root), "round " + round);
        }
    }

    @Test
    void everyRightViewAgreesWithTheArrayForm() {
        Random random = new Random(1852);
        for (int round = 0; round < 150; round++) {
            BndNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(BndOracle.rightView(slotsOf(root)), Q199.rightSideView(root), "round " + round);
        }
    }

    @Test
    void everyBottomLeftAgreesWithTheArrayForm() {
        Random random = new Random(1853);
        for (int round = 0; round < 150; round++) {
            BndNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(BndOracle.bottomLeft(slotsOf(root)), Q513.findBottomLeftValue(root), "round " + round);
        }
    }

    static BndNode randomTree(Random random, int size) {
        List<BndNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new BndNode(value));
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

    static Integer[] slotsOf(BndNode root) {
        List<BndNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            BndNode node = queue.get(at);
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
