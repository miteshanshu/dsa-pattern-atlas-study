package atlas.atstate;

import java.util.ArrayList;
import java.util.List;

/** A subset written as a mask, with the four operations that change one item at a time. */
public final class StateWalk {

    private StateWalk() {
    }

    /** Every state of a space of n items, which is every mask from zero to two to the n minus one. */
    public static List<Integer> states(int items) {
        require(items);
        List<Integer> masks = new ArrayList<>(1 << items);
        for (int mask = 0; mask < (1 << items); mask++) {
            masks.add(mask);
        }
        return masks;
    }

    public static StateStats counters(int items) {
        require(items);
        return new StateStats(1 << items, items, (1 << items) - 1);
    }

    public static int add(int mask, int item) {
        return mask | (1 << item);
    }

    public static int remove(int mask, int item) {
        return mask & ~(1 << item);
    }

    public static boolean test(int mask, int item) {
        return (mask & (1 << item)) != 0;
    }

    public static int toggle(int mask, int item) {
        return mask ^ (1 << item);
    }

    public static int count(int mask) {
        return Integer.bitCount(mask);
    }

    private static void require(int items) {
        if (items < 0) {
            throw new IllegalArgumentException("negative items " + items);
        }
        if (items > 30) {
            throw new IllegalArgumentException("too many items " + items);
        }
    }
}
