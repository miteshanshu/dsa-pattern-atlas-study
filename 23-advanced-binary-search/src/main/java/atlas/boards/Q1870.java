package atlas.boards;

/** 1870. Minimum Speed to Arrive on Time. */
public final class Q1870 {

    private Q1870() {
    }

    public static int minSpeedOnTime(int[] dist, double hour) {
        if (dist == null || dist.length == 0) {
            return -1;
        }
        if (dist.length - 1 >= hour) {
            return -1;
        }
        int low = 1;
        int high = 10_000_000;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arrivesBy(dist, mid, hour)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return arrivesBy(dist, low, hour) ? low : -1;
    }

    static boolean arrivesBy(int[] dist, int speed, double hour) {
        double spent = 0.0;
        for (int i = 0; i < dist.length - 1; i++) {
            spent += Math.ceil(dist[i] / (double) speed);
        }
        spent += dist[dist.length - 1] / (double) speed;
        return spent <= hour;
    }
}
