package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the row's own class against hand cases and against marking every instant. */
class EmployeeFreeTimeTest {

    @Test
    void mergesTouchingAndOverlappingRuns() {
        assertArrayEquals(new int[][] {{1, 5}, {7, 9}},
                EmployeeFreeTime.mergeOverlaps(new int[][] {{1, 3}, {3, 5}, {7, 9}}));
        assertArrayEquals(new int[][] {{1, 4}, {5, 10}},
                EmployeeFreeTime.mergeOverlaps(new int[][] {{5, 10}, {1, 4}, {2, 3}}));
        assertArrayEquals(new int[][] {{1, 10}},
                EmployeeFreeTime.mergeOverlaps(new int[][] {{5, 10}, {1, 4}, {2, 9}}));
        assertArrayEquals(new int[][] {}, EmployeeFreeTime.mergeOverlaps(new int[][] {}));
    }

    @Test
    void kWayMergeKeepsEveryIntervalInOrder() {
        int[][][] schedules = {{{1, 3}, {6, 7}}, {{2, 4}}};
        assertArrayEquals(new int[][] {{1, 3}, {2, 4}, {6, 7}}, EmployeeFreeTime.mergeSchedules(schedules));
        assertArrayEquals(new int[][] {}, EmployeeFreeTime.mergeSchedules(new int[][][] {}));
        assertArrayEquals(new int[][] {{2, 5}},
                EmployeeFreeTime.mergeSchedules(new int[][][] {{}, {{2, 5}}, {}}));
    }

    @Test
    void freeTimeIsTheGapEveryScheduleShares() {
        assertArrayEquals(new int[][] {{4, 6}}, EmployeeFreeTime.freeTime(new int[][][] {{{1, 3}, {6, 7}}, {{2, 4}}}));
        assertArrayEquals(new int[][] {{3, 4}}, EmployeeFreeTime.freeTime(new int[][][] {{{1, 2}, {5, 6}}, {{1, 3}}, {{4, 10}}}));
        assertArrayEquals(new int[][] {{2, 4}}, EmployeeFreeTime.freeTime(new int[][][] {{{1, 2}}, {{4, 5}}}));
    }

    @Test
    void touchingAndCoveringSchedulesLeaveNoGap() {
        assertArrayEquals(new int[][] {}, EmployeeFreeTime.freeTime(new int[][][] {{{1, 3}}, {{3, 5}}}));
        assertArrayEquals(new int[][] {}, EmployeeFreeTime.freeTime(new int[][][] {{{1, 10}}, {{2, 3}, {4, 5}}}));
        assertArrayEquals(new int[][] {}, EmployeeFreeTime.freeTime(new int[][][] {{{2, 4}}, {{2, 4}}, {{2, 4}}}));
        assertArrayEquals(new int[][] {}, EmployeeFreeTime.freeTime(new int[][][] {}));
    }

    @Test
    void freeTimeLengthAddsTheGaps() {
        assertEquals(2, EmployeeFreeTime.freeTimeLength(new int[][][] {{{1, 3}, {6, 7}}, {{2, 4}}}));
        assertEquals(1, EmployeeFreeTime.freeTimeLength(new int[][][] {{{1, 2}, {5, 6}}, {{1, 3}}, {{4, 10}}}));
        assertEquals(0, EmployeeFreeTime.freeTimeLength(new int[][][] {{{1, 10}}, {{2, 3}}}));
    }

    @Test
    void busyAtCountsTheSchedulesCoveringAMoment() {
        int[][][] schedules = {{{1, 3}, {6, 7}}, {{2, 4}}};
        assertEquals(1, EmployeeFreeTime.busyAt(schedules, 1));
        assertEquals(2, EmployeeFreeTime.busyAt(schedules, 2));
        assertEquals(0, EmployeeFreeTime.busyAt(schedules, 5));
    }

    @Test
    void gapsMatchMarkingEveryInstantOnTwoHundredRandomSchedules() {
        Random random = new Random(2212);
        for (int trial = 0; trial < 200; trial++) {
            int k = 1 + random.nextInt(4);
            int[][][] schedules = new int[k][][];
            boolean[] busy = new boolean[40];
            for (int s = 0; s < k; s++) {
                int count = random.nextInt(4);
                schedules[s] = new int[count][];
                for (int i = 0; i < count; i++) {
                    int start = random.nextInt(18);
                    int end = start + 1 + random.nextInt(3);
                    schedules[s][i] = new int[] {start, end};
                    for (int t = start; t < Math.min(end, busy.length); t++) {
                        busy[t] = true;
                    }
                }
                java.util.Arrays.sort(schedules[s], java.util.Comparator.comparingInt(a -> a[0]));
            }
            int first = 0;
            while (first < busy.length && !busy[first]) {
                first++;
            }
            int last = busy.length - 1;
            while (last >= 0 && !busy[last]) {
                last--;
            }
            java.util.List<int[]> expected = new java.util.ArrayList<>();
            for (int t = first; t <= last; t++) {
                if (!busy[t]) {
                    int run = t;
                    while (t <= last && !busy[t]) {
                        t++;
                    }
                    expected.add(new int[] {run, t});
                }
            }
            int[][] want = expected.toArray(new int[0][]);
            int[][] got = EmployeeFreeTime.freeTime(schedules);
            assertArrayEquals(want, got, "trial " + trial);
            for (int[] gap : got) {
                for (int t = gap[0]; t < gap[1]; t++) {
                    if (busy[t]) {
                        throw new AssertionError("gap covers a busy instant " + t);
                    }
                }
            }
            int wantLength = 0;
            for (int[] gap : want) {
                wantLength += gap[1] - gap[0];
            }
            assertEquals(wantLength, EmployeeFreeTime.freeTimeLength(schedules));
        }
    }
}
