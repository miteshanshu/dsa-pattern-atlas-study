package atlas.stockspan;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SsTest {
    private static final int[] LESSON = {100, 80, 60, 70, 60, 75, 85};

    @Test
    void bruteAndStackAgreeOnLesson() {
        assertArrayEquals(new int[] {1, 1, 1, 2, 1, 4, 6}, StockSpan.stack(LESSON).spans());
        assertArrayEquals(StockSpan.brute(LESSON).spans(), StockSpan.stack(LESSON).spans());
    }

    @Test
    void lessonReadsAndWork() {
        assertEquals(15, StockSpan.brute(LESSON).reads());
        SpanResult stack = StockSpan.stack(LESSON);
        assertEquals(7, stack.reads());
        assertEquals(7, stack.pushes());
        assertEquals(5, stack.pops());
        assertEquals(2, stack.waiting());
        assertEquals(16, stack.total());
    }

    @Test
    void risingPricesPopEveryWaitingDay() {
        SpanResult stack = StockSpan.stack(new int[] {10, 20, 30, 40, 50});
        assertEquals(4, stack.pops());
        assertEquals(1, stack.waiting());
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, stack.spans());
    }

    @Test
    void fallingPricesPopNothing() {
        SpanResult stack = StockSpan.stack(new int[] {50, 40, 30, 20, 10});
        assertEquals(0, stack.pops());
        assertEquals(5, stack.waiting());
        assertArrayEquals(new int[] {1, 1, 1, 1, 1}, stack.spans());
    }

    @Test
    void equalPricesCountTheEarlierDay() {
        SpanResult stack = StockSpan.stack(new int[] {30, 30, 30});
        assertArrayEquals(new int[] {1, 2, 3}, stack.spans());
        assertEquals(2, stack.pops());
    }

    @Test
    void spansMatchTheDefinition() {
        Random random = new Random(91);
        for (int t = 0; t < 200; t++) {
            int n = 1 + random.nextInt(12);
            int[] prices = new int[n];
            for (int i = 0; i < n; i++) {
                prices[i] = 1 + random.nextInt(7);
            }
            int[] expected = SpanOracle.spans(prices);
            assertArrayEquals(expected, StockSpan.stack(prices).spans());
            assertArrayEquals(expected, StockSpan.brute(prices).spans());
        }
    }

    @Test
    void stackReadsEachDayOnce() {
        Random random = new Random(92);
        for (int t = 0; t < 100; t++) {
            int n = 1 + random.nextInt(12);
            int[] prices = new int[n];
            for (int i = 0; i < n; i++) {
                prices[i] = 1 + random.nextInt(7);
            }
            SpanResult stack = StockSpan.stack(prices);
            assertEquals(n, stack.reads());
            assertEquals(n, stack.pushes());
            assertEquals(n, stack.pops() + stack.waiting());
        }
    }

    @Test
    void singleDayHasSpanOne() {
        assertEquals(1, StockSpan.stack(new int[] {42}).at(0));
        assertEquals(0, StockSpan.stack(new int[] {42}).pops());
    }
}
