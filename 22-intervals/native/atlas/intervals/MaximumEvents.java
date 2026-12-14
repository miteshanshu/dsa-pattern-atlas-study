package atlas.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Maximum number of events: one event a day, and as many events as possible.
 *
 * <p>Sorting by start fixes the order in which events become available, and a min heap keyed by
 * end holds the ones that have started and not yet ended. Each day drops what has already ended
 * and attends the event that ends soonest, which is the choice a greedy reading has to make.
 */
public final class MaximumEvents {

    private MaximumEvents() {
    }

    /** The events as start and end pairs, sorted by start and then by end. */
    public static int[][] sortByStart(int[][] events) {
        int[][] sorted = new int[events.length][];
        for (int i = 0; i < events.length; i++) {
            sorted[i] = new int[] {events[i][0], events[i][1]};
        }
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[0]).thenComparingInt(a -> a[1]));
        return sorted;
    }

    /** How many events can be attended when one event a day may be attended. */
    public static int maxEvents(int[][] events) {
        return attendedDays(events).length;
    }

    /** The days attended, in order, when one event a day may be attended. */
    public static int[] attendedDays(int[][] events) {
        return attend(sortByStart(events), 1);
    }

    /** The days attended, in order, when up to a given number of events may be attended each day. */
    public static int[] attend(int[][] sortedByStart, int perDay) {
        PriorityQueue<Integer> ends = new PriorityQueue<>();
        List<Integer> days = new ArrayList<>();
        int day = 0;
        int next = 0;
        while (next < sortedByStart.length || !ends.isEmpty()) {
            if (ends.isEmpty()) {
                day = Math.max(day, sortedByStart[next][0]);
            }
            while (next < sortedByStart.length && sortedByStart[next][0] <= day) {
                ends.add(sortedByStart[next][1]);
                next++;
            }
            while (!ends.isEmpty() && ends.peek() < day) {
                ends.poll();
            }
            for (int taken = 0; taken < perDay && !ends.isEmpty(); taken++) {
                ends.poll();
                days.add(day);
            }
            day++;
        }
        int[] out = new int[days.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = days.get(i);
        }
        return out;
    }
}
