package atlas.ilist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class InsertPracticeTest {
    @Test
    void mergeInBetweenFollowsTheOfficialExamples() {
        InsNode one = MergeInBetween1669.merge(InsertList.of(10, 1, 13, 6, 9, 5).head(), 3, 4,
                InsertList.of(1000000, 1000001, 1000002).head());
        assertArrayEquals(new int[] {10, 1, 13, 1000000, 1000001, 1000002, 5}, InsNodeArray.toArray(one));
        InsNode two = MergeInBetween1669.merge(InsertList.of(0, 1, 2, 3, 4, 5, 6).head(), 2, 5,
                InsertList.of(1000000, 1000001, 1000002, 1000003, 1000004).head());
        assertArrayEquals(new int[] {0, 1, 1000000, 1000001, 1000002, 1000003, 1000004, 6}, InsNodeArray.toArray(two));
    }

    @Test
    void mergeInBetweenAtTheFirstPositionKeepsTheHead() {
        InsNode head = MergeInBetween1669.merge(InsertList.of(1, 2, 3, 4, 5).head(), 1, 2,
                InsertList.of(9, 8).head());
        assertArrayEquals(new int[] {1, 9, 8, 4, 5}, InsNodeArray.toArray(head));
    }

    @Test
    void mergeInBetweenWhenTheSpliceReachesTheLastNodeBeforeTheTail() {
        InsNode head = MergeInBetween1669.merge(InsertList.of(1, 2, 3, 4, 5, 6).head(), 3, 4,
                InsertList.of(7).head());
        assertArrayEquals(new int[] {1, 2, 3, 7, 6}, InsNodeArray.toArray(head));
    }

    @Test
    void flattenFollowsTheOfficialExamples() {
        assertArrayEquals(new int[] {1, 2, 3, 7, 8, 11, 12, 9, 10, 4, 5, 6}, MultiNodeArray.toArray(Flatten430.flatten(exampleOne())));
        MultiNode two = new MultiNode(1);
        MultiNode three = new MultiNode(2);
        two.next = three;
        three.prev = two;
        MultiNode child = new MultiNode(3);
        three.child = child;
        assertArrayEquals(new int[] {1, 2, 3}, MultiNodeArray.toArray(Flatten430.flatten(two)));
        assertNull(Flatten430.flatten(new MultiNode(1)).child);
        assertNull(Flatten430.flatten(null));
    }

    @Test
    void flattenSplicesAChildOfAChild() {
        MultiNode one = new MultiNode(1);
        MultiNode two = new MultiNode(2);
        one.next = two;
        two.prev = one;
        MultiNode three = new MultiNode(3);
        MultiNode four = new MultiNode(4);
        three.next = four;
        four.prev = three;
        MultiNode five = new MultiNode(5);
        four.child = five;
        one.child = three;
        MultiNode head = Flatten430.flatten(one);
        assertArrayEquals(new int[] {1, 3, 4, 5, 2}, MultiNodeArray.toArray(head));
        for (MultiNode node = head; node != null; node = node.next) {
            assertNull(node.child);
            if (node.next != null) assertTrue(node.next.prev == node);
        }
    }

    @Test
    void skiplistFollowsTheOfficialExample() {
        Skiplist1206 skiplist = new Skiplist1206();
        skiplist.add(1);
        skiplist.add(2);
        skiplist.add(3);
        assertFalse(skiplist.search(0));
        skiplist.add(4);
        assertTrue(skiplist.search(1));
        assertFalse(skiplist.erase(0));
        assertTrue(skiplist.erase(1));
        assertFalse(skiplist.search(1));
        assertEquals(3, skiplist.size());
    }

    @Test
    void skiplistKeepsDuplicates() {
        Skiplist1206 skiplist = new Skiplist1206();
        skiplist.add(5);
        skiplist.add(5);
        assertTrue(skiplist.search(5));
        assertTrue(skiplist.erase(5));
        assertTrue(skiplist.search(5));
        assertTrue(skiplist.erase(5));
        assertFalse(skiplist.search(5));
        assertFalse(skiplist.erase(5));
    }

    @Test
    void skiplistAnswersFiveHundredSearchesInOrder() {
        Skiplist1206 skiplist = new Skiplist1206();
        for (int value = 0; value < 500; value += 2) skiplist.add(value);
        for (int value = 0; value < 500; value++) {
            assertEquals(value % 2 == 0, skiplist.search(value));
        }
        for (int value = 0; value < 500; value += 2) assertTrue(skiplist.erase(value));
        for (int value = 0; value < 500; value++) assertFalse(skiplist.search(value));
    }

    private static MultiNode exampleOne() {
        MultiNode[] nodes = new MultiNode[13];
        for (int i = 1; i <= 12; i++) nodes[i] = new MultiNode(i);
        MultiNode head = nodes[1];
        link(nodes[1], nodes[2]);
        link(nodes[2], nodes[3]);
        link(nodes[3], nodes[4]);
        link(nodes[4], nodes[5]);
        link(nodes[5], nodes[6]);
        link(nodes[7], nodes[8]);
        link(nodes[8], nodes[9]);
        link(nodes[9], nodes[10]);
        link(nodes[11], nodes[12]);
        nodes[3].child = nodes[7];
        nodes[8].child = nodes[11];
        return head;
    }

    private static void link(MultiNode left, MultiNode right) {
        left.next = right;
        right.prev = left;
    }
}
