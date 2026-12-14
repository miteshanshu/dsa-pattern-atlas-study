package atlas.atmono;

import java.util.Arrays;

/** 853. Car Fleet: sort by position and keep the arrival times from the front of the road. */
public final class Q853 {
    public int carFleet(int target, int[] position, int[] speed) {
        int count = position.length;
        Integer[] order = new Integer[count];
        for (int i = 0; i < count; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> position[b] - position[a]);
        int fleets = 0;
        double slowest = 0.0;
        for (int i : order) {
            double arrival = (double) (target - position[i]) / speed[i];
            if (arrival > slowest) {
                fleets++;
                slowest = arrival;
            }
        }
        return fleets;
    }
}
