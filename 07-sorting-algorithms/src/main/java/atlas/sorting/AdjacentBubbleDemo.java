package atlas.sorting;

import java.util.Arrays;

public final class AdjacentBubbleDemo {
    private AdjacentBubbleDemo() { }
    public static void main(String[] args) {
        int[] values = {4, 1, 3, 2};
        AdjacentBubble.Trace trace = AdjacentBubble.trace(values);
        for (AdjacentBubble.Step step : trace.steps()) System.out.println(step);
        System.out.println(trace.stats());
        System.out.println(Arrays.toString(values));
        int[] turtle = {2, 3, 4, 5, 6, 1};
        System.out.println("smallest last: " + AdjacentBubble.adaptive(turtle));
        int[] rabbit = {6, 1, 2, 3, 4, 5};
        System.out.println("largest first: " + AdjacentBubble.adaptive(rabbit));
    }
}
