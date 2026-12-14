package atlas.atqueue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 649. Dota2 Senate: every senator is a position in one of two queues, and a ban is a pop from the
 * other queue, so one pass in round order settles the vote without rescanning the string.
 */
public final class Q649 {
    public String predictPartyVictory(String senate) {
        Deque<Integer> radiant = new ArrayDeque<>();
        Deque<Integer> dire = new ArrayDeque<>();
        for (int i = 0; i < senate.length(); i++) {
            if (senate.charAt(i) == 'R') {
                radiant.addLast(i);
            } else {
                dire.addLast(i);
            }
        }
        int n = senate.length();
        while (!radiant.isEmpty() && !dire.isEmpty()) {
            int r = radiant.removeFirst();
            int d = dire.removeFirst();
            if (r < d) {
                radiant.addLast(r + n);
            } else {
                dire.addLast(d + n);
            }
        }
        return radiant.isEmpty() ? "Dire" : "Radiant";
    }
}
