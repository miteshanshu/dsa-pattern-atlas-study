import java.util.Arrays;

/** Problem 1655: whether every customer can be given a quantity of equal integers taken from the values that remain. The customers are served largest first, and a value whose remaining count equals one already tried at the same step is skipped. */
public final class DistributeIntegers {
    private DistributeIntegers() { }

    public static boolean canDistribute(int[] nums, int[] quantity) {
        if (nums == null || nums.length < 1) throw new IllegalArgumentException("need at least 1 value");
        if (quantity == null || quantity.length < 1) throw new IllegalArgumentException("need at least 1 customer");
        int[] counts = new int[1001];
        for (int value : nums) {
            if (value < 1 || value > 1000) throw new IllegalArgumentException("value outside 1 to 1000");
            counts[value]++;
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
