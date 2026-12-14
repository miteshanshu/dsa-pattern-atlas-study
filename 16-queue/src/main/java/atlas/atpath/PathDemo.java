package atlas.atpath;

import java.util.Arrays;
import java.util.List;

/** The lesson's walk, the oracle beside it and both practice problems. */
public final class PathDemo {

    private PathDemo() {
    }

    public static void main(String[] args) {
        Roads roads = new Roads(8, new int[][] {
            {0, 1}, {1, 2}, {2, 3}, {3, 4}, {0, 4}, {4, 5}, {5, 6},
        });
        PathStats stats = new PathStats();
        Walk walk = ShortestPath.from(roads, 0, stats);
        System.out.println("lesson: eight nodes, seven roads");
        System.out.println("distances " + Arrays.toString(PathOracle.distances(roads, 0)));
        System.out.println("order " + Arrays.toString(walk.order()));
        System.out.println("counters " + stats);
        System.out.println("path to 6 " + walk.pathTo(6));
        System.out.println("path to 7 " + walk.pathTo(7));
        System.out.println("oracle agrees " + Arrays.equals(PathOracle.distances(roads, 0), distancesOf(walk)));
        PathStats lone = new PathStats();
        Walk alone = ShortestPath.from(roads, 7, lone);
        System.out.println("from 7 " + Arrays.toString(alone.order()));
        System.out.println("counters " + lone);
        System.out.println("1926 first -> " + Q1926.nearestExit(new char[][] {
            {'+', '+', '.', '+'}, {'.', '.', '.', '+'}, {'+', '+', '+', '.'}}, new int[] {1, 2}));
        System.out.println("1926 second -> " + Q1926.nearestExit(new char[][] {
            {'+', '+', '+'}, {'.', '.', '.'}, {'+', '+', '+'}}, new int[] {1, 0}));
        System.out.println("1926 third -> " + Q1926.nearestExit(new char[][] {{'.', '+'}}, new int[] {0, 0}));
        System.out.println("433 first -> " + Q433.minMutation("AACCGGTT", "AACCGGTA", new String[] {"AACCGGTA"}));
        System.out.println("433 second -> " + Q433.minMutation("AACCGGTT", "AAACGGTA",
                new String[] {"AACCGGTA", "AACCGCTA", "AAACGGTA"}));
        System.out.println("433 empty bank -> " + Q433.minMutation("AACCGGTT", "AACCGGTA", new String[0]));
    }

    private static int[] distancesOf(Walk walk) {
        int[] distances = new int[8];
        for (int node = 0; node < distances.length; node++) {
            distances[node] = walk.distanceTo(node);
        }
        return distances;
    }
}
