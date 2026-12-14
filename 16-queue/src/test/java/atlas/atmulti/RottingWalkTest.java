package atlas.atmulti;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RottingWalkTest {

    private static Grid randomGrid(Random random, int rows, int cols) {
        int[][] cells = new int[rows][cols];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                cells[row][col] = random.nextInt(3);
            }
        }
        return new Grid(cells);
    }

    @Test
    void lessonMinutesAndCounters() {
        Grid lesson = new Grid(new int[][] {
            {2, 1, 1, 1, 0},
            {1, 1, 0, 1, 0},
            {1, 1, 1, 2, 0},
        });
        RottingStats stats = new RottingStats();
        assertEquals(2, Rotting.minutes(lesson, stats));
        assertEquals("sources 2 enqueued 11 dequeued 11 layers 3 widest 5 fresh 9", stats.toString());
        assertEquals(2, stats.sources());
        assertEquals(9, stats.fresh());
        assertEquals(5, stats.widest());
        assertEquals(2, RottingOracle.minutes(lesson));
    }

    @Test
    void cutOffGridAnswersMinusOne() {
        Grid cut = new Grid(new int[][] {
            {2, 1, 0},
            {0, 0, 1},
        });
        RottingStats stats = new RottingStats();
        assertEquals(-1, Rotting.minutes(cut, stats));
        assertEquals(2, stats.fresh());
        assertEquals(2, stats.enqueued());
        assertEquals(1, stats.sources());
        assertEquals(-1, RottingOracle.minutes(cut));
    }

    @Test
    void noFreshCellAnswersZero() {
        RottingStats stats = new RottingStats();
        assertEquals(0, Rotting.minutes(new Grid(new int[][] {{2, 2}, {2, 2}}), stats));
        assertEquals(4, stats.sources());
        assertEquals(0, stats.fresh());
        assertEquals(0, RottingOracle.minutes(new Grid(new int[][] {{2, 2}, {2, 2}})));
    }

    @Test
    void noRottenCellAnswersMinusOne() {
        RottingStats stats = new RottingStats();
        assertEquals(-1, Rotting.minutes(new Grid(new int[][] {{1, 1}, {1, 1}}), stats));
        assertEquals(0, stats.sources());
        assertEquals(4, stats.fresh());
        assertEquals(0, stats.enqueued());
    }

    @Test
    void aSingleRowSpreadsBothWays() {
        assertEquals(3, Rotting.minutes(new Grid(new int[][] {{2, 1, 1, 1}}), new RottingStats()));
        assertEquals(2, Rotting.minutes(new Grid(new int[][] {{1, 1, 2, 1}}), new RottingStats()));
        assertEquals(1, Rotting.minutes(new Grid(new int[][] {{1}, {2}, {1}}), new RottingStats()));
    }

    @Test
    void randomGridsAgreeWithTheOracle() {
        Random random = new Random(1615);
        for (int trial = 0; trial < 150; trial++) {
            Grid grid = randomGrid(random, 1 + random.nextInt(5), 1 + random.nextInt(5));
            RottingStats stats = new RottingStats();
            int minutes = Rotting.minutes(grid, stats);
            assertEquals(RottingOracle.minutes(grid), minutes);
            assertEquals(stats.enqueued(), stats.dequeued());
            assertTrue(minutes >= -1);
        }
    }

    @Test
    void theQueueGrowsAndRefusesAnEmptyPoll() {
        IntQueue queue = new IntQueue();
        assertThrows(IllegalStateException.class, () -> queue.poll());
        for (int value = 0; value < 9; value++) {
            queue.offer(value);
        }
        assertEquals(9, queue.offers());
        assertEquals(9, queue.peak());
        for (int value = 0; value < 9; value++) {
            assertEquals(value, queue.poll());
        }
        assertEquals(9, queue.polls());
        assertTrue(queue.isEmpty());
    }

    @Test
    void badGridsAndBadStatsAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> new Grid(null));
        assertThrows(IllegalArgumentException.class, () -> new Grid(new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> new Grid(new int[][] {{1, 0}, {1}}));
        assertThrows(IllegalArgumentException.class, () -> new Grid(new int[][] {{}}));
        Grid grid = new Grid(new int[][] {{2, 1}});
        assertThrows(IllegalArgumentException.class, () -> grid.at(2));
        assertThrows(IllegalArgumentException.class, () -> grid.at(0, 5));
        assertThrows(IllegalArgumentException.class, () -> grid.neighbours(0, new int[3]));
        assertThrows(IllegalArgumentException.class, () -> Rotting.minutes(null, new RottingStats()));
        assertThrows(IllegalArgumentException.class, () -> Rotting.minutes(grid, null));
        assertThrows(IllegalArgumentException.class, () -> Rotting.minutes(new Grid(new int[][] {{3}}), new RottingStats()));
        assertThrows(IllegalArgumentException.class, () -> RottingOracle.minutes(new Grid(new int[][] {{4}})));
    }
}
