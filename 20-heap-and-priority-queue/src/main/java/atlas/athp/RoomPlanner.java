package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Counts how many rooms a list of meetings needs when a room freed at a time can be used again at
 * that same time.
 *
 * <p>Two readings answer it. The first sorts the meetings by their start and keeps a min heap of the
 * times the rooms in use become free: every room whose end is at or before the new start is freed
 * first, and the size of the heap after the push is how many rooms are in use at that moment, so the
 * largest size is the answer. The second sorts the starts and the ends on their own and sweeps both
 * with two pointers, adding one room at every start and taking one away at every end already
 * reached, which needs no heap at all.</p>
 */
public final class RoomPlanner {

    private RoomPlanner() {
    }

    /** The rooms needed together with what the reading counted. */
    public static final class Run {

        private final int rooms;
        private final int pushes;
        private final int pops;
        private final int moves;

        Run(int rooms, int pushes, int pops, int moves) {
            this.rooms = rooms;
            this.pushes = pushes;
            this.pops = pops;
            this.moves = moves;
        }

        /** The largest number of meetings in a room at one moment. */
        public int rooms() {
            return rooms;
        }

        /** How many meetings went into the heap. */
        public int pushes() {
            return pushes;
        }

        /** How many rooms were freed from the heap. */
        public int pops() {
            return pops;
        }

        /** How many starts and ends the sweep looked at. */
        public int moves() {
            return moves;
        }
    }

    /** Sorts the meetings by start and frees every room whose end has been reached. */
    public static Run byHeap(int[][] meetings) {
        int[][] byStart = meetings.clone();
        Arrays.sort(byStart, (one, other) -> Integer.compare(one[0], other[0]));
        PriorityQueue<Integer> busy = new PriorityQueue<>();
        int pushes = 0;
        int pops = 0;
        int rooms = 0;
        for (int[] meeting : byStart) {
            while (!busy.isEmpty() && busy.peek() <= meeting[0]) {
                busy.poll();
                pops++;
            }
            busy.add(meeting[1]);
            pushes++;
            rooms = Math.max(rooms, busy.size());
        }
        return new Run(rooms, pushes, pops, 0);
    }

    /** Sorts the starts and the ends apart and sweeps both with two pointers. */
    public static Run bySweep(int[][] meetings) {
        int n = meetings.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = meetings[i][0];
            ends[i] = meetings[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int inUse = 0;
        int rooms = 0;
        int moves = 0;
        int at = 0;
        for (int i = 0; i < n; i++) {
            while (at < n && ends[at] <= starts[i]) {
                inUse--;
                at++;
                moves++;
            }
            inUse++;
            moves++;
            rooms = Math.max(rooms, inUse);
        }
        return new Run(rooms, 0, 0, moves);
    }
}
