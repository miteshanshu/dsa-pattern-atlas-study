package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * 2050 Parallel Courses III: the shortest time in which every course is done, with courses that wait
 * on nothing running side by side and each course taking its own number of months.
 *
 * <p>The answer is the longest path in the prerequisite graph weighted by each course's time, because
 * a course cannot start until every course before it has finished. Reading the courses in
 * topological order makes every predecessor's finish time already known, so one pass over the edges
 * settles the whole plan.
 */
public final class Q2050 {
    private Q2050() {
    }

    /** The month in which the last course finishes, or minus one when the relations contain a cycle. */
    public static int minimumTime(int n, int[][] relations, int[] time) {
        if (relations == null || time == null) {
            throw new IllegalArgumentException("the relations and the course times are required");
        }
        if (time.length != n) {
            throw new IllegalArgumentException("every course needs one time");
        }
        List<List<Integer>> after = new ArrayList<>(n);
        for (int course = 0; course < n; course++) {
            after.add(new ArrayList<>());
        }
        int[] waiting = new int[n];
        for (int[] relation : relations) {
            if (relation == null || relation.length != 2) {
                throw new IllegalArgumentException("every relation is a pair");
            }
            if (relation[0] < 1 || relation[0] > n || relation[1] < 1 || relation[1] > n) {
                throw new IllegalArgumentException("a course is outside the plan");
            }
            after.get(relation[0] - 1).add(relation[1] - 1);
            waiting[relation[1] - 1]++;
        }
        int[] finish = new int[n];
        for (int course = 0; course < n; course++) {
            finish[course] = time[course];
        }
        Deque<Integer> ready = new ArrayDeque<>();
        for (int course = 0; course < n; course++) {
            if (waiting[course] == 0) {
                ready.addLast(course);
            }
        }
        int taken = 0;
        int last = 0;
        while (!ready.isEmpty()) {
            int course = ready.pollFirst();
            taken++;
            last = Math.max(last, finish[course]);
            for (int next : after.get(course)) {
                finish[next] = Math.max(finish[next], finish[course] + time[next]);
                if (--waiting[next] == 0) {
                    ready.addLast(next);
                }
            }
        }
        return taken == n ? last : -1;
    }
}
