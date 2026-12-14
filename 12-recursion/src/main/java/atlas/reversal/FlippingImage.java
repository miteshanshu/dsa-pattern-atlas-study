package atlas.reversal;

/** Standalone solution: each row is reversed and inverted by one recursion on its two ends, which swaps the two end cells while inverting both, then calls on the cells between them. */
public final class FlippingImage {
    public int[][] flipAndInvertImage(int[][] image) {
        for (int[] row : image) flip(row, 0, row.length - 1);
        return image;
    }

    private void flip(int[] row, int left, int right) {
        if (left > right) return;
        int first = row[left];
        row[left] = row[right] ^ 1;
        row[right] = first ^ 1;
        flip(row, left + 1, right - 1);
    }
}
