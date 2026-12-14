package atlas.nthroot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NthRootTest {

    @Test
    void integerRootOfAPerfectCube() {
        assertEquals(3L, NthRoot.integerRoot(27, 3));
    }

    @Test
    void integerRootRoundsDown() {
        assertEquals(3L, NthRoot.integerRoot(28, 3));
        assertEquals(2L, NthRoot.integerRoot(26, 3));
    }

    @Test
    void integerRootAtTheTopOfTheRange() {
        assertEquals(1000000000L, NthRoot.integerRoot(1000000000000000000L, 2));
    }

    @Test
    void integerRootOfSmallValues() {
        assertEquals(1L, NthRoot.integerRoot(1, 5));
        assertEquals(0L, NthRoot.integerRoot(0, 3));
        assertEquals(7L, NthRoot.integerRoot(7, 1));
    }

    @Test
    void integerRootRefusesImpossibleInputs() {
        assertEquals(-1L, NthRoot.integerRoot(-8, 3));
        assertEquals(-1L, NthRoot.integerRoot(27, 0));
    }

    @Test
    void powerAtMostAllowsTheExactLimit() {
        assertTrue(NthRoot.powerAtMost(1000000000L, 2, 1000000000000000000L));
        assertTrue(NthRoot.powerAtMost(3, 39, Long.MAX_VALUE));
    }

    @Test
    void powerAtMostStopsBeforeOverflow() {
        assertFalse(NthRoot.powerAtMost(1000000001L, 2, 1000000000000000000L));
        assertFalse(NthRoot.powerAtMost(3, 40, Long.MAX_VALUE));
    }

    @Test
    void realRootLandsOnTheRoot() {
        assertEquals(3.0, NthRoot.realRoot(27, 3, 60), 1e-6);
        assertEquals(Math.sqrt(2.0), NthRoot.realRoot(2, 2, 60), 1e-6);
        assertTrue(Double.isNaN(NthRoot.realRoot(-4, 2, 60)));
    }
}
