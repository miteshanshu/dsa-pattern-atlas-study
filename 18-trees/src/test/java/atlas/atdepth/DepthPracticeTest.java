package atlas.atdepth;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class DepthPracticeTest {

    private static DepthNode tree(Integer[] slots) {
        return DepthOracle.fromSlots(slots);
    }

    @Test
    void official104Examples() {
        assertEquals(3, Q104.maxDepth(tree(new Integer[] {3, 9, 20, null, null, 15, 7})));
        assertEquals(2, Q104.maxDepth(tree(new Integer[] {1, null, 2})));
        assertEquals(0, Q104.maxDepth(tree(new Integer[] {})));
    }

    @Test
    void official104Edges() {
        assertEquals(0, Q104.maxDepth(null));
        assertEquals(1, Q104.maxDepth(new DepthNode(5)));
        assertEquals(4, Q104.maxDepth(new DepthNode(1, new DepthNode(2, new DepthNode(3, new DepthNode(4), null), null), null)));
        assertEquals(3, Q104.maxDepth(tree(new Integer[] {1, 2, null, 3, null, 4})), "a slot under a gap is not reachable");
    }

    @Test
    void official543Examples() {
        assertEquals(3, new Q543().diameterOfBinaryTree(tree(new Integer[] {1, 2, 3, 4, 5})));
        assertEquals(1, new Q543().diameterOfBinaryTree(tree(new Integer[] {1, 2})));
    }

    @Test
    void official543Edges() {
        assertEquals(0, new Q543().diameterOfBinaryTree(null));
        assertEquals(0, new Q543().diameterOfBinaryTree(new DepthNode(1)));
        assertEquals(3, new Q543().diameterOfBinaryTree(new DepthNode(1, new DepthNode(2, new DepthNode(3, new DepthNode(4), null), null), null)));
        assertEquals(2, new Q543().diameterOfBinaryTree(tree(new Integer[] {1, 2, null, 3, null, 4})));
    }

    @Test
    void q104AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1821);
        for (int round = 0; round < 200; round++) {
            DepthNode root = DepthTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(DepthOracle.depth(DepthTest.slotsOf(root)), Q104.maxDepth(root), "round " + round);
        }
    }

    @Test
    void q543AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1822);
        for (int round = 0; round < 200; round++) {
            DepthNode root = DepthTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(DepthOracle.diameter(DepthTest.slotsOf(root)), new Q543().diameterOfBinaryTree(root), "round " + round);
        }
    }

    @Test
    void theDiameterCountsEdgesAndNotNodes() {
        DepthNode lesson = new DepthNode(1,
                new DepthNode(2, new DepthNode(4), new DepthNode(5)),
                new DepthNode(3, null, new DepthNode(6)));
        assertEquals(3, Q104.maxDepth(lesson));
        assertEquals(4, new Q543().diameterOfBinaryTree(lesson));
    }
}
