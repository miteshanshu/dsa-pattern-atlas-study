package atlas.intervals;

/**
 * Prints what {@link BookingCalendar} answers on the row's cases, so every number the pages quote
 * comes from the run rather than from arithmetic done by hand.
 */
public final class BookingCalendarDemo {

    private BookingCalendarDemo() {
    }

    /** Run the demo. */
    public static void main(String[] args) {
        int[][] booked = {{10, 20}, {30, 40}};
        System.out.println("book 15-25 " + BookingCalendar.canBook(booked, new int[] {15, 25})
                + " 20-30 " + BookingCalendar.canBook(booked, new int[] {20, 30})
                + " 25-35 " + BookingCalendar.canBook(booked, new int[] {25, 35})
                + " 0-10 " + BookingCalendar.canBook(booked, new int[] {0, 10})
                + " 40-50 " + BookingCalendar.canBook(booked, new int[] {40, 50}));
        int[][] overlaps = {{1, 3}, {2, 4}, {3, 5}};
        System.out.println("sweep " + BookingCalendar.maxConcurrent(overlaps)
                + " tree " + BookingCalendar.maxConcurrentByTree(7, overlaps));
        int[][] copies = {{2, 4}, {2, 4}, {2, 4}};
        System.out.println("copies sweep " + BookingCalendar.maxConcurrent(copies)
                + " tree " + BookingCalendar.maxConcurrentByTree(6, copies));
        int[][] apart = {{1, 2}, {5, 6}};
        System.out.println("apart sweep " + BookingCalendar.maxConcurrent(apart)
                + " tree " + BookingCalendar.maxConcurrentByTree(7, apart)
                + " empty sweep " + BookingCalendar.maxConcurrent(new int[][] {})
                + " empty tree " + BookingCalendar.maxConcurrentByTree(3, new int[][] {}));
        System.out.println("q1893 " + Q1893.isCovered(new int[][] {{1, 2}, {3, 4}, {5, 6}}, 2, 5)
                + " then " + Q1893.isCovered(new int[][] {{1, 2}, {3, 4}}, 2, 5));
        System.out.println("q315 " + Q315.countSmaller(new int[] {5, 2, 6, 1})
                + " then " + Q315.countSmaller(new int[] {-1, -1}));
    }
}
