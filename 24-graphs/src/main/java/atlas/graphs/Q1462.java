package atlas.graphs;

import java.util.ArrayList;
import java.util.List;

/** 1462. Course Schedule IV. */
public final class Q1462 {
    private Q1462() {
    }

    /**
     * Answers, for every query, whether one course is a prerequisite of another, directly or
     * through others.
     *
     * <p>The answer for every pair is a table: one row and one column per course, and a cell that
     * says whether the row is a prerequisite of the column. The table starts as the direct pairs
     * and is closed over the courses, so a cell becomes true when some third course links the two.
     */
    public static List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites,
            int[][] queries) {
        if (numCourses <= 0) {
            throw new IllegalArgumentException("the course count is required");
        }
        boolean[][] before = new boolean[numCourses][numCourses];
        if (prerequisites != null) {
            for (int[] pair : prerequisites) {
                if (pair == null || pair.length != 2) {
                    throw new IllegalArgumentException("each pair names two courses");
                }
                before[pair[0]][pair[1]] = true;
            }
        }
        for (int through = 0; through < numCourses; through++) {
            for (int from = 0; from < numCourses; from++) {
                if (!before[from][through]) {
                    continue;
                }
                for (int to = 0; to < numCourses; to++) {
                    if (before[through][to]) {
                        before[from][to] = true;
                    }
                }
            }
        }
        List<Boolean> answer = new ArrayList<>();
        if (queries != null) {
            for (int[] query : queries) {
                if (query == null || query.length != 2) {
                    throw new IllegalArgumentException("each query names two courses");
                }
                answer.add(before[query[0]][query[1]]);
            }
        }
        return answer;
    }
}
