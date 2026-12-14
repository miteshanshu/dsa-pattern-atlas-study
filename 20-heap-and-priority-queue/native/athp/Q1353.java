package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 1353. Maximum Number of Events That Can Be Attended. */
public final class Q1353 {

    private Q1353() {
    }

    /**
     * Returns how many events can be attended when one event may be attended on any day between its
     * start and its end and only one event fits on a day.
     *
     * <p>The reading is the row's with the heap holding the events that are open today: the days are
     * walked in order, every event that has started joins a min heap keyed by its end day, the events
     * that have already ended are dropped, and the event that ends soonest is the one attended today,
     * because it has the least room left.</p>
     */
    public static int maxEvents(int[][] events) {
        int[][] byStart = events.clone();
        Arrays.sort(byStart, (one, other) -> Integer.compare(one[0], other[0]));
        PriorityQueue<Integer> open = new PriorityQueue<>();
        int day = 0;
        int attended = 0;
        int at = 0;
        while (at < byStart.length || !open.isEmpty()) {
            if (open.isEmpty()) {
                day = Math.max(day, byStart[at][0]);
            }
            while (at < byStart.length && byStart[at][0] <= day) {
                open.add(byStart[at][1]);
                at++;
            }
            while (!open.isEmpty() && open.peek() < day) {
                open.poll();
            }
            if (!open.isEmpty()) {
                open.poll();
                attended++;
            }
            day++;
        }
        return attended;
    }
}
