package atlas.atbst;

/** LeetCode 96. Unique Binary Search Trees. */
public final class Q96 {

    private Q96() {
    }

    /**
     * How many shapes a search tree of n distinct values can take.
     *
     * <p>Choosing the root splits the remaining values into a left range and a right range, and
     * each range is a smaller search tree of the same kind, so the counts multiply. The same rule
     * that lets a range walk skip a whole subtree also makes the count a product of two smaller
     * counts.</p>
     */
    public static int numTrees(int n) {
        int[] shapes = new int[n + 1];
        shapes[0] = 1;
        for (int size = 1; size <= n; size++) {
            long total = 0;
            for (int left = 0; left < size; left++) {
                total += (long) shapes[left] * shapes[size - 1 - left];
            }
            shapes[size] = (int) total;
        }
        return shapes[n];
    }
}
