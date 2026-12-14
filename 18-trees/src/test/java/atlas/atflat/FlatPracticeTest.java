package atlas.atflat;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class FlatPracticeTest {

    static FlatNode bst(List<Integer> values) {
        FlatNode root = null;
        for (int value : values) {
            root = insert(root, value);
        }
        return root;
    }

    static FlatNode insert(FlatNode node, int value) {
        if (node == null) {
            return new FlatNode(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);
        }
        return node;
    }

    static int[] reverseInorderSums(FlatNode root) {
        List<Integer> values = new ArrayList<>();
        collect(root, values);
        int[] out = new int[values.size()];
        int running = 0;
        for (int at = 0; at < out.length; at++) {
            running += values.get(at);
            out[at] = running;
        }
        return out;
    }

    static void collect(FlatNode node, List<Integer> values) {
        if (node == null) {
            return;
        }
        collect(node.right, values);
        values.add(node.value);
        collect(node.left, values);
    }

    static int[] greaterInReverseInorder(FlatNode root) {
        List<Integer> values = new ArrayList<>();
        collect(root, values);
        int[] out = new int[values.size()];
        int at = 0;
        for (int value : values) {
            int sum = 0;
            for (int other : values) {
                if (other >= value) {
                    sum += other;
                }
            }
            out[at++] = sum;
        }
        return out;
    }

    @Test
    void problem897FirstExample() {
        FlatNode chain = Q897.increasingBST(Flatten.fromQueue(
                new Integer[] {5, 3, 6, 2, 4, null, 8, 1, null, null, null, 7, 9}));
        assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9}, Flatten.chain(chain));
    }

    @Test
    void problem897SecondExample() {
        FlatNode chain = Q897.increasingBST(Flatten.fromQueue(new Integer[] {5, 1, 7}));
        assertArrayEquals(new int[] {1, 5, 7}, Flatten.chain(chain));
    }

    @Test
    void problem897LeavesOneRightChainInOrder() {
        FlatNode chain = Q897.increasingBST(Flatten.fromQueue(
                new Integer[] {5, 3, 6, 2, 4, null, 8, 1, null, null, null, 7, 9}));
        assertTrue(Flatten.isChain(chain));
        int[] values = Flatten.chain(chain);
        for (int at = 1; at < values.length; at++) {
            assertTrue(values[at - 1] < values[at]);
        }
    }

    @Test
    void problem1038FirstExample() {
        FlatNode tree = Q1038.bstToGst(Flatten.fromQueue(
                new Integer[] {4, 1, 6, 0, 2, 5, 7, null, null, null, 3, null, null, null, 8}));
        assertArrayEquals(new Integer[] {30, 36, 21, 36, 35, 26, 15, null, null, null, 33, null, null, null, 8},
                Flatten.slots(tree));
    }

    @Test
    void problem1038SecondExample() {
        FlatNode tree = Q1038.bstToGst(Flatten.fromQueue(new Integer[] {0, null, 1}));
        assertArrayEquals(new Integer[] {1, null, 1}, Flatten.slots(tree));
    }

    @Test
    void problem1038AddsTheSuffixOfTheReverseInorder() {
        FlatNode tree = bst(List.of(1, 2, 3));
        int[] expected = reverseInorderSums(tree);
        int[] actual = greaterInReverseInorder(tree);
        assertArrayEquals(expected, actual);
        FlatNode changed = Q1038.bstToGst(tree);
        assertArrayEquals(new int[] {6, 5, 3}, new int[] {changed.value, changed.right.value, changed.right.right.value});
    }

    @Test
    void bothProblemsAgreeWithAPlainReadingOnRandomSearchTrees() {
        Random random = new Random(1824);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(12);
            List<Integer> values = new ArrayList<>();
            for (int value = 1; value <= size; value++) {
                values.add(value);
            }
            Collections.shuffle(values, random);
            FlatNode tree = bst(values);
            List<Integer> sorted = new ArrayList<>(values);
            Collections.sort(sorted);
            int[] wanted = new int[sorted.size()];
            for (int at = 0; at < wanted.length; at++) {
                wanted[at] = sorted.get(at);
            }
            assertArrayEquals(wanted, Flatten.chain(Q897.increasingBST(tree)));
            int[] sums = greaterInReverseInorder(tree);
            FlatNode changed = Q1038.bstToGst(tree);
            List<Integer> got = new ArrayList<>();
            collect(changed, got);
            int[] actual = new int[got.size()];
            for (int at = 0; at < actual.length; at++) {
                actual[at] = got.get(at);
            }
            assertArrayEquals(sums, actual);
        }
    }
}
