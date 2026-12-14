package atlas.atgen;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

/** 752. Open the Lock: breadth-first over lock states, one turn at a time. */
public final class Q752 {
    public int openLock(String[] deadends, String target) {
        Set<String> blocked = new HashSet<>();
        for (String dead : deadends) {
            blocked.add(dead);
        }
        if (blocked.contains("0000")) {
            return -1;
        }
        Set<String> seen = new HashSet<>();
        Deque<String> line = new ArrayDeque<>();
        seen.add("0000");
        line.add("0000");
        int turns = 0;
        while (!line.isEmpty()) {
            int width = line.size();
            for (int i = 0; i < width; i++) {
                String state = line.poll();
                if (state.equals(target)) {
                    return turns;
                }
                for (int wheel = 0; wheel < 4; wheel++) {
                    for (int step = -1; step <= 1; step += 2) {
                        String next = turn(state, wheel, step);
                        if (blocked.contains(next) || !seen.add(next)) {
                            continue;
                        }
                        line.add(next);
                    }
                }
            }
            turns++;
        }
        return -1;
    }

    private String turn(String state, int wheel, int step) {
        char[] digits = state.toCharArray();
        int value = (digits[wheel] - '0' + step + 10) % 10;
        digits[wheel] = (char) ('0' + value);
        return new String(digits);
    }
}
