package atlas.atsub;

import java.util.ArrayList;
import java.util.List;

/** Walks every submask of a mask by subtracting one and masking again, which never leaves the mask. */
public final class SubWalk {

    private SubWalk() {
    }

    /** Every submask from the mask itself down to zero, in descending order. */
    public static List<Integer> submasks(int mask) {
        if (mask < 0) {
            throw new IllegalArgumentException("negative mask " + mask);
        }
        List<Integer> found = new ArrayList<>();
        int sub = mask;
        while (true) {
            found.add(sub);
            if (sub == 0) {
                break;
            }
            sub = (sub - 1) & mask;
        }
        return found;
    }

    /** The counters of the same walk, which are two to the bits for the count and the bits for the tests. */
    public static SubStats counters(int mask) {
        if (mask < 0) {
            throw new IllegalArgumentException("negative mask " + mask);
        }
        int bits = Integer.bitCount(mask);
        int count = 1 << bits;
        return new SubStats(count, count, bits);
    }
}
