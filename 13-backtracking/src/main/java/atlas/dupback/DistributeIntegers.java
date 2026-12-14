package atlas.dupback;

import java.util.Arrays;

/** Problem 1655: whether every customer can be given a quantity of equal integers taken from the values that remain. The customers are served largest first, and a value whose remaining count equals one already tried at the same step is skipped. */
public final class DistributeIntegers {
    private DistributeIntegers() { }

    /** The most values accepted by the official constraints. */
    public static final int LIMIT = 100_000;

    public static boolean canDistribute(int[] nums, int[] quantity) {
        if (nums == null || nums.length < 1 || nums.length > LIMIT) throw new IllegalArgumentException("need 1 to 100000 values");
        if (quantity == null || quantity.length < 1 || quantity.length > 10) throw new IllegalArgumentException("need 1 to 10 customers");
        int[] counts = new int[1001];
        for (int value : nums) {
            if (value < 1 || value > 1000) throw new IllegalArgumentException("value outside 1 to 1000");
            counts[value]++;
        }
        for (int want : quantity) {
            if (want < 1 || want > 100_000) throw new IllegalArgumentException("quantity outside 1 to 100000");
        }
        int[] bins = new int[1000];
        int size = 0;
        for (int value = 1; value <= 1000; value++) if (counts[value] > 0) bins[size++] = counts[value];
        int[] need = quantity.clone();
        Arrays.sort(need);
        for (int i = 0; i < need.length / 2; i++) {
            int swap = need[i];
            need[i] = need[need.length - 1 - i];
            need[need.length - 1 - i] = swap;
        }
        long left = 0;
        for (int i = 0; i < size; i++) left += bins[i];
        long wanted = 0;
        for (int want : need) wanted += want;
        if (wanted > left) return false;
        return assign(bins, size, need, 0);
    }

    private static boolean assign(int[] bins, int size, int[] need, int index) {
        if (index == need.length) return true;
        int previous = -1;
        for (int b = 0; b < size; b++) {
            if (bins[b] < need[index]) continue;
            if (bins[b] == previous) continue;
            previous = bins[b];
            bins[b] -= need[index];
            if (assign(bins, size, need, index + 1)) {
                bins[b] += need[index];
                return true;
            }
            bins[b] += need[index];
        }
        return false;
    }
}
