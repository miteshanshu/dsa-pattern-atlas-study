package atlas.graphs;

/**
 * 547. Number of Provinces.
 *
 * <p>The graph arrives as a square matrix whose cell says whether two cities are joined. Every
 * joined pair is one union in a disjoint set, and the provinces are the groups left at the end,
 * because a province is a set of cities joined by roads and a union is exactly that join.
 */
public final class Q547 {
    private Q547() {
    }

    public static int findCircleNum(int[][] isConnected) {
        if (isConnected == null) {
            throw new IllegalArgumentException("the matrix is required");
        }
        int cities = isConnected.length;
        if (cities == 0) {
            throw new IllegalArgumentException("at least one city is required");
        }
        DisjointSet provinces = new DisjointSet(cities);
        for (int row = 0; row < cities; row++) {
            if (isConnected[row] == null || isConnected[row].length != cities) {
                throw new IllegalArgumentException("the matrix is not square");
            }
            for (int column = 0; column < cities; column++) {
                int cell = isConnected[row][column];
                if (cell != 0 && cell != 1) {
                    throw new IllegalArgumentException("a cell is neither zero nor one");
                }
                if (cell == 1) {
                    provinces.union(row, column);
                }
            }
        }
        return provinces.groupCount();
    }
}
