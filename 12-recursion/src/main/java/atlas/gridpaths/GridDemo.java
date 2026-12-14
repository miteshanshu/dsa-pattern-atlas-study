package atlas.gridpaths;

/** Prints actual results of the grid classes and the official examples of the practice problems. */
public final class GridDemo {
    private GridDemo() { }

    public static void main(String[] args) {
        int[][] g = GridBuild.of("0100", "1110", "0100", "1100");
        System.out.println("lesson region from (0,1)=" + GridPaths.regionSize(g, 0, 1) + " calls=" + GridPaths.callsByRunning(g, 0, 1));
        System.out.println("lesson region from (0,0)=" + GridPaths.regionSize(g, 0, 0) + " calls=" + GridPaths.callsByRunning(g, 0, 0));
        System.out.println("lesson path (3,0) to (0,1)=" + GridPaths.findPath(g, 3, 0, 0, 1));
        int[][] ring = GridBuild.of("111", "101", "111");
        System.out.println("ring path (0,0) to (2,2)=" + GridPaths.findPath(ring, 0, 0, 2, 2));
        System.out.println("blocked path=" + GridPaths.findPath(GridBuild.of("101", "101"), 0, 0, 0, 2));
        System.out.println("full 3x3 region=" + GridPaths.regionSize(GridBuild.full(3, 3), 1, 1) + " calls=" + GridPaths.callsByRunning(GridBuild.full(3, 3), 1, 1));
        IslandPerimeter p = new IslandPerimeter();
        System.out.println("463 example1 answer=" + p.islandPerimeter(GridBuild.of("0100", "1110", "0100", "1100")));
        System.out.println("463 example2 answer=" + p.islandPerimeter(GridBuild.of("1")));
        System.out.println("463 example3 answer=" + p.islandPerimeter(GridBuild.of("10")));
        ColoringBorder c = new ColoringBorder();
        System.out.println("1034 example1 answer=" + GridBuild.show(c.colorBorder(new int[][] {{1, 1}, {1, 2}}, 0, 0, 3)));
        System.out.println("1034 example2 answer=" + GridBuild.show(c.colorBorder(new int[][] {{1, 2, 2}, {2, 3, 2}}, 0, 1, 3)));
        System.out.println("1034 example3 answer=" + GridBuild.show(c.colorBorder(new int[][] {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}}, 1, 1, 2)));
        LongestIncreasingPath l = new LongestIncreasingPath();
        System.out.println("329 example1 answer=" + l.longestIncreasingPath(new int[][] {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}));
        System.out.println("329 example2 answer=" + l.longestIncreasingPath(new int[][] {{3, 4, 5}, {3, 2, 6}, {2, 2, 1}}));
        System.out.println("329 example3 answer=" + l.longestIncreasingPath(new int[][] {{1}}));
    }
}
