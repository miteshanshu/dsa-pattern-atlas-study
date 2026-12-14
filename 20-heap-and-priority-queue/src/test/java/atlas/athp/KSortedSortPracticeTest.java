package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

/** The eighteenth row's practice: 264 and 1353, both a heap over the next candidates. */
class KSortedSortPracticeTest {

    @Test
    void uglyNumbersGiveTwelveAndOne() {
        assertEquals(12, Q264.nthUglyNumber(10));
        assertEquals(1, Q264.nthUglyNumber(1));
    }

    @Test
    void uglyNumbersMatchASieveOfTheSameSequence() {
        List<Long> sequence = sieve(1500);
        for (int n = 1; n <= sequence.size(); n++) {
            assertEquals((int) (long) sequence.get(n - 1), Q264.nthUglyNumber(n), "n=" + n);
        }
    }

    @Test
    void theLargestAllowedIndexStillAnswers() {
        List<Long> sequence = sieve(1690);
        assertEquals((int) (long) sequence.get(1689), Q264.nthUglyNumber(1690));
    }

    @Test
    void eventsGiveThreeAndFour() {
        assertEquals(3, Q1353.maxEvents(new int[][] {{1, 2}, {2, 3}, {3, 4}}));
        assertEquals(4, Q1353.maxEvents(new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 2}}));
    }

    @Test
    void eventsMatchTheBestDayAssignmentOnEverySmallInput() {
        for (int size = 1; size <= 3; size++) {
            int[][] events = new int[size][2];
            walk(events, 0, 4);
        }
    }

    @Test
    void oneEventIsAttendedOnce() {
        assertEquals(1, Q1353.maxEvents(new int[][] {{1, 1}}));
        assertEquals(1, Q1353.maxEvents(new int[][] {{5, 9}}));
    }

    @Test
    void overlappingEventsAreDroppedInOrderOfTheirEnd() {
        int[][] events = {{1, 4}, {4, 4}, {2, 2}, {3, 4}, {1, 1}};
        assertEquals(bestAssignment(events), Q1353.maxEvents(events));
    }

    private static List<Long> sieve(int limit) {
        long[] sequence = new long[limit];
        sequence[0] = 1;
        int two = 0;
        int three = 0;
        int five = 0;
        for (int at = 1; at < limit; at++) {
            long next = Math.min(sequence[two] * 2, Math.min(sequence[three] * 3, sequence[five] * 5));
            sequence[at] = next;
            if (next == sequence[two] * 2) {
                two++;
            }
            if (next == sequence[three] * 3) {
                three++;
            }
            if (next == sequence[five] * 5) {
                five++;
            }
        }
        List<Long> out = new ArrayList<>();
        for (long value : sequence) {
            out.add(value);
        }
        return out;
    }

    private static void walk(int[][] events, int at, int maxDay) {
        if (at == events.length) {
            assertEquals(bestAssignment(events), Q1353.maxEvents(events), Arrays.deepToString(events));
            return;
        }
        for (int start = 1; start <= maxDay; start++) {
            for (int end = start; end <= maxDay; end++) {
                events[at][0] = start;
                events[at][1] = end;
                walk(events, at + 1, maxDay);
            }
        }
    }

    private static int bestAssignment(int[][] events) {
        Map<String, Integer> memo = new HashMap<>();
        return search(events, 0, new boolean[16], memo);
    }

    private static int search(int[][] events, int at, boolean[] used, Map<String, Integer> memo) {
        if (at == events.length) {
            return 0;
        }
        String key = at + Arrays.toString(used);
        Integer seen = memo.get(key);
        if (seen != null) {
            return seen;
        }
        int best = search(events, at + 1, used, memo);
        for (int day = events[at][0]; day <= events[at][1]; day++) {
            if (used[day]) {
                continue;
            }
            used[day] = true;
            best = Math.max(best, 1 + search(events, at + 1, used, memo));
            used[day] = false;
        }
        memo.put(key, best);
        return best;
    }
}
