package atlas.athp;

import java.util.PriorityQueue;

/** LeetCode 2233. Maximum Product After K Increments. */
public final class Q2233 {

    private static final int MOD = 1_000_000_007;

    private Q2233() {
    }

    /**
     * Returns the largest product the values can reach after at most {@code k} single increments,
     * modulo one billion and seven.
     *
     * <p>The reading is the row's smallest first: an increment adds the same one to whichever value
     * is chosen, so it is worth most on the smallest value, and a min heap gives that value in one
     * read. The increments stop early when every value has caught up with the largest one, because
     * from there the remaining increments are spread evenly and the product is the same whichever
     * values take them.</p>
     */
    public static int maximumProduct(int[] nums, int k) {
        PriorityQueue<Long> heap = new PriorityQueue<>();
        for (int value : nums) {
            heap.add((long) value);
        }
        if (heap.size() == 1) {
            return (int) ((heap.poll() + k) % MOD);
        }
        while (k > 0) {
            long smallest = heap.poll();
            long next = heap.peek();
            long room = next - smallest + 1;
            if (room > k) {
                heap.add(smallest + k);
                k = 0;
            } else {
                heap.add(smallest + room);
                k -= (int) room;
            }
        }
        long product = 1;
        while (!heap.isEmpty()) {
            product = product * (heap.poll() % MOD) % MOD;
        }
        return (int) product;
    }
}
