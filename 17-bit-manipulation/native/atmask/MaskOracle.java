package atlas.atmask;

import java.util.ArrayList;
import java.util.List;

/** Builds the subsets by taking or skipping each value, which is the count a mask walk must match. */
public final class MaskOracle {

    private MaskOracle() {
    }

    public static List<List<Integer>> enumerate(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (values.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        List<List<Integer>> subsets = new ArrayList<>();
        subsets.add(new ArrayList<>());
        for (int value : values) {
            int size = subsets.size();
            for (int i = 0; i < size; i++) {
                List<Integer> extended = new ArrayList<>(subsets.get(i));
                extended.add(value);
                subsets.add(extended);
            }
        }
        return subsets;
    }
}
