package atlas.atbfs;

import java.util.Arrays;

/** The lesson's walk, a second walk, the oracle beside it and both practice problems. */
public final class BfsDemo {

    private BfsDemo() {
    }

    public static void main(String[] args) {
        Graph graph = Graph.of(7, new int[][] {{0, 1}, {0, 2}, {1, 3}, {2, 3}, {3, 4}, {5, 6}});
        WalkStats stats = new WalkStats();
        Walk walk = BreadthFirst.from(graph, 0, stats);
        System.out.println("lesson: seven cities, six roads, walk from 0");
        System.out.println("distances " + join(walk.distance()));
        System.out.println("order " + join(walk.order()));
        System.out.println("counters " + stats);
        System.out.println("reached " + walk.reached() + " of " + graph.nodes());
        System.out.println("oracle agrees " + Arrays.equals(walk.distance(), BreadthFirstOracle.distances(graph, 0)));
        WalkStats second = new WalkStats();
        Walk fromFive = BreadthFirst.from(graph, 5, second);
        System.out.println("second walk from 5");
        System.out.println("distances " + join(fromFive.distance()));
        System.out.println("order " + join(fromFive.order()));
        System.out.println("counters " + second);
        System.out.println("2492 four cities, four roads -> "
                + Q2492.minScore(4, new int[][] {{1, 2, 9}, {2, 3, 6}, {2, 4, 5}, {1, 4, 7}}));
        System.out.println("2492 four cities, three roads -> "
                + Q2492.minScore(4, new int[][] {{1, 2, 2}, {1, 3, 4}, {3, 4, 7}}));
        System.out.println("1466 six cities -> "
                + Q1466.minReorder(6, new int[][] {{0, 1}, {1, 3}, {2, 3}, {4, 0}, {4, 5}}));
        System.out.println("1466 five cities -> "
                + Q1466.minReorder(5, new int[][] {{1, 0}, {1, 2}, {3, 2}, {3, 4}}));
        System.out.println("1466 three cities -> "
                + Q1466.minReorder(3, new int[][] {{1, 0}, {2, 0}}));
    }

    private static String join(int[] values) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            if (i > 0) {
                text.append(' ');
            }
            text.append(values[i]);
        }
        return text.toString();
    }
}
