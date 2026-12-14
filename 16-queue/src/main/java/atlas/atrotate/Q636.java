package atlas.atrotate;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/** 636. Exclusive Time of Functions: a stack of open frames and the gap since the last log. */
public final class Q636 {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] time = new int[n];
        Deque<Integer> open = new ArrayDeque<>();
        int[] startedAt = new int[n];
        int previous = 0;
        for (String log : logs) {
            String[] parts = log.split(":");
            int id = Integer.parseInt(parts[0]);
            int stamp = Integer.parseInt(parts[2]);
            if (parts[1].equals("start")) {
                if (!open.isEmpty()) {
                    time[open.peek()] += stamp - previous;
                }
                open.push(id);
                startedAt[id] = stamp;
                previous = stamp;
            } else {
                time[id] += stamp - previous + 1;
                open.pop();
                previous = stamp + 1;
            }
        }
        return time;
    }
}
