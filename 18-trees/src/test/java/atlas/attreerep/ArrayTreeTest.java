package atlas.attreerep;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ArrayTreeTest {

    @Test
    void theLessonArrayHoldsSevenSlotsAndSevenValues() {
        ArrayTree tree = new ArrayTree(new Integer[] {4, 2, 7, 1, 3, 6, 9});
        assertEquals(7, tree.slots());
        assertEquals(7, tree.size());
        assertEquals(List.of(4, 2, 7, 1, 3, 6, 9), tree.held());
    }

    @Test
    void theIndexRulesNameTheRelatives() {
        ArrayTree tree = new ArrayTree(new Integer[] {4, 2, 7, 1, 3, 6, 9});
        assertEquals(1, tree.leftOf(0));
        assertEquals(2, tree.rightOf(0));
        assertEquals(5, tree.leftOf(2));
        assertEquals(6, tree.rightOf(2));
        assertEquals(-1, tree.parentOf(0));
        assertEquals(0, tree.parentOf(1));
        assertEquals(2, tree.parentOf(6));
        assertEquals(1, tree.parentOf(3));
        assertEquals(2, tree.parentOf(5));
    }

    @Test
    void aGapKeepsItsSlot() {
        ArrayTree tree = new ArrayTree(new Integer[] {1, 2, null, 3});
        assertEquals(4, tree.slots());
        assertEquals(3, tree.size());
        assertEquals(List.of(1, 2, 3), tree.held());
        BinNode root = tree.toNodes();
        assertEquals(1, root.value);
        assertEquals(2, root.left.value);
        assertEquals(3, root.left.left.value);
        assertNull(root.right);
        assertNull(root.left.right);
    }

    @Test
    void anEmptyArrayHasNoNode() {
        ArrayTree tree = new ArrayTree(new Integer[0]);
        assertEquals(0, tree.slots());
        assertEquals(0, tree.size());
        assertNull(tree.toNodes());
        assertEquals(0, ArrayTree.fromNodes(null).slots());
    }

    @Test
    void theRoundTripKeepsEverySlot() {
        ArrayTree complete = new ArrayTree(new Integer[] {4, 2, 7, 1, 3, 6, 9});
        ArrayTree back = ArrayTree.fromNodes(complete.toNodes());
        assertEquals(complete.slots(), back.slots());
        assertEquals(complete.held(), back.held());
        ArrayTree sparse = new ArrayTree(new Integer[] {1, 2, null, 3});
        ArrayTree sparseBack = ArrayTree.fromNodes(sparse.toNodes());
        assertEquals(sparse.slots(), sparseBack.slots());
        assertEquals(sparse.held(), sparseBack.held());
    }

    @Test
    void thePointerFormKeepsTheShape() {
        BinNode root = new ArrayTree(new Integer[] {4, 2, 7, 1, 3, 6, 9}).toNodes();
        assertEquals(4, root.value);
        assertEquals(2, root.left.value);
        assertEquals(7, root.right.value);
        assertEquals(1, root.left.left.value);
        assertEquals(3, root.left.right.value);
        assertEquals(6, root.right.left.value);
        assertEquals(9, root.right.right.value);
    }

    @Test
    void anIndexOutsideTheArrayIsRefused() {
        ArrayTree tree = new ArrayTree(new Integer[] {4, 2, 7});
        assertThrows(IllegalArgumentException.class, () -> tree.leftOf(-1));
        assertThrows(IllegalArgumentException.class, () -> tree.rightOf(3));
        assertThrows(IllegalArgumentException.class, () -> tree.parentOf(9));
        assertThrows(IllegalArgumentException.class, () -> new ArrayTree(null));
    }

    @Test
    void bothFormsAgreeOnHeightAndNodes() {
        BinNode root = new ArrayTree(new Integer[] {4, 2, 7, 1, 3, 6, 9}).toNodes();
        assertEquals(2, RepOracle.height(root));
        assertEquals(7, RepOracle.nodes(root));
        assertEquals(2, RepOracle.height(new ArrayTree(new Integer[] {1, 2, null, 3}).toNodes()));
    }

    @Test
    void theRoundTripAgreesOnThreeHundredRandomTrees() {
        Random random = new Random(1802);
        for (int round = 0; round < 300; round++) {
            int size = random.nextInt(12) + 1;
            List<BinNode> nodes = new ArrayList<>();
            for (int value = 1; value <= size; value++) {
                nodes.add(new BinNode(random.nextInt(50)));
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
            BinNode root = nodes.get(0);
            ArrayTree array = ArrayTree.fromNodes(root);
            BinNode back = array.toNodes();
            assertEquals(RepOracle.levelOrder(root), RepOracle.levelOrder(back), "size " + size);
            assertEquals(RepOracle.height(root), RepOracle.height(back), "size " + size);
            assertTrue(array.size() == RepOracle.nodes(root));
        }
    }
}
