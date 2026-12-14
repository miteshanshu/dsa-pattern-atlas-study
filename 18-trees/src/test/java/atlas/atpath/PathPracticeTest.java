package atlas.atpath;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PathPracticeTest {

    private static PathNode tree(Integer[] slots) {
        return PathOracle.fromSlots(slots);
    }

    @Test
    void official124Examples() {
        assertEquals(6, new Q124().maxPathSum(tree(new Integer[] {1, 2, 3})));
        assertEquals(42, new Q124().maxPathSum(tree(new Integer[] {-10, 9, 20, null, null, 15, 7})));
    }

    @Test
    void official124Edges() {
        assertEquals(-3, new Q124().maxPathSum(new PathNode(-3)));
        assertEquals(-1, new Q124().maxPathSum(tree(new Integer[] {-2, -1})));
        assertEquals(2, new Q124().maxPathSum(tree(new Integer[] {2, -1})));
    }

    @Test
    void official687Examples() {
        assertEquals(2, new Q687().longestUnivaluePath(tree(new Integer[] {5, 4, 5, 1, 1, null, 5})));
        assertEquals(2, new Q687().longestUnivaluePath(tree(new Integer[] {1, 4, 5, 4, 4, null, 5})));
    }

    @Test
    void official687Edges() {
        assertEquals(0, new Q687().longestUnivaluePath(null));
        assertEquals(0, new Q687().longestUnivaluePath(new PathNode(1)));
        assertEquals(2, new Q687().longestUnivaluePath(tree(new Integer[] {1, 1, 1})));
        assertEquals(0, new Q687().longestUnivaluePath(tree(new Integer[] {1, 2, 3})));
    }

    @Test
    void q124AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1829);
        for (int round = 0; round < 200; round++) {
            PathNode root = PathTest.randomTree(random, random.nextInt(12) + 1, 10);
            assertEquals(PathOracle.maxPathSum(PathTest.slotsOf(root)), new Q124().maxPathSum(root), "round " + round);
        }
    }

    @Test
    void q687AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1830);
        for (int round = 0; round < 200; round++) {
            PathNode root = PathTest.randomTree(random, random.nextInt(12) + 1, 2);
            assertEquals(PathOracle.univalue(PathTest.slotsOf(root)), new Q687().longestUnivaluePath(root), "round " + round);
        }
    }

    @Test
    void theTwoProblemsMeasureDifferentThings() {
        PathNode lesson = new PathNode(1,
                new PathNode(2, new PathNode(4), new PathNode(5)),
                new PathNode(3, null, new PathNode(6)));
        assertEquals(17, new Q124().maxPathSum(lesson));
        assertEquals(0, new Q687().longestUnivaluePath(lesson));
    }
}
