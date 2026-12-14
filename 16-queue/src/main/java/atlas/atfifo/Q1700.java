package atlas.atfifo;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 1700. Number of Students Unable to Eat Lunch: the students wait in a queue and a student who does
 * not want the sandwich on top goes to the back, so a full lap without a match ends the serving.
 */
public final class Q1700 {
    public int countStudents(int[] students, int[] sandwiches) {
        Deque<Integer> line = new ArrayDeque<>();
        for (int student : students) {
            line.addLast(student);
        }
        int top = 0;
        int waiting = line.size();
        int passed = 0;
        while (!line.isEmpty() && passed < waiting) {
            int student = line.removeFirst();
            if (student == sandwiches[top]) {
                top++;
                waiting = line.size();
                passed = 0;
            } else {
                line.addLast(student);
                passed++;
            }
        }
        return line.size();
    }
}
