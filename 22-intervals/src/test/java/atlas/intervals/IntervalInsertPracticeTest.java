package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalInsertPracticeTest {

    @Test
    void q436FirstOfficialExample() {
        assertArrayEquals(new int[] {-1}, Q436.rightInterval(new int[][] {{1, 2}}));
    }

    @Test
    void q436SecondOfficialExample() {
        assertArrayEquals(new int[] {-1, 0, 1}, Q436.rightInterval(new int[][] {{3, 4}, {2, 3}, {1, 2}}));
    }

    @Test
    void q436ThirdOfficialExample() {
        assertArrayEquals(new int[] {-1, 2, -1}, Q436.rightInterval(new int[][] {{1, 4}, {2, 3}, {3, 4}}));
    }

    @Test
    void q436AnswersWithTheOriginalIndex() {
        assertArrayEquals(new int[] {2, 0, -1}, Q436.rightInterval(new int[][] {{2, 3}, {1, 2}, {5, 6}}));
    }

    @Test
    void q436BruteReadingAgreesOnTwoHundredCases() {
        Random random = new Random(2204);
        for (int i = 0; i < 200; i++) {
            int[][] intervals = randomCases(random);
            assertArrayEquals(Q436.rightIntervalBrute(intervals), Q436.rightInterval(intervals));
        }
    }

    @Test
    void q228FirstOfficialExample() {
        assertArrayEquals(new String[] {"0->2", "4->5", "7"}, Q228.summaryRanges(new int[] {0, 1, 2, 4, 5, 7}));
    }

    @Test
    void q228SecondOfficialExample() {
        assertArrayEquals(new String[] {"0", "2->4", "6", "8->9"},
                Q228.summaryRanges(new int[] {0, 2, 3, 4, 6, 8, 9}));
    }

    @Test
    void q228EmptyListHasNoRuns() {
        assertArrayEquals(new String[] {}, Q228.summaryRanges(new int[] {}));
    }

    @Test
    void q228SingleValueIsItsOwnRun() {
        assertArrayEquals(new String[] {"5"}, Q228.summaryRanges(new int[] {5}));
    }

    @Test
    void q228RunsDoNotBridgeAGap() {
        assertArrayEquals(new String[] {"1", "3"}, Q228.summaryRanges(new int[] {1, 3}));
    }

    @Test
    void q228TheWholeListIsOneRun() {
        assertArrayEquals(new String[] {"-2->1"}, Q228.summaryRanges(new int[] {-2, -1, 0, 1}));
    }

    private static int[][] randomCases(Random random) {
        int count = 1 + random.nextInt(5);
        int[][] cases = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(12);
            cases[i] = new int[] {start, start + random.nextInt(4)};
        }
        return cases;
    }
}
