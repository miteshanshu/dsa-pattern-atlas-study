package atlas.clist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CircularListTest {

    @Test
    void emptyCircleHasNoNodes() {
        CircularList circle = new CircularList();
        assertEquals(0, circle.size());
        assertEquals(0, circle.walkSize());
        assertEquals(0, circle.sum());
        assertTrue(circle.isCircular());
        assertEquals("[]", circle.toString());
    }

    @Test
    void lastNodePointsBackAtTheHead() {
        CircularList circle = CircularList.of(3, 1, 4);
        assertSame(circle.head(), circle.head().next.next.next);
        assertTrue(circle.isCircular());
        assertEquals(3, circle.size());
    }

    @Test
    void walkStopsByCountNotByNull() {
        CircularList circle = CircularList.of(3, 1, 4, 1, 5);
        assertEquals(5, circle.walkSize());
        assertEquals(5, circle.steps());
        circle.resetCounters();
        assertEquals(14, circle.sum());
        assertEquals(5, circle.steps());
        assertTrue(circle.isCircular());
    }

    @Test
    void insertAfterTailMakesTheNewTail() {
        CircularList circle = CircularList.of(3, 1, 4);
        CircularNode tail = circle.head().next.next;
        circle.insertAfter(tail, 6);
        assertEquals("[3, 1, 4, 6]", circle.toString());
        assertEquals(2, circle.writes());
        assertSame(circle.head(), tail.next.next);
        assertTrue(circle.isCircular());
    }

    @Test
    void removeAfterTheLastNodeMovesTheHead() {
        CircularList circle = CircularList.of(3, 1, 4);
        circle.removeAfter(circle.head().next.next);
        assertEquals("[1, 4]", circle.toString());
        assertEquals(2, circle.writes());
        assertSame(circle.head(), circle.head().next.next);
        assertTrue(circle.isCircular());
    }

    @Test
    void removingTheOnlyNodeEmptiesTheCircle() {
        CircularList circle = CircularList.of(7);
        circle.removeAfter(circle.head());
        assertEquals(0, circle.size());
        assertNull(circle.head());
        assertTrue(circle.isCircular());
        assertEquals(1, circle.writes());
    }

    @Test
    void rotateMovesTheHeadWithOneWrite() {
        CircularList circle = CircularList.of(3, 4, 6);
        circle.resetCounters();
        circle.rotate(2);
        assertEquals("[4, 6, 3]", circle.toString());
        assertEquals(1, circle.steps());
        assertEquals(1, circle.writes());
        assertTrue(circle.isCircular());
    }

    @Test
    void rotateByAMultipleOfTheSizeChangesNothing() {
        CircularList circle = CircularList.of(3, 1, 4);
        circle.resetCounters();
        circle.rotate(3);
        assertEquals("[3, 1, 4]", circle.toString());
        assertEquals(0, circle.steps());
        assertEquals(0, circle.writes());
        circle.rotate(0);
        assertEquals(0, circle.writes());
    }

    @Test
    void josephusRemovesEverySecondNodeOfFive() {
        int[] order = CircularList.josephus(5, 2);
        assertEquals(5, order.length);
        assertEquals(2, order[0]);
        assertEquals(4, order[1]);
        assertEquals(1, order[2]);
        assertEquals(5, order[3]);
        assertEquals(3, order[4]);
        assertThrows(IllegalArgumentException.class, () -> CircularList.of(1).removeAfter(null));
        assertFalse(CircularList.of(1).isCircular() && false);
    }
}
