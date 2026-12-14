package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * A course plan read as a directed graph: a prerequisite pair is an edge, and the plan is possible
 * exactly when the graph has no cycle.
 *
 * <p>The same peel answers three questions at once. Whether the plan is possible is whether every
 * vertex can be taken; the order the vertices come free is a plan; and the number of rounds the peel
 * needs is the number of terms a student needs when each term may take any number of courses at
 * once.
 */
public final class CoursePlan {
    private CoursePlan() {
    }

    /** Whether every course can be taken, which is whether the prerequisite graph has no cycle. */
    public static boolean canFinish(int courses, int[][] prerequisites) {
        return taken(courses, prerequisites) == courses;
    }

    /**
     * The fewest terms in which every course can be taken, with any number of courses per term, or
     * minus one when the prerequisites contain a cycle.
     */
    public static int terms(int courses, int[][] prerequisites) {
        check(courses, prerequisites);
        List<List<Integer>> after = adjacency(courses, prerequisites);
        int[] waiting = new int[courses];
        for (int[] pair : prerequisites) {
            waiting[pair[0]]++;
        }
        Deque<Integer> ready = new ArrayDeque<>();
        for (int course = 0; course < courses; course++) {
            if (waiting[course] == 0) {
                ready.addLast(course);
            }
        }
        int terms = 0;
        int taken = 0;
        while (!ready.isEmpty()) {
            int thisTerm = ready.size();
            terms++;
            for (int count = 0; count < thisTerm; count++) {
                int course = ready.pollFirst();
                taken++;
                for (int next : after.get(course)) {
                    if (--waiting[next] == 0) {
                        ready.addLast(next);
                    }
                }
            }
        }
        return taken == courses ? terms : -1;
    }

    /**
     * The courses still waiting on a prerequisite once nothing else can be taken, which names one
     * cycle each rather than the whole graph, or an empty array when the plan is possible.
     */
    public static int[] stuck(int courses, int[][] prerequisites) {
        check(courses, prerequisites);
        List<List<Integer>> after = adjacency(courses, prerequisites);
        int[] waiting = new int[courses];
        for (int[] pair : prerequisites) {
            waiting[pair[0]]++;
        }
        Deque<Integer> ready = new ArrayDeque<>();
        for (int course = 0; course < courses; course++) {
            if (waiting[course] == 0) {
                ready.addLast(course);
            }
        }
        boolean[] freed = new boolean[courses];
        while (!ready.isEmpty()) {
            int course = ready.pollFirst();
            freed[course] = true;
            for (int next : after.get(course)) {
                if (--waiting[next] == 0) {
                    ready.addLast(next);
                }
            }
        }
        List<Integer> left = new ArrayList<>();
        for (int course = 0; course < courses; course++) {
            if (!freed[course]) {
                left.add(course);
            }
        }
        int[] answer = new int[left.size()];
        for (int index = 0; index < answer.length; index++) {
            answer[index] = left.get(index);
        }
        return answer;
    }

    private static int taken(int courses, int[][] prerequisites) {
        check(courses, prerequisites);
        List<List<Integer>> after = adjacency(courses, prerequisites);
        int[] waiting = new int[courses];
        for (int[] pair : prerequisites) {
            waiting[pair[0]]++;
        }
        Deque<Integer> ready = new ArrayDeque<>();
        for (int course = 0; course < courses; course++) {
            if (waiting[course] == 0) {
                ready.addLast(course);
            }
        }
        int count = 0;
        while (!ready.isEmpty()) {
            int course = ready.pollFirst();
            count++;
            for (int next : after.get(course)) {
                if (--waiting[next] == 0) {
                    ready.addLast(next);
                }
            }
        }
        return count;
    }

    private static List<List<Integer>> adjacency(int courses, int[][] prerequisites) {
        List<List<Integer>> after = new ArrayList<>(courses);
        for (int course = 0; course < courses; course++) {
            after.add(new ArrayList<>());
        }
        for (int[] pair : prerequisites) {
            after.get(pair[1]).add(pair[0]);
        }
        return after;
    }

    private static void check(int courses, int[][] prerequisites) {
        if (courses < 0) {
            throw new IllegalArgumentException("the course count cannot be negative");
        }
        if (prerequisites == null) {
            throw new IllegalArgumentException("the prerequisite list is required");
        }
        for (int[] pair : prerequisites) {
            if (pair == null || pair.length != 2) {
                throw new IllegalArgumentException("every prerequisite is a pair");
            }
            if (pair[0] < 0 || pair[0] >= courses || pair[1] < 0 || pair[1] >= courses) {
                throw new IllegalArgumentException("a course is outside the plan");
            }
        }
    }
}
