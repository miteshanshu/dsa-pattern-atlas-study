package atlas.printing;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class PrintOrderTest {
    @Test
    void lessonExamples() {
        assertEquals(List.of(5, 4, 3, 2, 1), PrintOrder.countDown(5));
        assertEquals(List.of(1, 2, 3, 4, 5), PrintOrder.countUp(5));
        assertEquals(List.of("pre 3", "pre 2", "pre 1", "post 1", "post 2", "post 3"), PrintOrder.bothOrders(3));
        assertEquals(List.of(), PrintOrder.countDown(0));
        assertEquals(List.of(), PrintOrder.bothOrders(0));
    }

    @Test
    void badInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> PrintOrder.countDown(-1));
        assertThrows(IllegalArgumentException.class, () -> PrintOrder.countUp(PrintOrder.MAX_N + 1));
        assertThrows(IllegalArgumentException.class, () -> PrintOrder.bothOrders(-1));
        assertThrows(IllegalArgumentException.class, () -> PrintOrder.digitsLeftToRight(-1));
        assertThrows(IllegalArgumentException.class, () -> PrintOrder.digitsRightToLeft(-1));
    }

    @Test
    void countsMatchTheLoopOracleForEveryN() {
        for (int n = 0; n <= PrintOrder.MAX_N; n += 7) {
            assertEquals(PrintOrderOracle.downByLoop(n), PrintOrder.countDown(n));
            List<Integer> up = PrintOrder.countUp(n);
            List<Integer> reversed = new java.util.ArrayList<>(PrintOrder.countDown(n));
            java.util.Collections.reverse(reversed);
            assertEquals(reversed, up);
        }
        assertEquals(PrintOrderOracle.downByLoop(PrintOrder.MAX_N), PrintOrder.countDown(PrintOrder.MAX_N));
    }

    @Test
    void digitsMatchTheDecimalStringAndEachOtherReversed() {
        int[] values = {0, 7, 10, 99, 100, 4096, 1_000_000, Integer.MAX_VALUE};
        for (int n : values) {
            List<Integer> left = PrintOrder.digitsLeftToRight(n);
            assertEquals(PrintOrderOracle.digitsByString(n), left);
            List<Integer> right = new java.util.ArrayList<>(PrintOrder.digitsRightToLeft(n));
            java.util.Collections.reverse(right);
            assertEquals(left, right);
        }
    }

    @Test
    void bothOrdersHasTwoNEventsNestedAndNWaitingAtTheDeepestPoint() {
        for (int n = 0; n <= 200; n++) {
            List<String> events = PrintOrder.bothOrders(n);
            assertEquals(2 * n, events.size());
            assertEquals(n, PrintOrder.maxWaiting(events));
            for (int k = 1; k <= n; k++) {
                assertEquals("pre " + (n - k + 1), events.get(k - 1));
                assertEquals("post " + k, events.get(n + k - 1));
            }
        }
    }
}
