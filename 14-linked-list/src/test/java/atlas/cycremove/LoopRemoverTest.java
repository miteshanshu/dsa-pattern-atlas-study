package atlas.cycremove;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LoopRemoverTest {
    private static final int[] VALUES = {3, 2, 0, -4};

    @Test
    void removalBreaksTheLoopAtEveryPosition() {
        for (int position = 0; position < VALUES.length; position++) {
            LoopRemover remover = new LoopRemover();
            remover.reset();
            RmNode chain = RmNodeArray.withCycle(VALUES, position);
            RmNode entry = remover.removeByEntry(chain);
            assertEquals(VALUES[position], entry.value);
            assertEquals(1, remover.writes());
            assertFalse(remover.hasCycle(chain));
            assertArrayEquals(VALUES, RmNodeArray.toArray(chain, 10));
        }
    }

    @Test
    void removalWritesExactlyOneReference() {
        LoopRemover remover = new LoopRemover();
        remover.reset();
        remover.removeByEntry(RmNodeArray.withCycle(VALUES, 1));
        assertEquals(1, remover.writes());
    }

    @Test
    void straightChainIsLeftAlone() {
        LoopRemover remover = new LoopRemover();
        remover.reset();
        RmNode chain = RmNodeArray.of(VALUES);
        assertNull(remover.removeByEntry(chain));
        assertEquals(0, remover.writes());
        assertArrayEquals(VALUES, RmNodeArray.toArray(chain, 10));
    }

    @Test
    void bothRoutesFindTheSameEntry() {
        for (int position = 0; position < VALUES.length; position++) {
            LoopRemover byEntry = new LoopRemover();
            LoopRemover byLength = new LoopRemover();
            RmNode first = RmNodeArray.withCycle(VALUES, position);
            RmNode second = RmNodeArray.withCycle(VALUES, position);
            assertEquals(byEntry.removeByEntry(first).value, byLength.removeByLoopLength(second).value);
            assertArrayEquals(RmNodeArray.toArray(first, 10), RmNodeArray.toArray(second, 10));
        }
    }

    @Test
    void theLengthRouteWalksFurther() {
        LoopRemover byEntry = new LoopRemover();
        LoopRemover byLength = new LoopRemover();
        byEntry.reset();
        byLength.reset();
        byEntry.removeByEntry(RmNodeArray.withCycle(VALUES, 1));
        byLength.removeByLoopLength(RmNodeArray.withCycle(VALUES, 1));
        assertTrue(byLength.walkSteps() > byEntry.walkSteps());
    }

    @Test
    void singleNodeLoopIsRemoved() {
        RmNode node = new RmNode(5);
        node.next = node;
        LoopRemover remover = new LoopRemover();
        remover.reset();
        assertSame(node, remover.removeByEntry(node));
        assertNull(node.next);
        assertEquals(1, remover.writes());
    }

    @Test
    void emptyChainAnswersNothing() {
        LoopRemover remover = new LoopRemover();
        remover.reset();
        assertNull(remover.removeByEntry(null));
        assertNull(remover.removeByLoopLength(null));
        assertEquals(0, remover.writes());
        assertEquals(0, remover.loopLength(null));
    }

    @Test
    void loopLengthIsMeasuredBeforeRemoval() {
        LoopRemover remover = new LoopRemover();
        for (int position = 0; position < VALUES.length; position++) {
            remover.reset();
            assertEquals(VALUES.length - position, remover.loopLength(RmNodeArray.withCycle(VALUES, position)));
        }
    }

    @Test
    void repeatedValuesAreNotALoop() {
        LoopRemover remover = new LoopRemover();
        assertFalse(remover.hasCycle(RmNodeArray.of(3, 3, 3)));
        assertNull(remover.removeByEntry(RmNodeArray.of(3, 3, 3)));
    }

    @Test
    void removalKeepsEveryNodeOnce() {
        LoopRemover remover = new LoopRemover();
        RmNode chain = RmNodeArray.withCycle(VALUES, 2);
        remover.removeByEntry(chain);
        assertEquals(4, RmNodeArray.toArray(chain, 10).length);
        assertEquals(VALUES.length, remover.loopLength(RmNodeArray.withCycle(VALUES, 2)) + 2);
    }
}
