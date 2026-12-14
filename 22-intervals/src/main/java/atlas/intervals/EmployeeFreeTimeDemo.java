package atlas.intervals;

import java.util.Arrays;

/**
 * Prints what {@link EmployeeFreeTime} answers on the row's cases, so every number the pages
 * quote comes from the run rather than from arithmetic done by hand.
 */
public final class EmployeeFreeTimeDemo {

    private EmployeeFreeTimeDemo() {
    }

    private static String gaps(int[][] gaps) {
        if (gaps.length == 0) {
            return "none";
        }
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < gaps.length; i++) {
            if (i > 0) {
                out.append(' ');
            }
            out.append(gaps[i][0]).append('-').append(gaps[i][1]);
        }
        return out.toString();
    }

    private static void show(String name, int[][][] schedules, int moment) {
        int[][] merged = EmployeeFreeTime.mergeSchedules(schedules);
        int[][] gaps = EmployeeFreeTime.freeTime(schedules);
        System.out.println(name + " merged " + merged.length
                + " gaps " + gaps(gaps)
                + " length " + EmployeeFreeTime.freeTimeLength(schedules)
                + " busyAt" + moment + " " + EmployeeFreeTime.busyAt(schedules, moment));
    }

    /** Run the demo. */
    public static void main(String[] args) {
        show("lesson", new int[][][] {{{1, 3}, {6, 7}}, {{2, 4}}}, 2);
        show("three", new int[][][] {{{1, 2}, {5, 6}}, {{1, 3}}, {{4, 10}}}, 5);
        show("touching", new int[][][] {{{1, 3}}, {{3, 5}}}, 3);
        show("apart", new int[][][] {{{1, 2}}, {{4, 5}}}, 4);
        show("copies", new int[][][] {{{2, 4}}, {{2, 4}}, {{2, 4}}}, 3);
        show("nested", new int[][][] {{{1, 10}}, {{2, 3}, {4, 5}}}, 4);
        show("empty", new int[][][] {}, 0);
        System.out.println("overlaps " + gaps(EmployeeFreeTime.mergeOverlaps(new int[][] {{1, 3}, {3, 5}, {7, 9}})));
        System.out.println("q23 " + Arrays.toString(Q23.toArray(Q23.mergeKLists(new Q23.ListNode[] {
                Q23.of(1, 4, 5), Q23.of(1, 3, 4), Q23.of(2, 6)}))));
        Q352 ranges = new Q352();
        for (int value : new int[] {1, 3, 7, 2, 6}) {
            ranges.addNum(value);
        }
        StringBuilder stream = new StringBuilder();
        for (int[] interval : ranges.getIntervals()) {
            stream.append(interval[0]).append('-').append(interval[1]).append(' ');
        }
        System.out.println("q352 " + stream.toString().trim());
    }
}
