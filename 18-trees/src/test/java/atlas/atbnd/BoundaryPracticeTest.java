package atlas.atbnd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BoundaryPracticeTest {

    private static BndNode tree(Integer[] slots) {
        return BndOracle.fromSlots(slots);
    }

    @Test
    void official199Examples() {
        assertEquals(List.of(1, 3, 4), Q199.rightSideView(tree(new Integer[] {1, 2, 3, null, 5, null, 4})));
        assertEquals(List.of(1, 3, 4, 5), Q199.rightSideView(tree(new Integer[] {1, 2, 3, 4, null, null, null, 5})));
        assertEquals(List.of(1, 3), Q199.rightSideView(tree(new Integer[] {1, null, 3})));
        assertTrue(Q199.rightSideView(tree(new Integer[] {})).isEmpty());
    }

    @Test
    void official199Edges() {
        assertTrue(Q199.rightSideView(null).isEmpty());
        assertEquals(List.of(1), Q199.rightSideView(new BndNode(1)));
        assertEquals(List.of(1, 2), Q199.rightSideView(tree(new Integer[] {1, 2})));
        assertEquals(List.of(1, 3, 6), Q199.rightSideView(BoundaryTest.lesson()));
    }

    @Test
    void official513Examples() {
        assertEquals(1, Q513.findBottomLeftValue(tree(new Integer[] {2, 1, 3})));
        assertEquals(7, Q513.findBottomLeftValue(tree(new Integer[] {1, 2, 3, 4, null, 5, 6, null, null, null, null, 7})));
    }

    @Test
    void official513Edges() {
        assertEquals(-1, Q513.findBottomLeftValue(null));
        assertEquals(5, Q513.findBottomLeftValue(new BndNode(5)));
        assertEquals(2, Q513.findBottomLeftValue(tree(new Integer[] {1, 2})), "the deeper row holds the answer");
        assertEquals(4, Q513.findBottomLeftValue(BoundaryTest.lesson()), "four is the leftmost of the deepest row");
    }

    @Test
    void q199AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1854);
        for (int round = 0; round < 200; round++) {
            BndNode root = BoundaryTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(BndOracle.rightView(BoundaryTest.slotsOf(root)), Q199.rightSideView(root), "round " + round);
        }
    }

    @Test
    void q513AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1855);
        for (int round = 0; round < 200; round++) {
            BndNode root = BoundaryTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(BndOracle.bottomLeft(BoundaryTest.slotsOf(root)), Q513.findBottomLeftValue(root), "round " + round);
        }
    }

    @Test
    void theTwoProblemsReadDifferentEdges() {
        assertEquals(List.of(1, 3, 6), Q199.rightSideView(BoundaryTest.lesson()));
        assertEquals(4, Q513.findBottomLeftValue(BoundaryTest.lesson()));
        assertEquals(List.of(1, 2, 4, 5, 6, 3), new Boundary().boundary(BoundaryTest.lesson()));
    }
}
