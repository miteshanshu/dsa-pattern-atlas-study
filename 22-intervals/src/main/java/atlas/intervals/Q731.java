package atlas.intervals;

import java.util.ArrayList;
import java.util.List;

/**
 * A calendar that takes a half-open booking when no point would end up covered three times.
 *
 * <p>Two lists are enough: the stretches already booked once, and the stretches already booked twice. A new
 * booking is refused when it overlaps any stretch booked twice, because that overlap would be the third cover.
 * Otherwise every stretch it overlaps in the single list becomes a stretch booked twice, which is exactly the
 * intersection of the two.</p>
 *
 * <p>Keeping the twice-booked list as the intersections of the new booking with the single list is the same merge
 * idea read as a depth: the list of doubles is the part of the calendar that is two deep.</p>
 */
public final class Q731 {

    private final List<int[]> once = new ArrayList<>();
    private final List<int[]> twice = new ArrayList<>();

    /** Books the half-open stretch when no point would be covered three times, and returns whether it was taken. */
    public boolean book(int start, int end) {
        for (int[] piece : twice) {
            if (start < piece[1] && piece[0] < end) {
                return false;
            }
        }
        for (int[] piece : once) {
            if (start < piece[1] && piece[0] < end) {
                twice.add(new int[] {Math.max(start, piece[0]), Math.min(end, piece[1])});
            }
        }
        once.add(new int[] {start, end});
        return true;
    }

    /** How many stretches are booked twice. */
    public int doubles() {
        return twice.size();
    }
}
