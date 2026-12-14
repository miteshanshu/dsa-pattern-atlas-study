package atlas.atgas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TourPracticeTest {

    /** The two ways round the ring, taken by walking every leg, used as the check on 1184. */
    private static int walked(int[] distance, int start, int destination) {
        int stops = distance.length;
        int forward = 0;
        for (int stop = start; stop != destination; stop = (stop + 1) % stops) {
            forward += distance[stop];
        }
        int total = 0;
        for (int leg : distance) {
            total += leg;
        }
        return Math.min(forward, total - forward);
    }

    @Test
    @DisplayName("1184 answers its three official examples")
    void busStopsOfficial() {
        int[] ring = {1, 2, 3, 4};
        assertEquals(1, Q1184.distanceBetweenBusStops(ring, 0, 1));
        assertEquals(3, Q1184.distanceBetweenBusStops(ring, 0, 2));
        assertEquals(4, Q1184.distanceBetweenBusStops(ring, 0, 3));
    }

    @Test
    @DisplayName("1184 answers a stop against itself, a wrapped pair and a longer ring")
    void busStopsEdges() {
        int[] ring = {1, 2, 3, 4};
        assertEquals(0, Q1184.distanceBetweenBusStops(ring, 2, 2));
        assertEquals(5, Q1184.distanceBetweenBusStops(ring, 3, 1));
        assertEquals(17, Q1184.distanceBetweenBusStops(new int[] {7, 10, 1, 12, 11, 14, 5, 0}, 7, 2));
    }

    @Test
    @DisplayName("1184 refuses an empty ring, a negative leg and a stop out of range")
    void busStopsRefusals() {
        assertThrows(IllegalArgumentException.class, () -> Q1184.distanceBetweenBusStops(null, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> Q1184.distanceBetweenBusStops(new int[0], 0, 0));
        assertThrows(IllegalArgumentException.class, () -> Q1184.distanceBetweenBusStops(new int[] {1, -2}, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> Q1184.distanceBetweenBusStops(new int[] {1, 2}, 0, 2));
        assertThrows(IllegalArgumentException.class, () -> Q1184.distanceBetweenBusStops(new int[] {1, 2}, -1, 1));
    }

    @Test
    @DisplayName("1184 agrees with walking the ring on a thousand random rings")
    void busStopsRandom() {
        Random random = new Random(1184);
        for (int trial = 0; trial < 1000; trial++) {
            int stops = 1 + random.nextInt(9);
            int[] ring = new int[stops];
            for (int leg = 0; leg < stops; leg++) {
                ring[leg] = random.nextInt(20);
            }
            int start = random.nextInt(stops);
            int destination = random.nextInt(stops);
            assertEquals(walked(ring, start, destination),
                    Q1184.distanceBetweenBusStops(ring, start, destination), "trial " + trial);
        }
    }

    @Test
    @DisplayName("1326 answers both of its official examples")
    void tapsOfficial() {
        assertEquals(1, Q1326.minTaps(5, new int[] {3, 4, 1, 1, 0, 0}));
        assertEquals(-1, Q1326.minTaps(3, new int[] {0, 0, 0, 0}));
    }

    @Test
    @DisplayName("1326 answers a garden of one unit, a single tap that covers it and a reach over gaps")
    void tapsEdges() {
        assertEquals(1, Q1326.minTaps(1, new int[] {0, 1}));
        assertEquals(1, Q1326.minTaps(1, new int[] {1, 0}));
        assertEquals(1, Q1326.minTaps(2, new int[] {1, 1, 1}));
        assertEquals(1, Q1326.minTaps(4, new int[] {0, 0, 2, 0, 0}));
        assertEquals(2, Q1326.minTaps(9, new int[] {0, 5, 0, 3, 3, 3, 1, 4, 0, 4}));
    }

    @Test
    @DisplayName("1326 refuses a short range list, a garden of no length and a negative range")
    void tapsRefusals() {
        assertThrows(IllegalArgumentException.class, () -> Q1326.minTaps(3, null));
        assertThrows(IllegalArgumentException.class, () -> Q1326.minTaps(3, new int[] {1, 1, 1}));
        assertThrows(IllegalArgumentException.class, () -> Q1326.minTaps(0, new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> Q1326.minTaps(2, new int[] {1, -1, 1}));
    }

    @Test
    @DisplayName("1326 agrees with a greedy reach computed by scanning every tap each step")
    void tapsAgreesWithASlowReach() {
        Random random = new Random(1326);
        for (int trial = 0; trial < 400; trial++) {
            int n = 1 + random.nextInt(8);
            int[] ranges = new int[n + 1];
            for (int tap = 0; tap <= n; tap++) {
                ranges[tap] = random.nextInt(4);
            }
            assertEquals(slowTaps(n, ranges), Q1326.minTaps(n, ranges), "trial " + trial);
        }
    }

    /** The same question answered by taking one tap at a time over every covered point. */
    private static int slowTaps(int n, int[] ranges) {
        int[] reach = new int[n + 1];
        for (int tap = 0; tap <= n; tap++) {
            int left = Math.max(0, tap - ranges[tap]);
            int right = Math.min(n, tap + ranges[tap]);
            reach[left] = Math.max(reach[left], right);
        }
        int taps = 0;
        int covered = 0;
        int farthest = 0;
        while (covered < n) {
            int next = farthest;
            for (int point = 0; point <= covered; point++) {
                next = Math.max(next, reach[point]);
            }
            if (next <= covered) {
                return -1;
            }
            taps++;
            farthest = next;
            covered = next;
        }
        return taps;
    }
}
