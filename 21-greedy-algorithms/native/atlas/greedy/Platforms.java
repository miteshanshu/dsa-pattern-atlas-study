package atlas.greedy;

import java.util.Arrays;

/**
 * Finds the fewest platforms a station needs for a timetable, and how many intervals are open at once.
 *
 * <p>Every train holds one platform from its arrival until its departure, so the answer is the
 * largest number of trains present at the same instant. Sorting the arrival times and the departure
 * times apart and sweeping them with two pointers gives that number without ever pairing a train
 * with a platform: the next arrival either takes a new platform or the earliest departure frees
 * one.</p>
 *
 * <p>The comparison at equal times is the whole question. The plain reading handles an arrival that
 * falls at the same instant as a departure first, so the two trains need two platforms; the handover
 * reading lets the departing train free its platform first, so they need one. A statement has to be
 * read to see which of the two it asks for.</p>
 */
public final class Platforms {

    private Platforms() {
    }

    /** The platforms needed and how many steps the reading took. */
    public static final class Run {

        private final int platforms;
        private final int steps;

        Run(int platforms, int steps) {
            this.platforms = platforms;
            this.steps = steps;
        }

        /** The fewest platforms that hold the timetable. */
        public int platforms() {
            return platforms;
        }

        /** How many times the reading moved a pointer or applied an event. */
        public int steps() {
            return steps;
        }
    }

    /** Sorts both endpoint lists and sweeps them, taking an arrival before a departure at a tie. */
    public static Run byTwoPointers(int[] arrivals, int[] departures) {
        int[] sortedArrivals = arrivals.clone();
        int[] sortedDepartures = departures.clone();
        Arrays.sort(sortedArrivals);
        Arrays.sort(sortedDepartures);
        int next = 0;
        int leaving = 0;
        int platforms = 0;
        int best = 0;
        int steps = 0;
        while (next < sortedArrivals.length) {
            steps++;
            if (leaving < sortedDepartures.length && sortedDepartures[leaving] < sortedArrivals[next]) {
                platforms--;
                leaving++;
            } else {
                platforms++;
                if (platforms > best) {
                    best = platforms;
                }
                next++;
            }
        }
        return new Run(best, steps);
    }

    /** The same sweep with the departing train handled first at a tie, so it frees its platform. */
    public static Run byHandover(int[] arrivals, int[] departures) {
        int[] sortedArrivals = arrivals.clone();
        int[] sortedDepartures = departures.clone();
        Arrays.sort(sortedArrivals);
        Arrays.sort(sortedDepartures);
        int next = 0;
        int leaving = 0;
        int platforms = 0;
        int best = 0;
        int steps = 0;
        while (next < sortedArrivals.length) {
            steps++;
            if (leaving < sortedDepartures.length && sortedDepartures[leaving] <= sortedArrivals[next]) {
                platforms--;
                leaving++;
            } else {
                platforms++;
                if (platforms > best) {
                    best = platforms;
                }
                next++;
            }
        }
        return new Run(best, steps);
    }

    /** Builds one event per endpoint and takes the largest running count, arrivals first at a tie. */
    public static Run byEvents(int[] arrivals, int[] departures) {
        int[][] events = new int[arrivals.length * 2][2];
        for (int i = 0; i < arrivals.length; i++) {
            events[2 * i][0] = arrivals[i];
            events[2 * i][1] = 1;
            events[2 * i + 1][0] = departures[i];
            events[2 * i + 1][1] = -1;
        }
        Arrays.sort(events, (one, other) -> one[0] != other[0]
                ? Integer.compare(one[0], other[0])
                : Integer.compare(other[1], one[1]));
        int open = 0;
        int best = 0;
        int steps = 0;
        for (int[] event : events) {
            steps++;
            open += event[1];
            if (open > best) {
                best = open;
            }
        }
        return new Run(best, steps);
    }

    /** Marks every arrival and the instant after every departure, then reads the prefix sum. */
    public static Run byBuckets(int[] arrivals, int[] departures, int lastTime) {
        int[] delta = new int[lastTime + 2];
        for (int i = 0; i < arrivals.length; i++) {
            delta[arrivals[i]]++;
            delta[departures[i] + 1]--;
        }
        int open = 0;
        int best = 0;
        int steps = 0;
        for (int time = 0; time <= lastTime; time++) {
            steps++;
            open += delta[time];
            if (open > best) {
                best = open;
            }
        }
        return new Run(best, steps);
    }

    /** Counts the trains present at every arrival instant and keeps the largest count. */
    public static int brute(int[] arrivals, int[] departures) {
        int best = 0;
        for (int arrival : arrivals) {
            int here = 0;
            for (int i = 0; i < arrivals.length; i++) {
                if (arrivals[i] <= arrival && departures[i] >= arrival) {
                    here++;
                }
            }
            if (here > best) {
                best = here;
            }
        }
        return best;
    }

    /** The same count under the handover convention, where a train leaving at the instant is gone. */
    public static int bruteHandover(int[] arrivals, int[] departures) {
        int best = 0;
        for (int arrival : arrivals) {
            int here = 0;
            for (int i = 0; i < arrivals.length; i++) {
                if (arrivals[i] <= arrival && departures[i] > arrival) {
                    here++;
                }
            }
            if (here > best) {
                best = here;
            }
        }
        return best;
    }
}
