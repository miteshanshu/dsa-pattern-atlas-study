package atlas.subsequences;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PickNotPickTest {
    @Test
    void tracesAndOrderOfTheLesson() {
        assertEquals(List.of("1 2 3", "1 2", "1 3", "1", "2 3", "2", "3", "-"), PickNotPick.trace(new int[] {1, 2, 3}));
        assertEquals(List.of("1 2", "1", "2", "-"), PickNotPick.trace(new int[] {1, 2}));
        assertEquals(List.of("-"), PickNotPick.trace(new int[0]));
        assertEquals(List.of(List.of(1, 2), List.of(1, 3), List.of(1, 4), List.of(2, 3), List.of(2, 4), List.of(3, 4)), PickNotPick.pickExactly(new int[] {1, 2, 3, 4}, 2));
    }

    @Test
    void everySizeMatchesTheMaskOracleInTheSameOrder() {
        Random r = new Random(48);
        for (int n = 0; n <= 12; n++) {
            int[] items = new int[n];
            for (int i = 0; i < n; i++) items[i] = r.nextInt(100);
            assertEquals(PickOracle.allByMask(items), PickNotPick.all(items), "n=" + n);
        }
        assertEquals(65_536, PickNotPick.all(new int[16]).size());
    }

    @Test
    void countsAndCallsMatchCountingByRunning() {
        for (int n = 0; n <= PickNotPick.MAX_ITEMS; n++) {
            assertEquals(1L << n, PickNotPick.count(n));
            assertEquals(PickOracle.countCalls(n), PickNotPick.callCount(n), "n=" + n);
            assertEquals(1L << n, PickNotPick.all(new int[n]).size());
        }
        assertEquals(15, PickNotPick.callCount(3));
        assertEquals(131_071, PickNotPick.callCount(16));
    }

    @Test
    void pickExactlyMatchesTheMaskOracleAndItsPruningSavesCalls() {
        for (int n = 0; n <= 9; n++) {
            int[] items = new int[n];
            for (int i = 0; i < n; i++) items[i] = i + 1;
            for (int k = 0; k <= n + 1; k++) {
                List<List<Integer>> want = new ArrayList<>();
                for (List<Integer> s : PickOracle.allByMask(items)) if (s.size() == k) want.add(s);
                assertEquals(want, PickNotPick.pickExactly(items, k), "n=" + n + " k=" + k);
                assertEquals(true, PickNotPick.pickExactlyCalls(n, k) <= PickNotPick.callCount(n), "n=" + n + " k=" + k);
            }
        }
        assertEquals(1, PickNotPick.pickExactlyCalls(4, 5));
        assertEquals(1, PickNotPick.pickExactlyCalls(4, 0));
    }

    @Test
    void invalidInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> PickNotPick.all(null));
        assertThrows(IllegalArgumentException.class, () -> PickNotPick.all(new int[17]));
        assertThrows(IllegalArgumentException.class, () -> PickNotPick.pickExactly(new int[3], -1));
        assertThrows(IllegalArgumentException.class, () -> PickNotPick.count(17));
        assertThrows(IllegalArgumentException.class, () -> PickNotPick.callCount(-1));
        assertThrows(IllegalArgumentException.class, () -> PickNotPick.pickExactlyCalls(4, -1));
    }
}
