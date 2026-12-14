package atlas.cycstart;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CycleFinderTest {
    private static final int[] VALUES = {3, 2, 0, -4};

    @Test
    void straightChainHasNoCycle() {
        CycleFinder finder = new CycleFinder();
        finder.reset();
        assertFalse(finder.hasCycle(EntryNodeArray.of(VALUES)));
        assertEquals(2, finder.tortoiseSteps());
        assertEquals(4, finder.hareSteps());
        assertEquals(3, finder.tests());
    }

    @Test
    void emptyChainHasNoCycle() {
        CycleFinder finder = new CycleFinder();
        finder.reset();
        assertFalse(finder.hasCycle(null));
        assertNull(finder.cycleStart(null));
        assertEquals(0, finder.tortoiseSteps());
        assertEquals(0, finder.cycleLength(null));
        assertEquals(0, finder.tailLength(null));
    }

    @Test
    void singleNodePointingAtItselfIsALoop() {
        EntryNode node = new EntryNode(7);
        node.next = node;
        CycleFinder finder = new CycleFinder();
        finder.reset();
        assertTrue(finder.hasCycle(node));
        assertSame(node, finder.cycleStart(node));
        assertEquals(1, finder.cycleLength(node));
        assertEquals(0, finder.tailLength(node));
    }

    @Test
    void entryAndLengthForTheOfficialExampleShape() {
        CycleFinder finder = new CycleFinder();
        finder.reset();
        assertEquals(2, finder.cycleStart(EntryNodeArray.withCycle(VALUES, 1)).value);
        assertEquals(3, finder.cycleLength(EntryNodeArray.withCycle(VALUES, 1)));
        assertEquals(1, finder.tailLength(EntryNodeArray.withCycle(VALUES, 1)));
    }

    @Test
    void secondPhaseTakesTheTailLengthSteps() {
        CycleFinder finder = new CycleFinder();
        for (int position = 0; position < VALUES.length; position++) {
            finder.reset();
            finder.cycleStart(EntryNodeArray.withCycle(VALUES, position));
            assertEquals(position, finder.secondPhaseSteps());
        }
    }

    @Test
    void everyLoopPositionIsFound() {
        CycleFinder finder = new CycleFinder();
        for (int position = 0; position < VALUES.length; position++) {
            finder.reset();
            assertEquals(VALUES[position], finder.cycleStart(EntryNodeArray.withCycle(VALUES, position)).value);
            assertEquals(VALUES.length - position, finder.cycleLength(EntryNodeArray.withCycle(VALUES, position)));
            assertEquals(position, finder.tailLength(EntryNodeArray.withCycle(VALUES, position)));
        }
    }

    @Test
    void straightChainAnswersNothingFromTheEntryCall() {
        CycleFinder finder = new CycleFinder();
        finder.reset();
        assertNull(finder.cycleStart(EntryNodeArray.of(VALUES)));
        assertEquals(0, finder.secondPhaseSteps());
    }

    @Test
    void findingTheEntryDoesNotChangeTheChain() {
        EntryNode chain = EntryNodeArray.withCycle(VALUES, 1);
        CycleFinder finder = new CycleFinder();
        finder.cycleStart(chain);
        assertEquals(4, EntryNodeArray.toArray(chain, 4).length);
        assertEquals(3, chain.value);
    }

    @Test
    void aRepeatedValueIsNotALoop() {
        CycleFinder finder = new CycleFinder();
        assertFalse(finder.hasCycle(EntryNodeArray.of(3, 3, 3)));
    }

    @Test
    void loopAtTheHeadHasNoTail() {
        CycleFinder finder = new CycleFinder();
        finder.reset();
        EntryNode entry = finder.cycleStart(EntryNodeArray.withCycle(VALUES, 0));
        assertEquals(3, entry.value);
        assertEquals(0, finder.secondPhaseSteps());
        assertEquals(4, finder.cycleLength(EntryNodeArray.withCycle(VALUES, 0)));
    }

    @Test
    void hareStepsAreTwiceTheTortoiseSteps() {
        CycleFinder finder = new CycleFinder();
        for (int position = 0; position < VALUES.length; position++) {
            finder.reset();
            finder.hasCycle(EntryNodeArray.withCycle(VALUES, position));
            assertEquals(2 * finder.tortoiseSteps(), finder.hareSteps());
            assertTrue(finder.tortoiseSteps() <= VALUES.length);
        }
    }

    @Test
    void oracleAgreesOnEveryPosition() {
        CycleFinder finder = new CycleFinder();
        for (int length = 1; length <= 10; length++) {
            int[] values = new int[length];
            for (int i = 0; i < length; i++) values[i] = i + 1;
            for (int position = -1; position < length; position++) {
                finder.reset();
                assertEquals(CycleOracle.hasCycle(values, position), finder.hasCycle(EntryNodeArray.withCycle(values, position)));
                finder.reset();
                EntryNode entry = finder.cycleStart(EntryNodeArray.withCycle(values, position));
                assertEquals(CycleOracle.entryValue(values, position), entry == null ? -1 : entry.value);
                finder.reset();
                assertEquals(CycleOracle.tailLength(values, position), finder.tailLength(EntryNodeArray.withCycle(values, position)));
                finder.reset();
                assertEquals(CycleOracle.cycleLength(values, position), finder.cycleLength(EntryNodeArray.withCycle(values, position)));
            }
        }
    }
}
