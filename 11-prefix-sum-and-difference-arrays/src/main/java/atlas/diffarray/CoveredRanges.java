package atlas.diffarray;

/** Standalone solution: every integer of [left, right] covered, from a difference array over the fifty values. */
public final class CoveredRanges {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int[] diff = new int[52];
        for (int[] range : ranges) {
            diff[range[0]]++;
            diff[range[1] + 1]--;
        }
        int run = 0;
        int[] cover = new int[51];
        for (int x = 1; x <= 50; x++) {
            run += diff[x];
            cover[x] = run;
        }
        for (int x = left; x <= right; x++) {
            if (cover[x] == 0) return false;
        }
        return true;
    }
}
