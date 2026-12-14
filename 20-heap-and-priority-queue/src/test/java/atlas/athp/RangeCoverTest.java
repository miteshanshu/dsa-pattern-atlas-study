package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** The nineteenth reading: a heap of one head per list and the largest head so far. */
class RangeCoverTest {

    @Test
    void theLessonListsGiveTwentyToTwentyFour() {
        RangeCover.Run run = RangeCover.byHeap(new int[][] {{4, 10, 15, 24, 26}, {0, 9, 12, 20}, {5, 18, 22, 30}});
        assertEquals(20, run.low());
        assertEquals(24, run.high());
        assertEquals(4, run.width());
        RangeCover.Run sweep = RangeCover.bySweep(new int[][] {{4, 10, 15, 24, 26}, {0, 9, 12, 20}, {5, 18, 22, 30}});
        assertEquals(4, sweep.width());
    }

    @Test
    void theOtherLessonCasesGiveTheirRanges() {
        RangeCover.Run equal = RangeCover.byHeap(new int[][] {{1, 2, 3}, {1, 2, 3}, {1, 2, 3}});
        assertEquals(0, equal.width());
        RangeCover.Run single = RangeCover.byHeap(new int[][] {{10}, {11}});
        assertEquals(1, single.width());
        assertEquals(10, single.low());
        RangeCover.Run one = RangeCover.byHeap(new int[][] {{5, 7, 9}});
        assertEquals(0, one.width());
        assertEquals(5, one.low());
        RangeCover.Run overlap = RangeCover.byHeap(new int[][] {{1, 5, 9}, {2, 6, 10}, {3, 7, 11}});
        assertEquals(2, overlap.width());
    }

    @Test
    void bothReadingsFindTheSameWidthOnEverySmallInput() {
        for (int lists = 1; lists <= 3; lists++) {
            for (int trial = 0; trial < 60; trial++) {
                int[][] input = randomLists(new Random(trial * 31 + lists), lists, 1 + (trial % 3));
                assertEquals(RangeCover.byHeap(input).width(), RangeCover.bySweep(input).width(), describe(input));
            }
        }
    }

    @Test
    void theHeapReadingMatchesTheSmallestCoveringRange() {
        for (int lists = 2; lists <= 3; lists++) {
            for (int trial = 0; trial < 40; trial++) {
                int[][] input = randomLists(new Random(trial * 17 + lists), lists, 2 + (trial % 2));
                RangeCover.Run run = RangeCover.byHeap(input);
                int[] brute = smallest(input);
                assertEquals(brute[1] - brute[0], run.width(), describe(input));
            }
        }
    }

    @Test
    void theCountersDescribeTheHeadsTheyMoved() {
        RangeCover.Run run = RangeCover.byHeap(new int[][] {{4, 10, 15, 24, 26}, {0, 9, 12, 20}, {5, 18, 22, 30}});
        assertEquals(9, run.pops());
        assertEquals(11, run.pushes());
        assertEquals(9, run.windows());
        assertEquals(run.pops(), run.windows());
        assertEquals(run.pops() - 1 + 3, run.pushes());
    }

    @Test
    void anEmptyListHasNoRange() {
        RangeCover.Run run = RangeCover.byHeap(new int[][] {{1, 2}, {}});
        assertEquals(0, run.width());
        assertEquals(0, RangeCover.bySweep(new int[][] {{1, 2}, {}}).width());
    }

    @Test
    void fiveListsOfTwoHundredAgreeOnTheirWidth() {
        Random random = new Random(2019);
        int[][] lists = new int[5][200];
        for (int list = 0; list < lists.length; list++) {
            int value = random.nextInt(100);
            for (int i = 0; i < lists[list].length; i++) {
                value += 1 + random.nextInt(20);
                lists[list][i] = value;
            }
        }
        RangeCover.Run heap = RangeCover.byHeap(lists);
        assertEquals(heap.width(), RangeCover.bySweep(lists).width());
        assertTrue(heap.width() >= 0);
    }

    private static int[][] randomLists(Random random, int lists, int size) {
        int[][] input = new int[lists][size];
        for (int list = 0; list < lists; list++) {
            int value = random.nextInt(6);
            for (int i = 0; i < size; i++) {
                value += random.nextInt(4);
                input[list][i] = value;
            }
        }
        return input;
    }

    private static String describe(int[][] input) {
        StringBuilder text = new StringBuilder();
        for (int[] list : input) {
            text.append(java.util.Arrays.toString(list)).append(' ');
        }
        return text.toString();
    }

    private static int[] smallest(int[][] lists) {
        int lowBest = 0;
        int highBest = Integer.MAX_VALUE;
        boolean first = true;
        for (int[] list : lists) {
            for (int low : list) {
                int high = Integer.MIN_VALUE;
                boolean covers = true;
                for (int[] other : lists) {
                    int best = Integer.MAX_VALUE;
                    for (int value : other) {
                        if (value >= low && value < best) {
                            best = value;
                        }
                    }
                    if (best == Integer.MAX_VALUE) {
                        covers = false;
                        break;
                    }
                    high = Math.max(high, best);
                }
                if (covers && (first || high - low < highBest - lowBest)) {
                    lowBest = low;
                    highBest = high;
                    first = false;
                }
            }
        }
        return new int[] {lowBest, highBest};
    }
}
