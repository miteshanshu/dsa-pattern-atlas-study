package atlas.intervals;

/**
 * Decides whether two events share a moment, reading each event as a start and an end.
 *
 * <p>Times are given as HH:MM strings, so the first job is to turn each one into a number of minutes: hours times
 * sixty plus minutes. Two closed intervals share a moment exactly when the later start is not past the earlier
 * end, which is the whole test.</p>
 *
 * <p>Trying both orderings of the two events is the check.</p>
 */
public final class Q2446 {

    private Q2446() {
    }

    /** Whether the two events share at least one moment. */
    public static boolean haveConflict(String[] event1, String[] event2) {
        int startOne = minutes(event1[0]);
        int endOne = minutes(event1[1]);
        int startTwo = minutes(event2[0]);
        int endTwo = minutes(event2[1]);
        return Math.max(startOne, startTwo) <= Math.min(endOne, endTwo);
    }

    /** The same answer, by walking the minutes of the earlier event. */
    public static boolean brute(String[] event1, String[] event2) {
        int startOne = minutes(event1[0]);
        int endOne = minutes(event1[1]);
        int startTwo = minutes(event2[0]);
        int endTwo = minutes(event2[1]);
        for (int minute = startOne; minute <= endOne; minute++) {
            if (minute >= startTwo && minute <= endTwo) {
                return true;
            }
        }
        return false;
    }

    /** Minutes since midnight for an HH:MM time. */
    static int minutes(String time) {
        return Integer.parseInt(time.substring(0, 2)) * 60 + Integer.parseInt(time.substring(3, 5));
    }
}
