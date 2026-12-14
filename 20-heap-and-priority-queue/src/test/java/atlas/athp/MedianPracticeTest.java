package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings of the thirteenth row. */
class MedianPracticeTest {

    @Test
    void theFinderAnswersAfterEveryAdd() {
        Q295 finder = new Q295();
        finder.addNum(1);
        assertEquals(1.0, finder.findMedian(), 1e-9);
        finder.addNum(2);
        assertEquals(1.5, finder.findMedian(), 1e-9);
        finder.addNum(3);
        assertEquals(2.0, finder.findMedian(), 1e-9);
        finder.addNum(4);
        assertEquals(2.5, finder.findMedian(), 1e-9);
        finder.addNum(5);
        assertEquals(3.0, finder.findMedian(), 1e-9);
    }

    @Test
    void aPairOfValuesHasTheMeanAsItsMedian() {
        Q295 finder = new Q295();
        finder.addNum(2);
        finder.addNum(3);
        assertEquals(2.5, finder.findMedian(), 1e-9);
    }

    @Test
    void theFinderMatchesTheSortedMiddleOnRandomInput() {
        Random random = new Random(295);
        for (int trial = 0; trial < 100; trial++) {
            Q295 finder = new Q295();
            int[] values = new int[1 + random.nextInt(20)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(50);
                finder.addNum(values[i]);
                int[] sofar = Arrays.copyOf(values, i + 1);
                Arrays.sort(sofar);
                double expected = sofar.length % 2 == 1
                        ? sofar[sofar.length / 2]
                        : (sofar[sofar.length / 2 - 1] + sofar[sofar.length / 2]) / 2.0;
                assertEquals(expected, finder.findMedian(), 1e-9, "trial " + trial + " at " + i);
            }
        }
    }

    @Test
    void theFirstServersExample() {
        assertArrayEquals(new int[] {2, 2, 0, 2, 1, 2},
                Q1882.assignTasks(new int[] {3, 3, 2}, new int[] {1, 2, 3, 2, 1, 2}));
    }

    @Test
    void theSecondServersExample() {
        assertArrayEquals(new int[] {1, 4, 1, 4, 1, 3, 2},
                Q1882.assignTasks(new int[] {5, 1, 4, 3, 2}, new int[] {2, 1, 2, 4, 5, 2, 1}));
    }

    @Test
    void oneServerTakesEveryTaskInTurn() {
        assertArrayEquals(new int[] {0, 0}, Q1882.assignTasks(new int[] {1}, new int[] {4, 1}));
    }

    @Test
    void theServersMatchAScanOfEveryServer() {
        Random random = new Random(1882);
        for (int trial = 0; trial < 200; trial++) {
            int count = 1 + random.nextInt(4);
            int[] servers = new int[count];
            for (int i = 0; i < count; i++) {
                servers[i] = 1 + random.nextInt(5);
            }
            int[] tasks = new int[1 + random.nextInt(6)];
            for (int i = 0; i < tasks.length; i++) {
                tasks[i] = 1 + random.nextInt(5);
            }
            assertArrayEquals(scan(servers, tasks), Q1882.assignTasks(servers, tasks), "trial " + trial);
        }
    }

    /** The same rule with no heap at all: scan every server for the best free one. */
    private static int[] scan(int[] servers, int[] tasks) {
        int[] freeAt = new int[servers.length];
        int[] answer = new int[tasks.length];
        long time = 0;
        for (int i = 0; i < tasks.length; i++) {
            int best = -1;
            for (int s = 0; s < servers.length; s++) {
                if (freeAt[s] <= time
                        && (best == -1 || servers[s] < servers[best]
                        || (servers[s] == servers[best] && s < best))) {
                    best = s;
                }
            }
            if (best == -1) {
                long earliest = Long.MAX_VALUE;
                for (int s = 0; s < servers.length; s++) {
                    earliest = Math.min(earliest, freeAt[s]);
                }
                time = Math.max(time, earliest);
                for (int s = 0; s < servers.length; s++) {
                    if (freeAt[s] <= time
                            && (best == -1 || servers[s] < servers[best]
                            || (servers[s] == servers[best] && s < best))) {
                        best = s;
                    }
                }
            }
            answer[i] = best;
            freeAt[best] = (int) (time + tasks[i]);
            time++;
        }
        return answer;
    }
}
