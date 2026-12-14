/** Template: the split step. A range of n items is cut into contiguous parts that cover it exactly, with no gap and no overlap, and whose sizes differ by at most 1. */
public final class SplitTemplate {
    private SplitTemplate() { }

    /** The middle of the range from lo (included) to hi (excluded). The range needs at least 2 items, so both halves are smaller than the range and neither is empty. */
    public static int midpoint(int lo, int hi) {
        if (lo < 0 || hi - lo < 2) throw new IllegalArgumentException("need a range of at least 2 items");
        return lo + (hi - lo) / 2;
    }

    /** The boundaries of the parts: part i is the range from bounds[i] to bounds[i + 1]. The first boundary is 0 and the last is n. The first n % parts parts get one extra item. */
    public static int[] bounds(int n, int parts) {
        if (parts < 1 || n < parts) throw new IllegalArgumentException("need 1 <= parts <= n");
        int[] b = new int[parts + 1];
        int size = n / parts, extra = n % parts;
        for (int i = 0; i < parts; i++) b[i + 1] = b[i] + size + (i < extra ? 1 : 0);
        return b;
    }

    /** True when the parts cover the range from 0 to n exactly: each part is nonempty, each starts where the one before ends, and the last ends at n. */
    public static boolean coversExactly(int n, int[] bounds) {
        if (bounds == null || bounds.length < 2 || bounds[0] != 0 || bounds[bounds.length - 1] != n) return false;
        for (int i = 0; i + 1 < bounds.length; i++) if (bounds[i + 1] <= bounds[i]) return false;
        return true;
    }
}
