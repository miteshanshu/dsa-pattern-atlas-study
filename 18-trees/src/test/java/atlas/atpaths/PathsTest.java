package atlas.atpaths;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PathsTest {

    static PathsNode lesson() {
        return new PathsNode(1,
                new PathsNode(2, new PathsNode(4), new PathsNode(5)),
                new PathsNode(3, null, new PathsNode(6)));
    }

    @Test
    void theLessonHasThreePaths() {
        PathWalk walk = new PathWalk();
        assertEquals(3, walk.allPaths(lesson()).size());
        assertEquals(6, walk.visits());
        assertEquals(3, walk.leaves());
        assertEquals(3, walk.copies());
        assertEquals(3, walk.deepest());
    }

    @Test
    void theLessonPathsAreInLeftToRightOrder() {
        List<List<Integer>> paths = new PathWalk().allPaths(lesson());
        assertEquals(List.of(1, 2, 4), paths.get(0));
        assertEquals(List.of(1, 2, 5), paths.get(1));
        assertEquals(List.of(1, 3, 6), paths.get(2));
    }

    @Test
    void theLessonDirectionsAreRightAndLeftRight() {
        PathWalk walk = new PathWalk();
        assertEquals("RR", walk.pathTo(lesson(), 6));
        assertEquals("LR", walk.pathTo(lesson(), 5));
        assertEquals("", walk.pathTo(lesson(), 1), "the root is reached by no steps");
    }

    @Test
    void anEmptyTreeHasNoPaths() {
        PathWalk walk = new PathWalk();
        assertTrue(walk.allPaths(null).isEmpty());
        assertEquals("", walk.pathTo(null, 3));
        assertEquals(0, walk.visits());
        assertEquals(0, walk.leaves());
        assertEquals(0, walk.deepest());
    }

    @Test
    void aSingleNodeIsOnePath() {
        PathWalk walk = new PathWalk();
        assertEquals(List.of(List.of(7)), walk.allPaths(new PathsNode(7)));
        assertEquals(1, walk.deepest());
        assertEquals(1, walk.copies());
        assertEquals("", walk.pathTo(new PathsNode(7), 7));
    }

    @Test
    void aChainGivesOnePath() {
        PathWalk walk = new PathWalk();
        PathsNode chain = new PathsNode(1, new PathsNode(2, new PathsNode(3), null), null);
        assertEquals(List.of(List.of(1, 2, 3)), walk.allPaths(chain));
        assertEquals(3, walk.visits());
        assertEquals(1, walk.leaves());
        assertEquals(3, walk.deepest());
    }

    @Test
    void theBufferIsGivenBackAndTheCountersReset() {
        PathWalk walk = new PathWalk();
        assertEquals("", walk.pathTo(lesson(), 99));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.allPaths(lesson()).size());
        assertEquals(6, walk.visits());
        assertEquals(List.of(List.of(1, 2, 4), List.of(1, 2, 5), List.of(1, 3, 6)), walk.allPaths(lesson()));
    }

    @Test
    void everyPathListAgreesWithTheArrayForm() {
        Random random = new Random(1843);
        PathWalk walk = new PathWalk();
        for (int round = 0; round < 150; round++) {
            PathsNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(PathsOracle.allPaths(slotsOf(root)), walk.allPaths(root), "round " + round);
        }
    }

    @Test
    void everyDirectionAgreesWithTheArrayForm() {
        Random random = new Random(1844);
        PathWalk walk = new PathWalk();
        for (int round = 0; round < 150; round++) {
            int size = random.nextInt(12) + 1;
            PathsNode root = randomTree(random, size);
            int value = random.nextInt(size) + 1;
            assertEquals(PathsOracle.pathTo(slotsOf(root), value), walk.pathTo(root, value), "round " + round);
        }
    }

    static PathsNode randomTree(Random random, int size) {
        List<PathsNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new PathsNode(value));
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

    static Integer[] slotsOf(PathsNode root) {
        List<PathsNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        int at = 0;
        while (at < queue.size()) {
            PathsNode node = queue.get(at);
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
