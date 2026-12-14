package atlas.atlca;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class LcaPracticeTest {

    private static LcaNode tree(Integer[] slots) {
        return LcaOracle.fromSlots(slots);
    }

    private static LcaNode search() {
        return tree(new Integer[] {6, 2, 8, 0, 4, 7, 9, null, null, 3, 5});
    }

    @Test
    void official235Examples() {
        assertEquals(6, Q235.lowestCommonAncestor(search(), 2, 8));
        assertEquals(2, Q235.lowestCommonAncestor(search(), 2, 4));
        assertEquals(2, Q235.lowestCommonAncestor(tree(new Integer[] {2, 1}), 2, 1));
    }

    @Test
    void official235Edges() {
        assertEquals(8, Q235.lowestCommonAncestor(search(), 7, 9));
        assertEquals(4, Q235.lowestCommonAncestor(search(), 3, 5));
        assertEquals(2, Q235.lowestCommonAncestor(search(), 0, 5));
        assertEquals(-1, Q235.lowestCommonAncestor(null, 1, 2));
    }

    @Test
    void official1123Examples() {
        assertEquals(2, Q1123.lcaDeepestLeaves(tree(new Integer[] {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4})));
        assertEquals(1, Q1123.lcaDeepestLeaves(tree(new Integer[] {1})));
        assertEquals(2, Q1123.lcaDeepestLeaves(tree(new Integer[] {0, 1, 3, null, 2})));
    }

    @Test
    void official1123Edges() {
        assertEquals(-1, Q1123.lcaDeepestLeaves(null));
        assertEquals(2, Q1123.lcaDeepestLeaves(tree(new Integer[] {1, 2})), "the deeper leaf is the answer");
        assertEquals(1, Q1123.lcaDeepestLeaves(tree(new Integer[] {1, 2, 3})), "two deepest leaves share the root");
    }

    @Test
    void q235AgreesWithTheArrayFormOnTwoHundredRandomSearchTrees() {
        Random random = new Random(1849);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(12) + 2;
            int[] values = new int[size];
            for (int at = 0; at < size; at++) {
                values[at] = at * 2 + 1;
            }
            for (int at = size - 1; at > 0; at--) {
                int other = random.nextInt(at + 1);
                int held = values[at];
                values[at] = values[other];
                values[other] = held;
            }
            LcaNode root = null;
            for (int value : values) {
                root = insert(root, value);
            }
            int first = values[random.nextInt(size)];
            int second = values[random.nextInt(size)];
            assertEquals(LcaOracle.lowest(LcaTest.slotsOf(root), first, second), Q235.lowestCommonAncestor(root, first, second), "round " + round);
        }
    }

    @Test
    void q1123AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1850);
        for (int round = 0; round < 200; round++) {
            LcaNode root = LcaTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(LcaOracle.deepestLeaves(LcaTest.slotsOf(root)), Q1123.lcaDeepestLeaves(root), "round " + round);
        }
    }

    @Test
    void theTwoProblemsReadDifferentTrees() {
        assertEquals(1, Q1123.lcaDeepestLeaves(LcaTest.lesson()), "the three deepest leaves share the root");
        assertEquals(2, Q235.lowestCommonAncestor(tree(new Integer[] {2, 1, 3}), 1, 3));
    }

    private static LcaNode insert(LcaNode node, int value) {
        if (node == null) {
            return new LcaNode(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else if (value > node.value) {
            node.right = insert(node.right, value);
        }
        return node;
    }
}
