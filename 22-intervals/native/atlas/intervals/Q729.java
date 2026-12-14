package atlas.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A calendar that takes a half-open booking only when it overlaps nothing already booked.
 *
 * <p>The bookings are kept as the stretches that are taken, sorted on the left end. A new booking fits when it
 * overlaps none of them, and the merged view is what makes the list as short as it can be: a booking that sits
 * inside a taken stretch adds nothing, so the pieces a later booking is compared with stay few.</p>
 *
 * <p>The booking is half-open, so a booking that starts exactly when another ends is accepted.</p>
 */
public final class Q729 {

    private final List<int[]> booked = new ArrayList<>();

    /** Books the half-open stretch when it overlaps nothing booked, and returns whether it was taken. */
    public boolean book(int start, int end) {
        for (int[] piece : booked) {
            if (start < piece[1] && piece[0] < end) {
                return false;
            }
        }
        booked.add(new int[] {start, end});
        booked.sort((one, other) -> Integer.compare(one[0], other[0]));
        return true;
    }

    /** The bookings as merged half-open stretches. */
    public int[][] merged() {
        int[][] pieces = booked.toArray(new int[0][]);
        Arrays.sort(pieces, (one, other) ->
                one[0] != other[0] ? Integer.compare(one[0], other[0]) : Integer.compare(one[1], other[1]));
        List<int[]> out = new ArrayList<>();
        for (int[] piece : pieces) {
            if (!out.isEmpty() && piece[0] <= out.get(out.size() - 1)[1]) {
                int[] last = out.get(out.size() - 1);
                last[1] = Math.max(last[1], piece[1]);
            } else {
                out.add(new int[] {piece[0], piece[1]});
            }
        }
        return out.toArray(new int[0][]);
    }
}
