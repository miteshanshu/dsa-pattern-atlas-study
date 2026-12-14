package atlas.atbal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BalPracticeTest {

    private static BalNode tree(Integer[] slots) {
        return BalOracle.fromSlots(slots);
    }

    private static final Integer[] BIG = {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4};

    @Test
    void official236Examples() {
        BalNode big = tree(BIG);
        assertEquals(3, Q236.lowestCommonAncestor(big, BalOracle.find(big, 5), BalOracle.find(big, 1)).value);
        assertEquals(5, Q236.lowestCommonAncestor(big, BalOracle.find(big, 5), BalOracle.find(big, 4)).value);
        BalNode two = tree(new Integer[] {1, 2});
        assertEquals(1, Q236.lowestCommonAncestor(two, BalOracle.find(two, 1), BalOracle.find(two, 2)).value);
    }

    @Test
    void official236Edges() {
        BalNode big = tree(BIG);
        assertEquals(5, Q236.lowestCommonAncestor(big, BalOracle.find(big, 5), BalOracle.find(big, 5)).value);
        BalNode one = tree(new Integer[] {1});
        assertEquals(1, Q236.lowestCommonAncestor(one, one, one).value);
    }

    @Test
    void official98Examples() {
        assertTrue(Q98.isValidBST(tree(new Integer[] {2, 1, 3})));
        assertFalse(Q98.isValidBST(tree(new Integer[] {5, 1, 4, null, null, 3, 6})));
    }

    @Test
    void official98Edges() {
        assertTrue(Q98.isValidBST(null));
        assertTrue(Q98.isValidBST(new BalNode(1)));
        assertFalse(Q98.isValidBST(tree(new Integer[] {2, 2, 2})), "equal values are not allowed");
        assertTrue(Q98.isValidBST(tree(new Integer[] {3, 2, null, 1})));
        assertFalse(Q98.isValidBST(tree(new Integer[] {5, 4, 6, null, null, 3, 7})), "a right subtree value below the root");
    }

    @Test
    void q236AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1833);
        for (int round = 0; round < 200; round++) {
            BalNode root = BalTest.randomTreeUnique(random, random.nextInt(12) + 1);
            Integer[] slots = BalTest.slotsOf(root);
            List<Integer> values = new ArrayList<>();
            for (Integer value : slots) {
                if (value != null) {
                    values.add(value);
                }
            }
            int first = values.get(random.nextInt(values.size()));
            int second = values.get(random.nextInt(values.size()));
            assertEquals(BalOracle.lca(slots, first, second),
                    Q236.lowestCommonAncestor(root, BalOracle.find(root, first), BalOracle.find(root, second)).value,
                    "round " + round);
        }
    }

    @Test
    void q98AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1834);
        for (int round = 0; round < 200; round++) {
            BalNode root = BalTest.randomTree(random, random.nextInt(12) + 1);
            assertEquals(BalOracle.searchTree(BalTest.slotsOf(root)), Q98.isValidBST(root), "round " + round);
        }
    }

    @Test
    void theAncestorIsANodeAndTheSearchTreeIsACheck() {
        BalNode big = tree(BIG);
        assertEquals(3, Q236.lowestCommonAncestor(big, BalOracle.find(big, 5), BalOracle.find(big, 1)).value);
        assertFalse(Q98.isValidBST(big), "the values are not in order");
    }
}
