package atlas.dlist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DoublyListTest {

    @Test
    void emptyListHasNoNodes() {
        DoublyList list = new DoublyList();
        assertEquals(0, list.size());
        assertEquals(0, list.walkSize());
        assertEquals(0, list.sumForward());
        assertEquals(0, list.sumBackward());
        assertTrue(list.linksOk());
        assertEquals("[]", list.toString());
    }

    @Test
    void addFirstAndAddLastKeepOrder() {
        DoublyList list = new DoublyList();
        list.addLast(2);
        list.addFirst(1);
        list.addLast(3);
        assertEquals("[1, 2, 3]", list.toString());
        assertEquals(3, list.size());
        assertTrue(list.linksOk());
        assertEquals(1, list.head().value);
        assertEquals(3, list.tail().value);
    }

    @Test
    void insertAfterMiddleKeepsBothNeighbours() {
        DoublyList list = DoublyList.of(3, 1, 4);
        DoublyNode middle = list.head().next;
        DoublyNode fresh = list.insertAfter(middle, 8);
        assertEquals("[3, 1, 8, 4]", list.toString());
        assertSame(middle, fresh.prev);
        assertSame(list.tail(), fresh.next);
        assertSame(fresh, fresh.next.prev);
        assertTrue(list.linksOk());
        assertEquals(4, list.size());
    }

    @Test
    void insertBeforeHeadMovesHead() {
        DoublyList list = DoublyList.of(3, 1, 4);
        DoublyNode fresh = list.insertBefore(list.head(), 9);
        assertEquals("[9, 3, 1, 4]", list.toString());
        assertSame(fresh, list.head());
        assertNull(fresh.prev);
        assertTrue(list.linksOk());
    }

    @Test
    void removeNodeFromMiddleJoinsNeighbours() {
        DoublyList list = DoublyList.of(3, 1, 4);
        DoublyNode middle = list.head().next;
        list.removeNode(middle);
        assertEquals("[3, 4]", list.toString());
        assertSame(list.tail(), list.head().next);
        assertSame(list.head(), list.tail().prev);
        assertTrue(list.linksOk());
        assertEquals(2, list.size());
    }

    @Test
    void removeValueFindsFirstMatch() {
        DoublyList list = DoublyList.of(3, 1, 4, 1, 5);
        assertTrue(list.removeValue(1));
        assertEquals("[3, 4, 1, 5]", list.toString());
        assertFalse(list.removeValue(9));
        assertEquals("[3, 4, 1, 5]", list.toString());
        assertTrue(list.linksOk());
    }

    @Test
    void moveToFrontOnTailReordersWithoutWalk() {
        DoublyList list = DoublyList.of(3, 1, 4);
        list.resetCounters();
        list.moveToFront(list.tail());
        assertEquals("[4, 3, 1]", list.toString());
        assertEquals(0, list.steps());
        assertEquals(2, list.saves());
        assertEquals(6, list.writes());
        assertTrue(list.linksOk());
    }

    @Test
    void countersReportStepsSavesAndWrites() {
        DoublyList list = DoublyList.of(3, 1, 4, 1, 5);
        list.resetCounters();
        assertEquals(14, list.sumForward());
        assertEquals(5, list.steps());
        list.resetCounters();
        list.addFirst(9);
        assertEquals(3, list.writes());
        assertEquals(0, list.steps());
        list.resetCounters();
        DoublyNode last = list.tail();
        list.removeNode(last);
        assertEquals(2, list.saves());
        assertEquals(2, list.writes());
        assertTrue(list.linksOk());
    }

    @Test
    void backwardWalkReadsSameValues() {
        DoublyList list = DoublyList.of(3, 1, 4, 1, 5);
        assertEquals(list.sumForward(), list.sumBackward());
        assertEquals(5, list.walkSize());
        DoublyNode node = list.tail();
        StringBuilder reversed = new StringBuilder();
        while (node != null) {
            reversed.append(node.value);
            node = node.prev;
        }
        assertEquals("51413", reversed.toString());
    }
}
