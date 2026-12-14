package atlas.intervals;

import java.util.Arrays;

/**
 * Prints what {@link MaximumEvents} answers on the row's cases, so every number the pages quote
 * comes from the run rather than from arithmetic done by hand.
 */
public final class MaximumEventsDemo {

    private MaximumEventsDemo() {
    }

    private static void show(String name, int[][] events) {
        System.out.println(name + " max " + MaximumEvents.maxEvents(events)
                + " days " + Arrays.toString(MaximumEvents.attendedDays(events))
                + " twoPerDay " + MaximumEvents.attend(MaximumEvents.sortByStart(events), 2).length);
    }

    /** Run the demo. */
    public static void main(String[] args) {
        show("lesson", new int[][] {{1, 2}, {2, 3}, {3, 4}});
        show("copies", new int[][] {{1, 2}, {1, 2}, {1, 2}});
        show("single", new int[][] {{1, 1}});
        show("late", new int[][] {{1, 10}, {2, 2}, {3, 3}});
        show("crowded", new int[][] {{1, 2}, {1, 2}, {1, 5}, {2, 3}});
        show("apart", new int[][] {{1, 1}, {5, 5}});
        show("empty", new int[][] {});
        System.out.println("q215 " + Q215.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2)
                + " then " + Q215.findKthLargest(new int[] {3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
        System.out.println("q1046 " + Q1046.lastStoneWeight(new int[] {2, 7, 4, 1, 8, 1})
                + " then " + Q1046.lastStoneWeight(new int[] {1, 1}));
    }
}
