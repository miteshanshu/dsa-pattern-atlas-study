package atlas.oddeven;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import org.junit.jupiter.api.Test;

class OddEvenPracticeTest {
    @Test
    void frontMiddleBackQueueFirstOfficialExample() {
        Q1670 queue = new Q1670();
        queue.pushFront(1);
        queue.pushBack(2);
        queue.pushMiddle(3);
        queue.pushMiddle(4);
        assertEquals("1 4 3 2", queue.contents());
        assertEquals(1, queue.popFront());
        assertEquals(3, queue.popMiddle());
        assertEquals(2, queue.popBack());
        assertEquals("4", queue.contents());
        assertEquals(4, queue.popFront());
        assertEquals(-1, queue.popMiddle());
        assertEquals(-1, queue.popFront());
        assertEquals(-1, queue.popBack());
    }

    @Test
    void frontMiddleBackQueueOnAnEmptyQueue() {
        Q1670 queue = new Q1670();
        assertEquals("empty", queue.contents());
        assertEquals(-1, queue.popFront());
        assertEquals(-1, queue.popMiddle());
        assertEquals(-1, queue.popBack());
    }

    @Test
    void frontMiddleBackQueuePushesInOrder() {
        Q1670 queue = new Q1670();
        queue.pushBack(1);
        queue.pushBack(2);
        queue.pushFront(0);
        assertEquals("0 1 2", queue.contents());
        queue.pushMiddle(9);
        assertEquals("0 9 1 2", queue.contents());
        assertEquals(9, queue.popMiddle());
        assertEquals("0 1 2", queue.contents());
    }

    @Test
    void frontMiddleBackQueueAgreesWithAList() {
        Random random = new Random(1670);
        for (int round = 0; round < 40; round++) {
            Q1670 queue = new Q1670();
            List<Integer> reference = new ArrayList<>();
            for (int step = 0; step < 30; step++) {
                int op = random.nextInt(6);
                int value = random.nextInt(100);
                if (op == 0) {
                    queue.pushFront(value);
                    reference.add(0, value);
                } else if (op == 1) {
                    queue.pushBack(value);
                    reference.add(value);
                } else if (op == 2) {
                    queue.pushMiddle(value);
                    reference.add(reference.size() / 2, value);
                } else if (op == 3) {
                    int got = queue.popFront();
                    int want = reference.isEmpty() ? -1 : reference.remove(0);
                    assertEquals(want, got, "popFront round " + round + " step " + step);
                } else if (op == 4) {
                    int got = queue.popMiddle();
                    int want = reference.isEmpty() ? -1 : reference.remove((reference.size() - 1) / 2);
                    assertEquals(want, got, "popMiddle round " + round + " step " + step);
                } else {
                    int got = queue.popBack();
                    int want = reference.isEmpty() ? -1 : reference.remove(reference.size() - 1);
                    assertEquals(want, got, "popBack round " + round + " step " + step);
                }
                assertEquals(reference.toString().replace("[", "").replace("]", "").replace(", ", " ").trim(),
                        queue.contents().equals("empty") ? "" : queue.contents(), "contents round " + round + " step " + step);
            }
        }
    }

    @Test
    void deleteNodesFirstOfficialExample() {
        TNode root = new TNode(1, new TNode(2, new TNode(4), new TNode(5)), new TNode(3, new TNode(6), new TNode(7)));
        assertEquals("[[1, 2, 4], [6], [7]]", Forest1110.readings(new Forest1110().delNodes(root, new int[] {3, 5})).toString());
    }

    @Test
    void deleteNodesSecondOfficialExample() {
        TNode root = new TNode(1, new TNode(2, null, new TNode(3)), new TNode(4));
        assertEquals("[[1, 2, 4]]", Forest1110.readings(new Forest1110().delNodes(root, new int[] {3})).toString());
    }

    @Test
    void deleteNodesCanRemoveTheRoot() {
        TNode root = new TNode(1, new TNode(2), new TNode(3));
        assertEquals("[[2], [3]]", Forest1110.readings(new Forest1110().delNodes(root, new int[] {1})).toString());
        assertEquals("[]", Forest1110.readings(new Forest1110().delNodes(null, new int[] {1})).toString());
    }

    @Test
    void deleteNodesAgreesWithACollectedReference() {
        Random random = new Random(1110);
        for (int round = 0; round < 60; round++) {
            int size = 1 + random.nextInt(9);
            TNode[] nodes = new TNode[size];
            for (int i = 0; i < size; i++) {
                nodes[i] = new TNode(i);
            }
            for (int i = 1; i < size; i++) {
                TNode parent = nodes[(i - 1) / 2];
                if (i % 2 == 1) {
                    parent.left = nodes[i];
                } else {
                    parent.right = nodes[i];
                }
            }
            boolean[] gone = new boolean[size];
            int[] toDelete = new int[random.nextInt(4)];
            for (int i = 0; i < toDelete.length; i++) {
                int value = random.nextInt(size);
                toDelete[i] = value;
                gone[value] = true;
            }
            TreeSet<Integer> want = new TreeSet<>();
            for (int i = 0; i < size; i++) {
                if (gone[i]) {
                    continue;
                }
                int parent = (i - 1) / 2;
                if (i == 0 || gone[parent]) {
                    want.add(i);
                }
            }
            TreeSet<Integer> got = new TreeSet<>();
            for (TNode root : new Forest1110().delNodes(nodes[0], toDelete)) {
                got.add(root.value);
            }
            assertEquals(want, got, "round " + round);
            assertTrue(got.size() <= size, "round " + round);
        }
    }
}
