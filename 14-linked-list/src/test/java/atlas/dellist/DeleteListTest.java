package atlas.dellist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class DeleteListTest {
    @Test
    void buildsFiveNodesWithFourWrites() {
        DeleteList list = DeleteList.of(3, 1, 4, 1, 5);
        assertArrayEquals(new int[] {3, 1, 4, 1, 5}, list.toArray());
        assertEquals(5, list.size());
        assertEquals(4, list.writes());
        assertEquals(5, list.tail().value);
    }

    @Test
    void removeFirstWritesTheHeadAndNoStep() {
        DeleteList list = DeleteList.of(3, 1, 4, 1, 5);
        list.resetCounters();
        assertEquals(3, list.removeFirst());
        assertArrayEquals(new int[] {1, 4, 1, 5}, list.toArray());
        assertEquals(0, list.steps());
        assertEquals(1, list.writes());
        assertEquals(5, list.tail().value);
    }

    @Test
    void removeFirstEmptiesASingleNodeList() {
        DeleteList list = DeleteList.of(7);
        list.resetCounters();
        assertEquals(7, list.removeFirst());
        assertEquals(0, list.size());
        assertEquals(1, list.writes());
        assertNull(list.head());
        assertNull(list.tail());
        assertThrows(IllegalStateException.class, list::removeFirst);
    }

    @Test
    void removeValueStopsOnTheFirstMatch() {
        DeleteList list = DeleteList.of(3, 1, 4, 1, 5);
        list.resetCounters();
        assertTrue(list.removeValue(4));
        assertArrayEquals(new int[] {3, 1, 1, 5}, list.toArray());
        assertEquals(3, list.steps());
        assertEquals(1, list.writes());
        assertEquals(4, list.size());
    }

    @Test
    void removeValueAtTheHeadWritesTheHead() {
        DeleteList list = DeleteList.of(3, 1, 4);
        list.resetCounters();
        assertTrue(list.removeValue(3));
        assertArrayEquals(new int[] {1, 4}, list.toArray());
        assertEquals(1, list.steps());
        assertEquals(1, list.writes());
        assertEquals(1, list.head().value);
    }

    @Test
    void removeValueAtTheTailMovesTheTail() {
        DeleteList list = DeleteList.of(3, 1, 4);
        list.resetCounters();
        assertTrue(list.removeValue(4));
        assertArrayEquals(new int[] {3, 1}, list.toArray());
        assertEquals(3, list.steps());
        assertEquals(1, list.writes());
        assertEquals(1, list.tail().value);
    }

    @Test
    void removeValueThatIsMissingWritesNothing() {
        DeleteList list = DeleteList.of(3, 1, 4);
        list.resetCounters();
        assertFalse(list.removeValue(9));
        assertArrayEquals(new int[] {3, 1, 4}, list.toArray());
        assertEquals(3, list.steps());
        assertEquals(0, list.writes());
        DeleteList empty = new DeleteList();
        empty.resetCounters();
        assertFalse(empty.removeValue(1));
        assertEquals(0, empty.steps());
        assertEquals(0, empty.writes());
    }

    @Test
    void removeAllTakesEveryMatchInOneWalk() {
        DeleteList list = DeleteList.of(3, 1, 4, 1, 5);
        list.removeFirst();
        list.removeValue(4);
        list.resetCounters();
        assertEquals(2, list.removeAll(1));
        assertArrayEquals(new int[] {5}, list.toArray());
        assertEquals(3, list.steps());
        assertEquals(2, list.writes());
        assertEquals(2, list.saves());
        assertEquals(5, list.tail().value);
    }

    @Test
    void removeAllCanEmptyTheList() {
        DeleteList list = DeleteList.of(2, 2, 2);
        list.resetCounters();
        assertEquals(3, list.removeAll(2));
        assertEquals(0, list.size());
        assertEquals(3, list.writes());
        assertEquals(3, list.saves());
        assertNull(list.head());
        assertNull(list.tail());
    }

    @Test
    void removeAtWalksToTheNodeBeforeThePlace() {
        DeleteList list = DeleteList.of(3, 1, 4, 1, 5);
        list.resetCounters();
        assertEquals(3, list.removeAt(0));
        assertArrayEquals(new int[] {1, 4, 1, 5}, list.toArray());
        assertEquals(1, list.steps());
        assertEquals(1, list.writes());
        list.resetCounters();
        assertEquals(5, list.removeAt(3));
        assertArrayEquals(new int[] {1, 4, 1}, list.toArray());
        assertEquals(4, list.steps());
        assertEquals(1, list.writes());
        assertEquals(1, list.tail().value);
    }

    @Test
    void removeAtRefusesAnIndexOutsideTheList() {
        DeleteList list = DeleteList.of(3, 1, 4);
        list.resetCounters();
        assertThrows(IllegalArgumentException.class, () -> list.removeAt(-1));
        assertThrows(IllegalArgumentException.class, () -> list.removeAt(3));
        assertEquals(0, list.writes());
        assertEquals(3, list.size());
    }

    @Test
    void removeDuplicatesKeepsTheFirstOfEachRun() {
        DeleteList list = DeleteList.of(1, 1, 2, 3, 3, 3);
        list.resetCounters();
        assertEquals(3, list.removeDuplicates());
        assertArrayEquals(new int[] {1, 2, 3}, list.toArray());
        assertEquals(5, list.steps());
        assertEquals(3, list.writes());
        assertEquals(3, list.size());
        assertEquals(3, list.tail().value);
    }

    @Test
    void removeDuplicatesOnAListWithoutRunsChangesNothing() {
        DeleteList list = DeleteList.of(1, 2, 3);
        list.resetCounters();
        assertEquals(0, list.removeDuplicates());
        assertArrayEquals(new int[] {1, 2, 3}, list.toArray());
        assertEquals(0, list.writes());
        assertEquals(3, list.size());
    }

    @Test
    void everyCallAgreesWithAnArrayReference() {
        Random random = new Random(1405);
        for (int family = 0; family < 5; family++) {
            DeleteList list = new DeleteList();
            DeleteOracle oracle = new DeleteOracle();
            for (int step = 0; step < 200; step++) {
                int value = random.nextInt(20);
                int pick = random.nextInt(4);
                if (pick == 0) {
                    list.addLast(value);
                    oracle.addLast(value);
                } else if (pick == 1 && list.size() > 0) {
                    assertEquals(oracle.removeValue(value), list.removeValue(value), "family " + family + " step " + step);
                } else if (pick == 2) {
                    assertEquals(oracle.removeAll(value), list.removeAll(value), "family " + family + " step " + step);
                } else if (list.size() > 0) {
                    int index = random.nextInt(list.size());
                    assertEquals(oracle.removeAt(index), list.removeAt(index), "family " + family + " step " + step);
                }
                assertArrayEquals(oracle.toArray(), list.toArray(), "family " + family + " step " + step);
                assertEquals(oracle.size(), list.size());
                if (list.size() > 0) {
                    int[] values = list.toArray();
                    assertEquals(values[values.length - 1], list.tail().value);
                }
            }
        }
    }
}
