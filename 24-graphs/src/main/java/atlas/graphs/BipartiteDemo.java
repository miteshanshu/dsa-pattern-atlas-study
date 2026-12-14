package atlas.graphs;

import java.util.Arrays;

/** Prints the row's lesson and both practice problems. */
public final class BipartiteDemo {
    private BipartiteDemo() {
    }

    /** Runs the lesson and the official examples of 785 and 886. */
    public static void main(String[] args) {
        int[][] lesson = {{1, 3}, {0, 2}, {1, 3}, {0, 2}};
        System.out.println("vertices: " + lesson.length);
        System.out.println("bipartite: " + Bipartite.isBipartite(lesson));
        System.out.println("colours: " + Arrays.toString(Bipartite.colours(lesson)));
        int[][] odd = {{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}};
        System.out.println("odd cycle: " + Bipartite.isBipartite(odd));
        System.out.println("odd colours: " + Arrays.toString(Bipartite.colours(odd)));

        System.out.println("q785 first: " + Q785.isBipartite(new int[][] {{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}));
        System.out.println("q785 second: " + Q785.isBipartite(new int[][] {{1, 3}, {0, 2}, {1, 3}, {0, 2}}));
        System.out.println("q886 first: " + Q886.possibleBipartition(4, new int[][] {{1, 2}, {1, 3}, {2, 4}}));
        System.out.println("q886 second: " + Q886.possibleBipartition(3, new int[][] {{1, 2}, {1, 3}, {2, 3}}));
    }
}
