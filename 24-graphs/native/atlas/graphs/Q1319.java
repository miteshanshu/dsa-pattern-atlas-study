package atlas.graphs;

/** LeetCode 1319 Number of Operations to Make Network Connected: the moves that join every machine. */
public final class Q1319 {
    private Q1319() {
    }

    /** Answers one fewer than the number of groups, or -1 when the connections cannot reach them all. */
    public static int makeConnected(int n, int[][] connections) {
        return UndirectedCycle.networkOperations(n, connections);
    }
}
