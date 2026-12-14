package atlas.atgas;

/** 1184. Distance Between Bus Stops. */
public final class Q1184 {

    private Q1184() {
    }

    /** The shorter of the two ways round the ring between two stops. */
    public static int distanceBetweenBusStops(int[] distance, int start, int destination) {
        if (distance == null || distance.length == 0) {
            throw new IllegalArgumentException("a ring has at least one leg");
        }
        for (int leg : distance) {
            if (leg < 0) {
                throw new IllegalArgumentException("a leg is zero or more");
            }
        }
        int stops = distance.length;
        if (start < 0 || start >= stops || destination < 0 || destination >= stops) {
            throw new IllegalArgumentException("stop out of range");
        }
        if (start == destination) {
            return 0;
        }
        int low = Math.min(start, destination);
        int high = Math.max(start, destination);
        int arc = 0;
        int total = 0;
        for (int leg = 0; leg < stops; leg++) {
            total += distance[leg];
            if (leg >= low && leg < high) {
                arc += distance[leg];
            }
        }
        return Math.min(arc, total - arc);
    }
}
