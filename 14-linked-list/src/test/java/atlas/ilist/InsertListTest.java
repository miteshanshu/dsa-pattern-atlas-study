package atlas.ilist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class InsertListTest {
    @Test
    void buildsThreeNodesWithTwoWrites() {
        InsertList list = InsertList.of(3, 1, 4);
        assertArrayEquals(new int[] {3, 1, 4}, list.toArray());
        assertEquals(3, list.size());
        assertEquals(2, list.writes());
        assertEquals(0, list.steps());
        assertEquals(4, list.tail().value);
        assertSame(list.tail(), list.head().next.next);
    }

    @Test
    void addFirstWritesOneReferenceAndNoStep() {
        InsertList list = InsertList.of(3, 1, 4);
        list.resetCounters();
        list.addFirst(5);
        assertArrayEquals(new int[] {5, 3, 1, 4}, list.toArray());
        assertEquals(0, list.steps());
        assertEquals(1, list.writes());
        assertEquals(5, list.head().value);
    }

    @Test
    void addLastUsesTheTailReference() {
        InsertList list = InsertList.of(3, 1, 4);
        list.resetCounters();
        list.addLast(6);
        assertArrayEquals(new int[] {3, 1, 4, 6}, list.toArray());
        assertEquals(0, list.steps());
        assertEquals(1, list.writes());
        assertEquals(6, list.tail().value);
    }

    @Test
    void addLastByWalkPaysOneStepPerNode() {
        InsertList list = InsertList.of(3, 1, 4);
        list.resetCounters();
        list.addLastByWalk(8);
        assertArrayEquals(new int[] {3, 1, 4, 8}, list.toArray());
        assertEquals(3, list.steps());
        assertEquals(1, list.writes());
        assertEquals(8, list.tail().value);
    }

    @Test
    void addToAnEmptyListWritesNoNodeField() {
        InsertList first = new InsertList();
        first.addFirst(4);
        assertEquals(1, first.writes());
        assertEquals(0, first.steps());
        InsertList last = new InsertList();
        last.addLast(4);
        assertEquals(0, last.writes());
        assertEquals(0, last.steps());
        assertArrayEquals(new int[] {4}, last.toArray());
        assertSame(last.head(), last.tail());
    }

    @Test
    void insertAtTheFrontAndTheEndReuseTheEnds() {
        InsertList list = InsertList.of(3, 1, 4);
        list.resetCounters();
        list.insertAt(0, 9);
        assertEquals(1, list.writes());
        assertEquals(0, list.steps());
        list.resetCounters();
        list.insertAt(list.size(), 8);
        assertEquals(1, list.writes());
        assertEquals(0, list.steps());
        assertArrayEquals(new int[] {9, 3, 1, 4, 8}, list.toArray());
    }

    @Test
    void insertInTheMiddleVisitsTheNodeBeforeIt() {
        InsertList list = InsertList.of(3, 1, 4);
        list.resetCounters();
        list.insertAt(2, 7);
        assertArrayEquals(new int[] {3, 1, 7, 4}, list.toArray());
        assertEquals(2, list.steps());
        assertEquals(2, list.writes());
        list.resetCounters();
        list.insertAt(1, 5);
        assertArrayEquals(new int[] {3, 5, 1, 7, 4}, list.toArray());
        assertEquals(1, list.steps());
        assertEquals(2, list.writes());
        assertEquals(4, list.tail().value);
    }

    @Test
    void insertRefusesAnIndexOutsideTheList() {
        InsertList list = InsertList.of(3, 1, 4);
        list.resetCounters();
        assertThrows(IllegalArgumentException.class, () -> list.insertAt(-1, 9));
        assertThrows(IllegalArgumentException.class, () -> list.insertAt(4, 9));
        assertEquals(0, list.writes());
        assertEquals(3, list.size());
    }

    @Test
    void insertAfterAValueWalksToTheNodeAndMovesTheTail() {
        InsertList list = InsertList.of(3, 1, 4);
        list.resetCounters();
        list.insertAfterValue(4, 2);
        assertArrayEquals(new int[] {3, 1, 4, 2}, list.toArray());
        assertEquals(3, list.steps());
        assertEquals(2, list.writes());
        assertEquals(2, list.tail().value);
        list.resetCounters();
        list.insertAfterValue(3, 7);
        assertArrayEquals(new int[] {3, 7, 1, 4, 2}, list.toArray());
        assertEquals(1, list.steps());
        assertEquals(2, list.writes());
    }

    @Test
    void insertAfterAMissingValueIsRefused() {
        InsertList list = InsertList.of(3, 1, 4);
        list.resetCounters();
        assertThrows(IllegalStateException.class, () -> list.insertAfterValue(99, 2));
        assertEquals(0, list.writes());
        assertEquals(3, list.size());
        assertThrows(IllegalStateException.class, () -> new InsertList().insertAfterValue(1, 2));
    }

    @Test
    void insertSortedStopsAtTheFirstNodeThatIsNotSmaller() {
        InsertList list = InsertList.of(1, 3, 4);
        list.resetCounters();
        list.insertSorted(2);
        assertArrayEquals(new int[] {1, 2, 3, 4}, list.toArray());
        assertEquals(1, list.steps());
        assertEquals(2, list.writes());
        list.resetCounters();
        list.insertSorted(0);
        assertArrayEquals(new int[] {0, 1, 2, 3, 4}, list.toArray());
        assertEquals(0, list.steps());
        assertEquals(1, list.writes());
        list.resetCounters();
        list.insertSorted(9);
        assertArrayEquals(new int[] {0, 1, 2, 3, 4, 9}, list.toArray());
        assertEquals(5, list.steps());
        assertEquals(2, list.writes());
        assertEquals(9, list.tail().value);
    }

    @Test
    void insertSortedKeepsDuplicatesInOrder() {
        InsertList list = InsertList.of(1, 3, 3, 5);
        list.insertSorted(3);
        assertArrayEquals(new int[] {1, 3, 3, 3, 5}, list.toArray());
        list.insertSorted(5);
        assertArrayEquals(new int[] {1, 3, 3, 3, 5, 5}, list.toArray());
        assertEquals(6, list.size());
        assertEquals(5, list.tail().value);
    }

    @Test
    void everyCallAgreesWithAnArrayReference() {
        Random random = new Random(1404);
        for (int family = 0; family < 5; family++) {
            InsertList list = new InsertList();
            InsertOracle oracle = new InsertOracle();
            for (int step = 0; step < 200; step++) {
                int value = random.nextInt(50);
                int pick = random.nextInt(4);
                if (pick == 0) {
                    list.addFirst(value);
                    oracle.addFirst(value);
                } else if (pick == 1) {
                    list.addLast(value);
                    oracle.addLast(value);
                } else if (pick == 2) {
                    int index = random.nextInt(list.size() + 1);
                    list.insertAt(index, value);
                    oracle.insertAt(index, value);
                } else if (list.size() > 0) {
                    int target = list.toArray()[random.nextInt(list.size())];
                    list.insertAfterValue(target, value);
                    oracle.insertAfterValue(target, value);
                }
                assertArrayEquals(oracle.toArray(), list.toArray(), "family " + family + " step " + step);
                assertEquals(oracle.size(), list.size());
            }
            int[] values = list.toArray();
            assertEquals(values.length == 0 ? 0 : values[values.length - 1], list.tail().value);
            assertEquals(Arrays.toString(values), Arrays.toString(oracle.toArray()));
        }
    }
}
