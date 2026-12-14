package atlas.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Counts the rooms a list of intervals needs, read three ways: a heap of the ends, a sweep over the starts and the
 * ends sorted apart, and a pass over the boundary events.
 *
 * <p>The heap reading sorts the intervals by their start and keeps the ends of the intervals that are still running.
 * Before an interval is admitted, every room that has already been freed comes off the heap, and the largest size the
 * heap reaches is the number of rooms the list needs.</p>
 *
 * <p>The sweep and the event pass reach the same number without a heap, which is why the row teaches all three: the
 * heap is the reading to use when the intervals arrive one at a time, and the sweep is the reading to use when the
 * whole list is in hand.</p>
 */
public final class RoomScheduling {

    private RoomScheduling() {
    }

    /** The rooms needed when a room is free at the instant its interval ends. */
    public static int minRooms(int[][] intervals) {
        int[][] byStart = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            byStart[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(byStart, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> running = new PriorityQueue<>();
        int rooms = 0;
        for (int[] interval : byStart) {
            while (!running.isEmpty() && running.peek() <= interval[0]) {
                running.poll();
            }
            running.add(interval[1]);
            rooms = Math.max(rooms, running.size());
        }
        return rooms;
    }

    /** The same count from the starts and the ends sorted apart and walked with two pointers. */
    public static int minRoomsBySweep(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int open = 0;
        int rooms = 0;
        int ended = 0;
        for (int i = 0; i < n; i++) {
            while (ended < n && ends[ended] <= starts[i]) {
                open--;
                ended++;
            }
            open++;
            rooms = Math.max(rooms, open);
        }
        return rooms;
    }

    /** The same count from the boundary events, closing before opening at a shared moment. */
    public static int minRoomsByEvents(int[][] intervals) {
        int rooms = 0;
        int open = 0;
        for (int[] event : boundaryEvents(intervals)) {
            open += event[1];
            rooms = Math.max(rooms, open);
        }
        return rooms;
    }

    /** The rooms needed when intervals that share a boundary need separate rooms. */
    public static int minRoomsClosed(int[][] intervals) {
        if (intervals.length == 0) {
            return 0;
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int[] interval : intervals) {
            low = Math.min(low, interval[0]);
            high = Math.max(high, interval[1]);
        }
        int[] slots = new int[high - low + 2];
        for (int[] interval : intervals) {
            slots[interval[0] - low]++;
            slots[interval[1] - low + 1]--;
        }
        int open = 0;
        int rooms = 0;
        for (int delta : slots) {
            open += delta;
            rooms = Math.max(rooms, open);
        }
        return rooms;
    }

    /** The earliest moment at which the most intervals are running at once. */
    public static int busiestMoment(int[][] intervals) {
        int open = 0;
        int best = 0;
        int moment = 0;
        for (int[] event : boundaryEvents(intervals)) {
            open += event[1];
            if (open > best) {
                best = open;
                moment = event[0];
            }
        }
        return moment;
    }

    private static List<int[]> boundaryEvents(int[][] intervals) {
        List<int[]> events = new ArrayList<>();
        for (int[] interval : intervals) {
            events.add(new int[] {interval[0], 1});
            events.add(new int[] {interval[1], -1});
        }
        events.sort((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        return events;
    }
}
