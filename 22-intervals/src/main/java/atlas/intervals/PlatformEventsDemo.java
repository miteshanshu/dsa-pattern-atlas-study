package atlas.intervals;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the minimum-platforms row's ledger records. */
public final class PlatformEventsDemo {

    private PlatformEventsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] arrivals = {900, 940, 950, 1100, 1500, 1800};
        int[] departures = {910, 1200, 1120, 1130, 1900, 2000};
        show("lesson", arrivals, departures);

        int[] touchingArrivals = {1000, 1030};
        int[] touchingDepartures = {1030, 1100};
        show("touching", touchingArrivals, touchingDepartures);

        int[] apartArrivals = {900, 1200};
        int[] apartDepartures = {1000, 1300};
        show("apart", apartArrivals, apartDepartures);

        int[] copiesArrivals = {800, 800, 800};
        int[] copiesDepartures = {900, 900, 900};
        show("copies", copiesArrivals, copiesDepartures);

        show("empty", new int[0], new int[0]);

        System.out.println("q88 first " + merged(new int[] {1, 2, 3, 0, 0, 0}, 3, new int[] {2, 5, 6}, 3));
        System.out.println("q88 second " + merged(new int[] {1}, 1, new int[0], 0));
        System.out.println("q977 first " + Arrays.toString(Q977.sortedSquares(new int[] {-4, -1, 0, 3, 10})));
        System.out.println("q977 second " + Arrays.toString(Q977.sortedSquares(new int[] {-7, -3, 2, 3, 11})));

        Random random = new Random(2208);
        int agree = 0;
        for (int i = 0; i < 200; i++) {
            int[] a = new int[random.nextInt(5)];
            int[] d = new int[a.length];
            for (int j = 0; j < a.length; j++) {
                a[j] = random.nextInt(10);
                d[j] = a[j] + 1 + random.nextInt(3);
            }
            int byEvents = PlatformEvents.minPlatformsByEvents(a, d);
            if (byEvents == PlatformEvents.minPlatformsByPointers(a, d)
                    && PlatformEvents.minPlatformsByEventsArrivalFirst(a, d) >= byEvents) {
                agree++;
            }
        }
        System.out.println("two hundred cases agree " + agree);
    }

    private static String merged(int[] nums1, int m, int[] nums2, int n) {
        Q88.merge(nums1, m, nums2, n);
        return Arrays.toString(nums1);
    }

    private static void show(String name, int[] arrivals, int[] departures) {
        System.out.println(name + " platforms " + PlatformEvents.minPlatformsByEvents(arrivals, departures)
                + " arrivalFirst " + PlatformEvents.minPlatformsByEventsArrivalFirst(arrivals, departures)
                + " pointers " + PlatformEvents.minPlatformsByPointers(arrivals, departures)
                + " busiest " + PlatformEvents.busiestMoment(arrivals, departures));
    }

}
