package atlas.atpath;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PathTest {

    private static PathNode lesson() {
        return new PathNode(1,
                new PathNode(2, new PathNode(4), new PathNode(5)),
                new PathNode(3, null, new PathNode(6)));
    }

    @Test
    void theLessonDiameterIsFour() {
        Height walk = new Height();
        assertEquals(4, walk.diameter(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(4, walk.best());
    }

    @Test
    void theLessonMaxSumIsSeventeen() {
        Height walk = new Height();
        assertEquals(17, walk.maxPathSum(lesson()));
        assertEquals(6, walk.visits());
    }

    @Test
    void anEmptyTreeHasNoPath() {
        Height walk = new Height();
        assertEquals(0, walk.diameter(null));
        assertEquals(Integer.MIN_VALUE, walk.maxPathSum(null), "there is no non-empty path");
    }

    @Test
    void aSingleNodeHasNoEdge() {
        Height walk = new Height();
        assertEquals(0, walk.diameter(new PathNode(7)));
        assertEquals(7, walk.maxPathSum(new PathNode(7)));
    }

    @Test
    void aChainIsAsLongAsItsEdges() {
        Height walk = new Height();
        PathNode chain = new PathNode(1, new PathNode(2, new PathNode(3, new PathNode(4), null), null), null);
        assertEquals(3, walk.diameter(chain));
        assertEquals(10, walk.maxPathSum(chain));
    }

    @Test
    void negativeValuesAreClampedOnTheWayUp() {
        Height walk = new Height();
        assertEquals(2, walk.maxPathSum(new PathNode(2, new PathNode(-1), null)));
        assertEquals(-1, walk.maxPathSum(new PathNode(-1, new PathNode(-2), null)));
    }

    @Test
    void theCountersResetBetweenWalks() {
        Height walk = new Height();
        walk.diameter(lesson());
        assertEquals(0, walk.diameter(null));
        assertEquals(0, walk.visits());
        assertEquals(0, walk.best());
    }

    @Test
    void everyDiameterAgreesWithTheArrayForm() {
        Random random = new Random(1827);
        Height walk = new Height();
        for (int round = 0; round < 150; round++) {
            PathNode root = randomTree(random, random.nextInt(12) + 1, 50);
            assertEquals(PathOracle.diameter(slotsOf(root)), walk.diameter(root), "diameter " + round);
        }
    }

    @Test
    void everyMaxSumAgreesWithTheArrayForm() {
        Random random = new Random(1828);
        Height walk = new Height();
        for (int round = 0; round < 150; round++) {
            PathNode root = randomTree(random, random.nextInt(12) + 1, 10);
            assertEquals(PathOracle.maxPathSum(slotsOf(root)), walk.maxPathSum(root), "sum " + round);
        }
    }

    static PathNode randomTree(Random random, int size, int bound) {
        List<PathNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new PathNode(random.nextInt(bound * 2 + 1) - bound));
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

    static Integer[] slotsOf(PathNode root) {
        List<PathNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            PathNode node = queue.get(at);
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
