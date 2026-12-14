package atlas.graphs;

import java.util.Arrays;

/** Prints the row's lesson and both practice problems. */
public final class UndirectedCycleDemo {
    private UndirectedCycleDemo() {
    }

    /** Runs the lesson and the official examples of 684 and 1319. */
    public static void main(String[] args) {
        int vertices = 4;
        int[][] lesson = {{0, 1}, {1, 2}, {2, 3}};
        System.out.println("vertices: " + vertices);
        System.out.println("edges: " + lesson.length);
        System.out.println("cycle: " + UndirectedCycle.hasCycle(vertices, lesson));
        System.out.println("cycle by parent: " + UndirectedCycle.hasCycleByParent(vertices, lesson));
        int[][] closed = {{0, 1}, {1, 2}, {2, 3}, {3, 0}};
        System.out.println("closed cycle: " + UndirectedCycle.hasCycle(vertices, closed));

        System.out.println("q684 first: " + Arrays.toString(
                Q684.findRedundantConnection(new int[][] {{1, 2}, {1, 3}, {2, 3}})));
        System.out.println("q684 second: " + Arrays.toString(
                Q684.findRedundantConnection(new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}})));

        System.out.println("q1319 first: " + Q1319.makeConnected(4, new int[][] {{0, 1}, {0, 2}, {1, 2}}));
        System.out.println("q1319 second: " + Q1319.makeConnected(6,
                new int[][] {{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}}));
        System.out.println("q1319 third: " + Q1319.makeConnected(6,
                new int[][] {{0, 1}, {0, 2}, {0, 3}, {1, 2}}));
    }
}
