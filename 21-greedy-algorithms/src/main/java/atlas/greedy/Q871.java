package atlas.greedy;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 871. Minimum Number of Refueling Stops. */
public final class Q871 {

    private Q871() {
    }

    /**
     * Returns the fewest refuelling stops that reach the target, or minus one.
     *
     * @param target how far the destination is
     * @param startFuel the fuel the car begins with
     * @param stations the position and the fuel of every station
     * @return the fewest stops, or minus one when the target cannot be reached
     */
    public static int minRefuelStops(int target, int startFuel, int[][] stations) {
        int[][] byPosition = stations.clone();
        Arrays.sort(byPosition, (one, other) -> Integer.compare(one[0], other[0]));
        PriorityQueue<Integer> reachable = new PriorityQueue<>((one, other) -> Integer.compare(other, one));
        int position = startFuel;
        int stops = 0;
        int at = 0;
        while (position < target) {
            while (at < byPosition.length && byPosition[at][0] <= position) {
                reachable.add(byPosition[at][1]);
                at++;
            }
            if (reachable.isEmpty()) {
                return -1;
            }
            position += reachable.poll();
            stops++;
        }
        return stops;
    }

    /** Tries every set of stations and keeps the smallest that reaches the target, for small inputs. */
    public static int brute(int target, int startFuel, int[][] stations) {
        int[][] byPosition = stations.clone();
        Arrays.sort(byPosition, (one, other) -> Integer.compare(one[0], other[0]));
        int best = -1;
        for (int mask = 0; mask < (1 << byPosition.length); mask++) {
            int fuel = startFuel;
            int position = 0;
            boolean possible = true;
            for (int i = 0; i < byPosition.length && possible; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                if (position + fuel < byPosition[i][0]) {
                    possible = false;
                    break;
                }
                fuel -= byPosition[i][0] - position;
                position = byPosition[i][0];
                fuel += byPosition[i][1];
            }
            if (possible && position + fuel >= target) {
                int used = Integer.bitCount(mask);
                if (best == -1 || used < best) {
                    best = used;
                }
            }
        }
        return best;
    }
}
