package atlas.atstate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StateWalkTest {

    @Test
    void fourItemsGiveSixteenStates() {
        assertEquals(16, StateWalk.states(4).size());
        assertEquals(new StateStats(16, 4, 15), StateWalk.counters(4));
    }

    @Test
    void theStatesRunFromZeroToTheHighestMask() {
        List<Integer> masks = StateWalk.states(4);
        assertEquals(0, masks.get(0));
        assertEquals(15, masks.get(masks.size() - 1));
    }

    @Test
    void addingSetsTheBitAndRepeatingItChangesNothing() {
        assertEquals(10, StateWalk.add(2, 3));
        assertEquals(10, StateWalk.add(10, 3));
    }

    @Test
    void removingClearsTheBitAndRepeatingItChangesNothing() {
        assertEquals(8, StateWalk.remove(10, 1));
        assertEquals(8, StateWalk.remove(8, 1));
    }

    @Test
    void testingAnswersWhetherTheBitIsSet() {
        assertTrue(StateWalk.test(10, 1));
        assertFalse(StateWalk.test(10, 2));
    }

    @Test
    void togglingTwiceReturnsTheState() {
        assertEquals(14, StateWalk.toggle(10, 2));
        assertEquals(10, StateWalk.toggle(StateWalk.toggle(10, 2), 2));
    }

    @Test
    void countingIsTheNumberOfItemsInTheState() {
        assertEquals(2, StateWalk.count(10));
        assertEquals(0, StateWalk.count(0));
        assertEquals(4, StateWalk.count(15));
    }

    @Test
    void theOracleReadsTheSameState() {
        assertEquals(10, StateOracle.mask("1010"));
        assertTrue(StateOracle.holds("1010", 1));
        assertFalse(StateOracle.holds("1010", 2));
        assertThrows(IllegalArgumentException.class, () -> StateOracle.mask("1020"));
        assertThrows(IllegalArgumentException.class, () -> StateOracle.holds("1010", 4));
    }

    @Test
    void aNegativeOrHugeItemCountIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> StateWalk.states(-1));
        assertThrows(IllegalArgumentException.class, () -> StateWalk.counters(31));
        assertThrows(IllegalArgumentException.class, () -> StateOracle.mask(""));
    }
}
