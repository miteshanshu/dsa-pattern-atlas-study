package atlas.graphs;

/** Prints the row's lesson and both practice problems. */
public final class GridFloodFillDemo {
    private GridFloodFillDemo() {
    }

    private static char[][] lesson() {
        return new char[][] {
            {'1', '1', '0', '0'},
            {'1', '1', '0', '1'},
            {'0', '0', '1', '0'},
            {'0', '0', '0', '0'}};
    }

    public static void main(String[] args) {
        char[][] grid = lesson();
        System.out.println("rows: " + grid.length);
        System.out.println("columns: " + grid[0].length);
        System.out.println("count: " + GridFloodFill.count(grid));
        System.out.println("sizes: " + GridFloodFill.sizes(grid));
        System.out.println("largest: " + GridFloodFill.largest(grid));
        System.out.println("recursive count: " + GridFloodFill.countRecursive(grid));
        System.out.println("q200 first: " + Q200.numIslands(new char[][] {
            {'1', '1', '1', '1', '0'},
            {'1', '1', '0', '1', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '0', '0', '0'}}));
        System.out.println("q200 second: " + Q200.numIslands(new char[][] {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}}));
        System.out.println("q695 first: " + Q695.maxAreaOfIsland(new int[][] {
            {0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
            {0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0},
            {0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0},
            {0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0}}));
        System.out.println("q695 second: " + Q695.maxAreaOfIsland(new int[][] {
            {0, 0, 0, 0, 0, 0, 0, 0}}));
    }
}
