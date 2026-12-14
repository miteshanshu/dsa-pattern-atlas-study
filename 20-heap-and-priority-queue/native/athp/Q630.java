package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 630. Course Schedule III. */
public final class Q630 {

    private Q630() {
    }

    /**
     * The most courses that can be finished by their last day.
     *
     * <p>Taking the courses in the order of their last day is the only order that can be right,
     * because a course that ends later can always wait. A max heap keeps the lengths of the courses
     * already chosen, and whenever the running total passes the current last day the longest course
     * is dropped, which leaves the same number of courses finished in less time.</p>
     */
    public static int scheduleCourse(int[][] courses) {
        Arrays.sort(courses, (x, y) -> Integer.compare(x[1], y[1]));
        PriorityQueue<Integer> chosen = new PriorityQueue<>((x, y) -> Integer.compare(y, x));
        int total = 0;
        for (int[] course : courses) {
            total += course[0];
            chosen.add(course[0]);
            if (total > course[1]) {
                total -= chosen.poll();
            }
        }
        return chosen.size();
    }
}
