package atlas.graphs;

/** LeetCode 207 Course Schedule: whether every course can be taken. */
public final class Q207 {
    private Q207() {
    }

    /** Turns each prerequisite pair into the edge it means and asks the colour walk for a cycle. */
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        return !DirectedCycle.hasCycle(numCourses, prerequisites(prerequisites));
    }

    /** The edges a prerequisite list means: the second course comes before the first. */
    public static int[][] prerequisites(int[][] prerequisites) {
        if (prerequisites == null) {
            throw new IllegalArgumentException("the prerequisites are required");
        }
        int[][] edges = new int[prerequisites.length][];
        for (int at = 0; at < prerequisites.length; at++) {
            int[] pair = prerequisites[at];
            if (pair == null || pair.length != 2) {
                throw new IllegalArgumentException("a prerequisite is a pair of courses");
            }
            edges[at] = new int[] {pair[1], pair[0]};
        }
        return edges;
    }
}
