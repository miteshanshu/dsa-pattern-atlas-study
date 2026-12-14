package atlas.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** LeetCode 1943. Describe the Painting. */
public final class Q1943 {

    private Q1943() {
    }

    /**
     * Returns the finished painting as non-overlapping half-closed segments with their colour sums.
     *
     * @param segments the start, the end and the colour of every painted segment
     * @return one row per painted piece, in order along the number line
     */
    public static List<List<Long>> splitPainting(int[][] segments) {
        List<List<Long>> painting = new ArrayList<>();
        if (segments.length == 0) {
            return painting;
        }
        long[][] events = new long[segments.length * 2][2];
        for (int i = 0; i < segments.length; i++) {
            events[2 * i][0] = segments[i][0];
            events[2 * i][1] = segments[i][2];
            events[2 * i + 1][0] = segments[i][1];
            events[2 * i + 1][1] = -segments[i][2];
        }
        Arrays.sort(events, (one, other) -> Long.compare(one[0], other[0]));
        long sum = 0;
        long previous = events[0][0];
        int at = 0;
        while (at < events.length) {
            long time = events[at][0];
            if (time > previous && sum != 0) {
                painting.add(Arrays.asList(previous, time, sum));
            }
            while (at < events.length && events[at][0] == time) {
                sum += events[at][1];
                at++;
            }
            previous = time;
        }
        return painting;
    }
}
