package atlas.atsub;

import java.util.ArrayList;
import java.util.List;

/** Builds the submasks by taking or skipping each set bit, which is the list a walk must match. */
public final class SubOracle {

    private SubOracle() {
    }

    public static List<Integer> submasks(int mask) {
        if (mask < 0) {
            throw new IllegalArgumentException("negative mask " + mask);
        }
        List<Integer> found = new ArrayList<>();
        found.add(0);
        int bit = 1;
        while (bit != 0 && bit <= mask) {
            if ((mask & bit) != 0) {
                int size = found.size();
                for (int i = 0; i < size; i++) {
                    found.add(found.get(i) | bit);
                }
            }
            if (bit > mask / 2) {
                break;
            }
            bit <<= 1;
        }
        return found;
    }
}
