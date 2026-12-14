package atlas.graphs;

import java.util.Arrays;
import java.util.List;

/** Prints the row's lesson and both practice problems. */
public final class ShortestPathDemo {
    private ShortestPathDemo() {
    }

    public static void main(String[] args) {
        int[][] line = {{0, 1}, {1, 2}, {2, 3}};
        int[][] split = {{0, 1}, {0, 2}, {1, 3}, {2, 3}};
        System.out.println("line distances: " + Arrays.toString(ShortestPath.distances(4, line, 0)));
        System.out.println("line path to 3: " + ShortestPath.path(4, line, 0, 3));
        System.out.println("split distances: " + Arrays.toString(ShortestPath.distances(4, split, 0)));
        System.out.println("split layers: " + ShortestPath.layers(4, split, 0));
        System.out.println("lonely distances: " + Arrays.toString(ShortestPath.distances(3, new int[][] {{0, 1}}, 0)));
        System.out.println("lonely path: " + ShortestPath.path(3, new int[][] {{0, 1}}, 0, 2));
        System.out.println("q127 first: " + Q127.ladderLength("hit", "cog",
                List.of("hot", "dot", "dog", "lot", "log", "cog")));
        System.out.println("q127 second: " + Q127.ladderLength("hit", "cog",
                List.of("hot", "dot", "dog", "lot", "log")));
        System.out.println("q1129 first: " + Arrays.toString(
                Q1129.shortestAlternatingPaths(3, new int[][] {{0, 1}, {1, 2}}, new int[0][])));
        System.out.println("q1129 second: " + Arrays.toString(
                Q1129.shortestAlternatingPaths(3, new int[][] {{0, 1}}, new int[][] {{2, 1}})));
    }
}
