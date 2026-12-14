package atlas.graphs;

import java.util.Arrays;

/** Prints the row's lesson and both practice problems. */
public final class DirectedCycleDemo {
    private DirectedCycleDemo() {
    }

    /** Runs the lesson and the official examples of 207 and 210. */
    public static void main(String[] args) {
        int vertices = 3;
        int[][] lesson = {{0, 1}, {1, 2}};
        System.out.println("vertices: " + vertices);
        System.out.println("edges: " + lesson.length);
        System.out.println("cycle: " + DirectedCycle.hasCycle(vertices, lesson));
        System.out.println("cycle by peel: " + DirectedCycle.hasCycleByPeel(vertices, lesson));
        System.out.println("order: " + Arrays.toString(DirectedCycle.topologicalOrder(vertices, lesson)));
        int[][] closed = {{0, 1}, {1, 2}, {2, 0}};
        System.out.println("closed cycle: " + DirectedCycle.hasCycle(vertices, closed));
        System.out.println("closed order: " + Arrays.toString(DirectedCycle.topologicalOrder(vertices, closed)));

        System.out.println("q207 first: " + Q207.canFinish(2, new int[][] {{1, 0}}));
        System.out.println("q207 second: " + Q207.canFinish(2, new int[][] {{1, 0}, {0, 1}}));
        System.out.println("q210 first: " + Arrays.toString(Q210.findOrder(2, new int[][] {{1, 0}})));
        System.out.println("q210 second: " + Arrays.toString(
                Q210.findOrder(4, new int[][] {{1, 0}, {2, 0}, {3, 1}, {3, 2}})));
        System.out.println("q210 third: " + Arrays.toString(Q210.findOrder(1, new int[0][])));
    }
}
