package atlas.graphs;

/** LeetCode 542 01 Matrix: the distance of every cell from the nearest zero. */
public final class Q542 {
    private Q542() {
    }

    /** Answers a new matrix, leaving the caller's grid as it was. */
    public static int[][] updateMatrix(int[][] mat) {
        return MultiSourceBfs.nearestZeroDistance(mat);
    }
}
