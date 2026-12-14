package atlas.atdailytemp;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The days to wait for a warmer day, two ways: the scan that reads forward from every day, and the decreasing stack of
 * days still waiting for a warmer one.
 */
public final class DailyTemperatures {
    private DailyTemperatures() {
    }

    /** The direct scan: from each day, read forward until a warmer day appears. */
    public static TempResult brute(int[] temperatures) {
        int n = temperatures.length;
        int[] waits = new int[n];
        int reads = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                reads++;
                if (temperatures[j] > temperatures[i]) {
                    waits[i] = j - i;
                    break;
                }
            }
        }
        return new TempResult(waits, reads, 0, 0);
    }

    /**
     * The decreasing stack: a day waits until a warmer day arrives, the days on the stack fall from the bottom to the
     * top, and every day popped by an arrival takes its wait from the distance.
     */
    public static TempResult stack(int[] temperatures) {
        int n = temperatures.length;
        int[] waits = new int[n];
        Deque<Integer> waiting = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < n; i++) {
            reads++;
            while (!waiting.isEmpty() && temperatures[waiting.peek()] < temperatures[i]) {
                int day = waiting.pop();
                waits[day] = i - day;
                pops++;
            }
            waiting.push(i);
            pushes++;
        }
        return new TempResult(waits, reads, pushes, pops);
    }
}
