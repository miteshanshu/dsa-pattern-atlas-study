package atlas.graphs;

/** LeetCode 210 Course Schedule II: an order in which every course can be taken, or none. */
public final class Q210 {
    private Q210() {
    }

    /** Answers the peel's order, or an empty array when the courses cannot all be taken. */
    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        return DirectedCycle.topologicalOrder(numCourses, Q207.prerequisites(prerequisites));
    }
}
