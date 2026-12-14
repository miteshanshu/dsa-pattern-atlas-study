package atlas.peak;

/** 1901. Find a Peak Element II: any peak of a grid, and this row's own lesson is the search that finds it. */
public final class Q1901 {

    private Q1901() {
    }

    /** A peak of the grid as {row, column}; the judge accepts any peak, not one fixed position. */
    public static int[] findPeakGrid(int[][] mat) {
        return Peak2D.findPeak(mat);
    }
}
