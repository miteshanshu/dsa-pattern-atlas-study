package atlas.intervals;

import java.util.Arrays;

/**
 * Counts the platforms a timetable needs by turning every train into two boundary events and reading the largest
 * count, and reads the same number by walking the two sorted lists with one pointer each.
 *
 * <p>A train holds a platform from its arrival until its departure, so the count changes only at those two instants.
 * Written as events, an arrival adds one and a departure takes one away, and the answer is the largest count the pass
 * reaches.</p>
 *
 * <p>The tie rule is the whole question at a shared instant: a departure frees its platform before an arrival takes
 * one, so a train leaving as another arrives needs no second platform. The row reads both rules so the difference is
 * visible rather than assumed.</p>
 */
public final class PlatformEvents {

    private PlatformEvents() {
    }

    /** The platforms needed, with a departure freeing its platform before an arrival at the same instant. */
    public static int minPlatformsByEvents(int[] arrivals, int[] departures) {
        int platforms = 0;
        int standing = 0;
        for (int[] event : events(arrivals, departures, true)) {
            standing += event[1];
            platforms = Math.max(platforms, standing);
        }
        return platforms;
    }

    /** The same count with an arrival taking its platform first at a shared instant. */
    public static int minPlatformsByEventsArrivalFirst(int[] arrivals, int[] departures) {
        int platforms = 0;
        int standing = 0;
        for (int[] event : events(arrivals, departures, false)) {
            standing += event[1];
            platforms = Math.max(platforms, standing);
        }
        return platforms;
    }

    /** The same count by walking the arrivals and the departures, sorted apart, with one pointer each and the handover rule. */
    public static int minPlatformsByPointers(int[] arrivals, int[] departures) {
        int[] byArrival = arrivals.clone();
        int[] byDeparture = departures.clone();
        Arrays.sort(byArrival);
        Arrays.sort(byDeparture);
        int standing = 0;
        int platforms = 0;
        int left = 0;
        for (int next = 0; next < byArrival.length; next++) {
            while (left < byDeparture.length && byDeparture[left] <= byArrival[next]) {
                standing--;
                left++;
            }
            standing++;
            platforms = Math.max(platforms, standing);
        }
        return platforms;
    }

    /** The platforms needed when intervals that share an instant need separate platforms. */
    public static int minPlatformsClosed(int[][] intervals) {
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
        int standing = 0;
        int platforms = 0;
        for (int delta : slots) {
            standing += delta;
            platforms = Math.max(platforms, standing);
        }
        return platforms;
    }

    /** The earliest instant at which the most trains are standing, with the handover rule. */
    public static int busiestMoment(int[] arrivals, int[] departures) {
        int standing = 0;
        int best = 0;
        int moment = 0;
        for (int[] event : events(arrivals, departures, true)) {
            standing += event[1];
            if (standing > best) {
                best = standing;
                moment = event[0];
            }
        }
        return moment;
    }

    private static int[][] events(int[] arrivals, int[] departures, boolean departureFirst) {
        int[][] events = new int[arrivals.length + departures.length][];
        for (int i = 0; i < arrivals.length; i++) {
            events[i] = new int[] {arrivals[i], 1};
        }
        for (int i = 0; i < departures.length; i++) {
            events[arrivals.length + i] = new int[] {departures[i], -1};
        }
        if (departureFirst) {
            Arrays.sort(events, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        } else {
            Arrays.sort(events, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
        }
        return events;
    }
}
