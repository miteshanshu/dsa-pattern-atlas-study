package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 2402. Meeting Rooms III. */
public final class Q2402 {

    private Q2402() {
    }

    /**
     * Returns the room that hosted the most meetings when every meeting takes the free room with the
     * lowest number, and a meeting that finds no free room waits for the room that frees first.
     *
     * <p>The reading is the row's: the meetings are sorted by start time, a min heap of free room
     * numbers gives the lowest free room in one read, and a heap of busy rooms keyed by the time they
     * free and then by their number releases rooms in the order they become free.</p>
     */
    public static int mostBooked(int n, int[][] meetings) {
        int[][] byStart = meetings.clone();
        Arrays.sort(byStart, (one, other) -> Integer.compare(one[0], other[0]));
        PriorityQueue<Integer> free = new PriorityQueue<>();
        for (int room = 0; room < n; room++) {
            free.add(room);
        }
        PriorityQueue<long[]> busy = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Long.compare(one[0], other[0]);
            }
            return Long.compare(one[1], other[1]);
        });
        int[] hosted = new int[n];
        for (int[] meeting : byStart) {
            long start = meeting[0];
            long end = meeting[1];
            while (!busy.isEmpty() && busy.peek()[0] <= start) {
                free.add((int) busy.poll()[1]);
            }
            int room;
            long finish;
            if (!free.isEmpty()) {
                room = free.poll();
                finish = end;
            } else {
                long[] next = busy.poll();
                room = (int) next[1];
                finish = next[0] + (end - start);
            }
            hosted[room]++;
            busy.add(new long[] {finish, room});
        }
        int best = 0;
        for (int room = 1; room < n; room++) {
            if (hosted[room] > hosted[best]) {
                best = room;
            }
        }
        return best;
    }
}
