package atlas.atmorris;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MorPracticeTest {

    static MorNode insert(MorNode node, int value) {
        if (node == null) {
            return new MorNode(value);
        }
        if (value < node.value) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);
        }
        return node;
    }

    static int[] plainInorder(MorNode node) {
        List<Integer> values = new ArrayList<>();
        collect(node, values);
        int[] out = new int[values.size()];
        for (int at = 0; at < out.length; at++) {
            out[at] = values.get(at);
        }
        return out;
    }

    static void collect(MorNode node, List<Integer> values) {
        if (node == null) {
            return;
        }
        collect(node.left, values);
        values.add(node.value);
        collect(node.right, values);
    }

    static int[] modesOf(int[] values) {
        List<Integer> modes = new ArrayList<>();
        int run = 0;
        int best = 0;
        for (int at = 0; at < values.length; at++) {
            if (at > 0 && values[at] == values[at - 1]) {
                run++;
            } else {
                run = 1;
            }
            if (run > best) {
                best = run;
                modes.clear();
            }
            if (run == best) {
                modes.add(values[at]);
            }
        }
        int[] out = new int[modes.size()];
        for (int at = 0; at < out.length; at++) {
            out[at] = modes.get(at);
        }
        return out;
    }

    @Test
    void problem501FirstExample() {
        assertArrayEquals(new int[] {2}, Q501.findMode(
                Morris.fromSlots(new Integer[] {1, null, 2, null, null, 2, null})));
    }

    @Test
    void problem501SecondExample() {
        assertArrayEquals(new int[] {0}, Q501.findMode(new MorNode(0)));
    }

    @Test
    void problem501ReportsEveryMode() {
        assertArrayEquals(new int[] {1, 2}, Q501.findMode(Morris.fromSlots(new Integer[] {1, null, 2})));
    }

    @Test
    void problem230FirstExample() {
        assertEquals(1, Q230.kthSmallest(Morris.fromSlots(new Integer[] {3, 1, 4, null, 2}), 1));
    }

    @Test
    void problem230SecondExample() {
        assertEquals(3, Q230.kthSmallest(Morris.fromSlots(new Integer[] {5, 3, 6, 2, 4, null, null, 1}), 3));
    }

    @Test
    void problem230OnASingleNode() {
        assertEquals(7, Q230.kthSmallest(new MorNode(7), 1));
    }

    @Test
    void bothProblemsAgreeWithAPlainReading() {
        Random random = new Random(1827);
        for (int round = 0; round < 200; round++) {
            MorNode tree = null;
            int size = 1 + random.nextInt(12);
            for (int step = 0; step < size; step++) {
                tree = insert(tree, 1 + random.nextInt(6));
            }
            int[] order = plainInorder(tree);
            assertArrayEquals(modesOf(order), Q501.findMode(tree));
            int k = 1 + random.nextInt(order.length);
            assertEquals(order[k - 1], Q230.kthSmallest(tree, k));
        }
    }
}
