package atlas.atgen;

/** 338. Counting Bits: each count is its half's count plus its own last bit. */
public final class Q338 {
    public int[] countBits(int n) {
        int[] counts = new int[n + 1];
        for (int value = 1; value <= n; value++) {
            counts[value] = counts[value >> 1] + (value & 1);
        }
        return counts;
    }
}
