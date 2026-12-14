package atlas.attreeterm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class TreeShapeTest {

    private static TreeNode lesson() {
        return new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3, null, new TreeNode(6)));
    }

    @Test
    void theLessonReportsSixNodesThreeLeavesAndHeightTwo() {
        TreeShape shape = new TreeShape(lesson());
        shape.measure();
        assertEquals(1, shape.root().value);
        assertEquals(6, shape.nodes());
        assertEquals(3, shape.leaves());
        assertEquals(2, shape.height());
        assertEquals(6, shape.steps());
        assertEquals(8, shape.depthOf(1) + shape.depthOf(2) + shape.depthOf(3)
                + shape.depthOf(4) + shape.depthOf(5) + shape.depthOf(6));
    }

    @Test
    void aSingleNodeIsBothRootAndLeaf() {
        TreeShape shape = new TreeShape(new TreeNode(7));
        shape.measure();
        assertEquals(1, shape.nodes());
        assertEquals(1, shape.leaves());
        assertEquals(0, shape.height());
        assertEquals(0, shape.depthOf(7));
        assertEquals(0, shape.heightOf(7));
        assertEquals(-1, shape.parentOf(7));
        assertTrue(shape.childrenOf(7).isEmpty());
    }

    @Test
    void anEmptyTreeHasNoRootAndNoLeaves() {
        TreeShape shape = new TreeShape(null);
        shape.measure();
        assertEquals(0, shape.nodes());
        assertEquals(0, shape.leaves());
        assertEquals(-1, shape.height());
        assertEquals(0, shape.steps());
        assertTrue(shape.leavesInWalkOrder().isEmpty());
    }

    @Test
    void aChainOfFourHasHeightThree() {
        TreeNode chain = new TreeNode(1, new TreeNode(2, new TreeNode(3, new TreeNode(4), null), null), null);
        TreeShape shape = new TreeShape(chain);
        shape.measure();
        assertEquals(4, shape.nodes());
        assertEquals(1, shape.leaves());
        assertEquals(3, shape.height());
        assertEquals(3, shape.depthOf(4));
        assertEquals(0, shape.heightOf(4));
        assertEquals(3, shape.heightOf(1));
    }

    @Test
    void aLeafHasHeightZeroAndTheRootCarriesTheWholeHeight() {
        TreeShape shape = new TreeShape(lesson());
        shape.measure();
        assertEquals(0, shape.heightOf(4));
        assertEquals(0, shape.heightOf(5));
        assertEquals(0, shape.heightOf(6));
        assertEquals(1, shape.heightOf(2));
        assertEquals(1, shape.heightOf(3));
        assertEquals(2, shape.heightOf(1));
        assertEquals(shape.height(), shape.heightOf(shape.root().value));
    }

    @Test
    void aMissingValueIsRefused() {
        TreeShape shape = new TreeShape(lesson());
        assertThrows(IllegalArgumentException.class, () -> shape.depthOf(99));
        assertThrows(IllegalArgumentException.class, () -> shape.heightOf(99));
        assertThrows(IllegalArgumentException.class, () -> shape.parentOf(99));
        assertThrows(IllegalArgumentException.class, () -> shape.childrenOf(99));
    }

    @Test
    void aParentNamesItsChildrenAndALeafNamesNone() {
        TreeShape shape = new TreeShape(lesson());
        assertEquals(List.of(4, 5), shape.childrenOf(2));
        assertEquals(List.of(6), shape.childrenOf(3));
        assertEquals(List.of(4, 5, 6), shape.leavesInWalkOrder());
        assertEquals(2, shape.parentOf(4));
        assertEquals(2, shape.parentOf(5));
        assertEquals(3, shape.parentOf(6));
        assertEquals(1, shape.parentOf(2));
        assertEquals(1, shape.parentOf(3));
    }

    @Test
    void theWalkVisitsEveryNodeOnce() {
        TreeShape shape = new TreeShape(lesson());
        shape.measure();
        assertEquals(shape.nodes(), shape.steps());
        shape.measure();
        assertEquals(6, shape.steps());
    }

    @Test
    void theOracleAgreesOnThreeHundredRandomTrees() {
        Random random = new Random(1801);
        for (int round = 0; round < 300; round++) {
            int size = random.nextInt(12) + 1;
            int[] parent = new int[size];
            TreeNode[] nodes = new TreeNode[size];
            parent[0] = -1;
            nodes[0] = new TreeNode(1);
            for (int value = 2; value <= size; value++) {
                parent[value - 1] = -1;
                nodes[value - 1] = new TreeNode(value);
            }
            for (int value = 2; value <= size; value++) {
                int placed = 0;
                while (placed == 0) {
                    int above = random.nextInt(value - 1);
                    if (nodes[above].left == null && random.nextBoolean()) {
                        nodes[above].left = nodes[value - 1];
                        parent[value - 1] = above;
                        placed = 1;
                    } else if (nodes[above].right == null) {
                        nodes[above].right = nodes[value - 1];
                        parent[value - 1] = above;
                        placed = 1;
                    }
                }
            }
            TreeShape shape = new TreeShape(nodes[0]);
            shape.measure();
            assertEquals(TreeOracle.leaves(parent), shape.leaves(), "leaves of size " + size);
            assertEquals(TreeOracle.height(parent), shape.height(), "height of size " + size);
            int[] depths = TreeOracle.depths(parent);
            for (int value = 1; value <= size; value++) {
                assertEquals(depths[value - 1], shape.depthOf(value), "depth of " + value + " in size " + size);
            }
        }
    }
}
