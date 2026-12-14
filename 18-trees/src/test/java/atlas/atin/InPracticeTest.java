package atlas.atin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class InPracticeTest {

    private static InNode tree(Integer[] levelOrder) {
        return InOracle.fromLevelOrder(levelOrder);
    }

    @Test
    void official94Examples() {
        assertEquals(List.of(1, 3, 2), Q94.inorderTraversal(tree(new Integer[] {1, null, 2, 3})));
        assertEquals(List.of(4, 2, 6, 5, 7, 1, 3, 9, 8), Q94.inorderTraversal(tree(
                new Integer[] {1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9})));
        assertTrue(Q94.inorderTraversal(tree(new Integer[] {})).isEmpty());
        assertEquals(List.of(1), Q94.inorderTraversal(tree(new Integer[] {1})));
    }

    @Test
    void official94Edges() {
        assertTrue(Q94.inorderTraversal(null).isEmpty());
        assertEquals(List.of(2, 3), Q94.inorderTraversal(tree(new Integer[] {2, null, 3})));
        assertEquals(List.of(2, 1, 3), Q94.inorderTraversal(tree(new Integer[] {1, 2, 3})));
    }

    @Test
    void official173Example() {
        Q173 iterator = new Q173(tree(new Integer[] {7, 3, 15, null, null, 9, 20}));
        assertTrue(iterator.hasNext());
        assertEquals(3, iterator.next());
        assertEquals(7, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(9, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(15, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(20, iterator.next());
        assertFalse(iterator.hasNext());
    }

    @Test
    void official173Edges() {
        Q173 empty = new Q173(null);
        assertFalse(empty.hasNext());
        assertThrows(IllegalStateException.class, empty::next);
        Q173 single = new Q173(new InNode(5));
        assertTrue(single.hasNext());
        assertEquals(5, single.next());
        assertFalse(single.hasNext());
        assertThrows(IllegalStateException.class, single::next);
    }

    @Test
    void q94AgreesWithTheOracleOnTwoHundredRandomTrees() {
        Random random = new Random(1809);
        for (int round = 0; round < 200; round++) {
            InNode root = randomTree(random, random.nextInt(12) + 1);
            assertEquals(InOracle.inorder(slotsOf(root)), Q94.inorderTraversal(root), "round " + round);
        }
    }

    @Test
    void q173AgreesWithAPlainWalkOnTwoHundredRandomTrees() {
        Random random = new Random(1810);
        for (int round = 0; round < 200; round++) {
            InNode root = randomTree(random, random.nextInt(12) + 1);
            List<Integer> expected = Q94.inorderTraversal(copy(root));
            List<Integer> taken = new ArrayList<>();
            Q173 iterator = new Q173(copy(root));
            while (iterator.hasNext()) {
                taken.add(iterator.next());
            }
            assertEquals(expected, taken, "round " + round);
        }
    }

    @Test
    void q173RefusesNextAfterTheEnd() {
        Q173 iterator = new Q173(tree(new Integer[] {1}));
        assertEquals(1, iterator.next());
        assertThrows(IllegalStateException.class, iterator::next);
    }

    private static InNode copy(InNode node) {
        if (node == null) {
            return null;
        }
        return new InNode(node.value, copy(node.left), copy(node.right));
    }

    private static Integer[] slotsOf(InNode root) {
        List<InNode> queue = new ArrayList<>();
        List<Integer> where = new ArrayList<>();
        List<Integer> values = new ArrayList<>();
        int widest = -1;
        if (root != null) {
            queue.add(root);
            where.add(0);
        }
        for (int at = 0; at < queue.size(); at++) {
            InNode node = queue.get(at);
            int index = where.get(at);
            while (values.size() <= index) {
                values.add(null);
            }
            values.set(index, node.value);
            if (index > widest) {
                widest = index;
            }
            if (node.left != null) {
                queue.add(node.left);
                where.add(2 * index + 1);
            }
            if (node.right != null) {
                queue.add(node.right);
                where.add(2 * index + 2);
            }
        }
        Integer[] slots = new Integer[widest + 1];
        for (int index = 0; index < slots.length; index++) {
            slots[index] = index < values.size() ? values.get(index) : null;
        }
        return slots;
    }

    private static InNode randomTree(Random random, int size) {
        List<InNode> nodes = new ArrayList<>();
        for (int value = 1; value <= size; value++) {
            nodes.add(new InNode(random.nextInt(20)));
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
}
