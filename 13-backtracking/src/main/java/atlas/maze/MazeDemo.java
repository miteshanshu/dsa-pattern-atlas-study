package atlas.maze;

import java.util.Arrays;
import java.util.List;

/** Prints one maze walked both ways and the official examples of the three practice problems. */
public final class MazeDemo {
    private MazeDemo() { }

    static int[][] maze() {
        return new int[][] {
            {0, 0, 0, 0},
            {0, 0, 1, 0},
            {0, 0, 0, 0}
        };
    }

    public static void main(String[] args) {
        RatInMaze.Result all = RatInMaze.allPaths(maze());
        System.out.println("paths " + all.paths().size() + " calls=" + all.calls() + " depth=" + all.depth()
                + " work=" + all.work());
        System.out.println("oracle same=" + MazeOracle.sortedText(all.paths()).equals(MazeOracle.sortedText(MazeOracle.paths(maze()))));
        System.out.println("count " + RatInMaze.countPaths(maze()));
        System.out.println("shortest " + RatInMaze.shortest(maze()) + " valid " + RatInMaze.isValidPath(maze(), RatInMaze.shortest(maze())));
        for (String line : RatInMaze.draw(maze())) {
            System.out.println("  " + line);
        }
        System.out.println("733 -> " + Arrays.deepToString(FloodFill.fill(new int[][] {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}}, 1, 1, 2)));
        System.out.println("841 reachable -> " + RoomKeys.canVisitAllRooms(List.of(List.of(1), List.of(2), List.of(3), List.of())));
        System.out.println("841 locked -> " + RoomKeys.canVisitAllRooms(List.of(List.of(1, 3), List.of(3, 0, 1), List.of(2), List.of(0))));
        System.out.println("2328 -> " + IncreasingPaths.countPaths(new int[][] {{1, 1}, {3, 4}}));
        System.out.println("2328 grid -> " + IncreasingPaths.countPaths(new int[][] {{1}, {2}}));
    }
}
