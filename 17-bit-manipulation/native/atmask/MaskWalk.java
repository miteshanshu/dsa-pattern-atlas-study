package atlas.atmask;

import java.util.ArrayList;
import java.util.List;

/** Enumerates every subset of a small array by counting masks from zero up to two to the length. */
public final class MaskWalk {

    private MaskWalk() {
    }

    /** One mask per subset: bit i set means the subset takes the value at index i. */
    public static List<List<Integer>> enumerate(int[] values) {
        require(values);
        int masks = 1 << values.length;
        List<List<Integer>> subsets = new ArrayList<>(masks);
        for (int mask = 0; mask < masks; mask++) {
            List<Integer> subset = new ArrayList<>();
            for (int index = 0; index < values.length; index++) {
                if ((mask & (1 << index)) != 0) {
                    subset.add(values[index]);
                }
            }
            subsets.add(subset);
        }
        return subsets;
    }

    /** The counters of the same walk, without building the subsets. */
    public static MaskStats counters(int length) {
        if (length < 0) {
            throw new IllegalArgumentException("negative length " + length);
        }
        if (length > 30) {
            throw new IllegalArgumentException("length too large " + length);
        }
        int masks = 1 << length;
        int touched = length * (masks / 2);
        return new MaskStats(masks, masks * length, touched);
    }

    /** The sum of every subset's XOR, which is the OR of the values shifted by one place per free value. */
    public static int xorTotal(int[] values) {
        require(values);
        int or = 0;
        for (int value : values) {
            or |= value;
        }
        return or << (values.length - 1);
    }

    private static void require(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (values.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        if (values.length > 30) {
            throw new IllegalArgumentException("length too large " + values.length);
        }
    }
}
