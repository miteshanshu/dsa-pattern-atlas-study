package atlas.intervals;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the maximum-concurrent-events row's ledger records. */
public final class ConcurrentEventsDemo {

    private ConcurrentEventsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[][] lesson = {{1, 4}, {2, 6}, {5, 8}, {7, 10}};
        show("lesson", lesson);

        show("touching", new int[][] {{1, 3}, {3, 5}});
        show("apart", new int[][] {{1, 2}, {4, 5}});
        show("copies", new int[][] {{2, 4}, {2, 4}, {2, 4}});
        show("nested", new int[][] {{1, 10}, {2, 3}, {4, 5}});
        show("empty", new int[0][]);

        System.out.println("q121 first " + Q121.maxProfit(new int[] {7, 1, 5, 3, 6, 4}));
        System.out.println("q121 second " + Q121.maxProfit(new int[] {7, 6, 4, 3, 1}));
        System.out.println("q53 first " + Q53.maxSubArray(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        System.out.println("q53 second " + Q53.maxSubArray(new int[] {1}));

        Random random = new Random(2211);
        int agree = 0;
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomEvents(random);
            if (ConcurrentEvents.maxConcurrent(cases) == markedMax(cases)) {
                agree++;
            }
        }
        System.out.println("two hundred cases agree " + agree);
    }

    private static void show(String name, int[][] events) {
        System.out.println(name + " max " + ConcurrentEvents.maxConcurrent(events)
                + " at " + ConcurrentEvents.maxConcurrentMoment(events)
                + " firstTwo " + ConcurrentEvents.firstMomentReaching(events, 2)
                + " counts " + Arrays.toString(ConcurrentEvents.countsPerInstant(events)));
    }

    private static int markedMax(int[][] events) {
        if (events.length == 0) {
            return 0;
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int[] event : events) {
            low = Math.min(low, event[0]);
            high = Math.max(high, event[1]);
        }
        int best = 0;
        for (int moment = low; moment <= high; moment++) {
            int running = 0;
            for (int[] event : events) {
                if (event[0] <= moment && moment < event[1]) {
                    running++;
                }
            }
            best = Math.max(best, running);
        }
        return best;
    }

    private static int[][] randomEvents(Random random) {
        int count = random.nextInt(5);
        int[][] events = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(8);
            events[i] = new int[] {start, start + 1 + random.nextInt(3)};
        }
        return events;
    }
}
