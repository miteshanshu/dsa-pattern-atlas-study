package atlas.states;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RepeatedStatesTest {
    @Test
    void theLessonNumbers() {
        assertEquals(new RepeatedStates.Count(10, 19, 11), RepeatedStates.binomialPlain(5, 2));
        assertEquals(new RepeatedStates.Count(10, 13, 11), RepeatedStates.binomialMemo(5, 2));
        assertEquals(new RepeatedStates.Count(252, 503, 35), RepeatedStates.binomialPlain(10, 5));
        assertEquals(new RepeatedStates.Count(252, 51, 35), RepeatedStates.binomialMemo(10, 5));
        assertEquals(new RepeatedStates.Count(2704156, 5408311, 168), RepeatedStates.binomialPlain(24, 12));
        assertEquals(new RepeatedStates.Count(2704156, 289, 168), RepeatedStates.binomialMemo(24, 12));
        assertEquals(new RepeatedStates.Count(118264581564861424L, 1801, 960), RepeatedStates.binomialMemo(60, 30));
        assertEquals(new RepeatedStates.Count(1, 1, 1), RepeatedStates.binomialMemo(0, 0));
        assertEquals(10, RepeatedStates.binomialWrongKey(6, 2));
        assertEquals(15, RepeatedStates.binomialMemo(6, 2).value());
    }

    @Test
    void rejectedInputs() {
        assertThrows(IllegalArgumentException.class, () -> RepeatedStates.binomialPlain(25, 3));
        assertThrows(IllegalArgumentException.class, () -> RepeatedStates.binomialPlain(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> RepeatedStates.binomialMemo(61, 3));
        assertThrows(IllegalArgumentException.class, () -> RepeatedStates.binomialMemo(5, 6));
        assertThrows(IllegalArgumentException.class, () -> RepeatedStates.binomialMemo(5, -1));
        assertThrows(IllegalArgumentException.class, () -> RepeatedStates.binomialWrongKey(5, 9));
    }

    @Test
    void valuesCallsAndStatesAgreeWithTheOracles() {
        Random r = new Random(1218);
        for (int rep = 0; rep < 800; rep++) {
            int n = r.nextInt(RepeatedStates.MAX_PLAIN_N + 1);
            int k = r.nextInt(n + 1);
            long want = StatesOracle.binomialProduct(n, k);
            RepeatedStates.Count plain = RepeatedStates.binomialPlain(n, k);
            RepeatedStates.Count memo = RepeatedStates.binomialMemo(n, k);
            assertEquals(want, plain.value());
            assertEquals(want, memo.value());
            assertEquals(2 * want - 1, plain.calls());
            assertEquals(StatesOracle.distinctStates(n, k), plain.states());
            assertEquals(plain.states(), memo.states());
            assertEquals(1 + 2L * StatesOracle.innerStates(n, k), memo.calls());
        }
    }

    @Test
    void theLargestRowAndTheWrongKey() {
        Random r = new Random(60);
        for (int rep = 0; rep < 200; rep++) {
            int n = 30 + r.nextInt(31);
            int k = r.nextInt(n + 1);
            assertEquals(StatesOracle.binomialProduct(n, k), RepeatedStates.binomialMemo(n, k).value());
        }
        int wrong = 0;
        for (int n = 0; n <= 20; n++) {
            for (int k = 0; k <= n; k++) {
                if (RepeatedStates.binomialWrongKey(n, k) != StatesOracle.binomialProduct(n, k)) wrong++;
            }
        }
        assertTrue(wrong > 0);
        assertNotEquals(RepeatedStates.binomialMemo(6, 2).value(), RepeatedStates.binomialWrongKey(6, 2));
    }
}
