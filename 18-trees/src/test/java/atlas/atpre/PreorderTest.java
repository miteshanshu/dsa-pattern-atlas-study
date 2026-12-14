package atlas.atpre;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PreorderTest {

    private static PreNode lesson() {
        return new PreNode(1,
                new PreNode(2, new PreNode(4), new PreNode(5)),
                new PreNode(3, null, new PreNode(6)));
    }

    @Test
    void theLessonWalksNodeLeftRight() {
        Preorder walk = new Preorder();
        assertEquals(List.of(1, 2, 4, 5, 3, 6), walk.recursive(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(3, walk.maxDepth());
    }

    @Test
    void theStackWalkAgreesWithTheRecursion() {
        Preorder walk = new Preorder();
        assertEquals(List.of(1, 2, 4, 5, 3, 6), walk.iterative(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(6, walk.pushes());
        assertEquals(3, walk.maxStack());
    }

    @Test
    void anEmptyTreeWalksNothing() {
        Preorder walk = new Preorder();
        assertTrue(walk.recursive(null).isEmpty());
        assertEquals(0, walk.visits());
        assertTrue(walk.iterative(null).isEmpty());
        assertEquals(0, walk.pushes());
        assertEquals(0, walk.maxStack());
    }

    @Test
    void aSingleNodeWalksItself() {
        Preorder walk = new Preorder();
        assertEquals(List.of(7), walk.recursive(new PreNode(7)));
        assertEquals(1, walk.maxDepth());
        assertEquals(List.of(7), walk.iterative(new PreNode(7)));
        assertEquals(1, walk.maxStack());
    }

    @Test
    void aChainWalksDownOneSide() {
        PreNode chain = new PreNode(1, new PreNode(2, new PreNode(3), null), null);
        Preorder walk = new Preorder();
        assertEquals(List.of(1, 2, 3), walk.recursive(chain));
        assertEquals(3, walk.maxDepth());
        assertEquals(List.of(1, 2, 3), walk.iterative(chain));
    }

    @Test
    void aRightHeavyTreeKeepsTheOrder() {
        PreNode chain = new PreNode(1, null, new PreNode(2, null, new PreNode(3)));
        Preorder walk = new Preorder();
        assertEquals(List.of(1, 2, 3), walk.recursive(chain));
        assertEquals(List.of(1, 2, 3), walk.iterative(chain));
    }

    @Test
    void theCountersAreResetBetweenWalks() {
        Preorder walk = new Preorder();
        walk.recursive(lesson());
        assertEquals(6, walk.visits());
        walk.iterative(new PreNode(9));
        assertEquals(1, walk.visits());
        assertEquals(1, walk.pushes());
    }

    @Test
    void theStackNeverHoldsMoreNodesThanWerePushed() {
        Preorder walk = new Preorder();
        walk.iterative(lesson());
        assertTrue(walk.maxStack() <= walk.pushes());
        assertTrue(walk.maxStack() <= walk.visits());
    }

    @Test
    void theOracleAgreesOnThreeHundredRandomTrees() {
        Random random = new Random(1803);
        Preorder walk = new Preorder();
        for (int round = 0; round < 300; round++) {
            int size = random.nextInt(12) + 1;
            List<PreNode> nodes = new ArrayList<>();
            for (int value = 1; value <= size; value++) {
                nodes.add(new PreNode(random.nextInt(50)));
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
            PreNode root = nodes.get(0);
            List<Integer> expected = PreOracle.preorder(PreOracle.slots(root));
            assertEquals(expected, walk.recursive(root), "recursive size " + size);
            assertEquals(expected, walk.iterative(root), "iterative size " + size);
        }
    }
}
