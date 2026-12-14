package atlas.hanoi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HanoiTest {
    @Test
    void movesOfTheLesson() {
        assertEquals(List.of("1 A>C", "2 A>B", "1 C>B", "3 A>C", "1 B>A", "2 B>C", "1 A>C"), Hanoi.moves(3, 'A', 'C', 'B'));
        assertEquals(List.of("1 X>Y", "2 X>Z", "1 Y>Z"), Hanoi.moves(2, 'X', 'Z', 'Y'));
        assertEquals(List.of("1 A>C"), Hanoi.moves(1, 'A', 'C', 'B'));
        assertEquals(List.of(), Hanoi.moves(0, 'A', 'C', 'B'));
    }

    @Test
    void everyMoveIsLegalAndTheIterativeOracleMakesTheSameMoves() {
        for (int n = 0; n <= 14; n++) {
            List<String> got = Hanoi.moves(n, 'A', 'C', 'B');
            assertTrue(HanoiOracle.replay(n, 'A', 'C', 'B', got), "replay n=" + n);
            assertEquals(HanoiOracle.iterative(n, 'A', 'C', 'B'), got, "iterative n=" + n);
            assertEquals((1 << n) - 1, got.size());
        }
        assertEquals(HanoiOracle.iterative(5, 'P', 'Q', 'R'), Hanoi.moves(5, 'P', 'Q', 'R'));
        assertTrue(!HanoiOracle.replay(2, 'A', 'C', 'B', List.of("2 A>C", "1 A>C")));
        assertTrue(!HanoiOracle.replay(2, 'A', 'C', 'B', List.of("1 A>B", "2 A>C")));
    }

    @Test
    void countsMatchTheFormulas() {
        for (int n = 0; n <= Hanoi.MAX_DISKS; n++) {
            assertEquals((1L << n) - 1, Hanoi.moveCount(n), "moves n=" + n);
            assertEquals((1L << (n + 1)) - 1, Hanoi.callCount(n), "calls n=" + n);
            assertEquals(Hanoi.callCount(n), Hanoi.callsByRunning(n), "running n=" + n);
        }
        assertEquals(7, Hanoi.moveCount(3));
        assertEquals(15, Hanoi.callCount(3));
        assertEquals(1_048_575, Hanoi.moves(20, 'A', 'C', 'B').size());
        assertEquals(Long.MAX_VALUE / 2, Hanoi.moveCount(62));
    }

    @Test
    void invalidInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> Hanoi.moves(-1, 'A', 'C', 'B'));
        assertThrows(IllegalArgumentException.class, () -> Hanoi.moves(Hanoi.MAX_DISKS + 1, 'A', 'C', 'B'));
        assertThrows(IllegalArgumentException.class, () -> Hanoi.moves(3, 'A', 'A', 'B'));
        assertThrows(IllegalArgumentException.class, () -> Hanoi.moveCount(63));
        assertThrows(IllegalArgumentException.class, () -> Hanoi.callCount(62));
        assertThrows(IllegalArgumentException.class, () -> Hanoi.callsByRunning(21));
    }
}
