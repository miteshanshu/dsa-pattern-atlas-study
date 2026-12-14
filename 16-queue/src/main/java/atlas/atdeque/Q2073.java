package atlas.atdeque;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 2073. Time Needed to Buy Tickets: the line is a queue of remaining counts, and a buyer who still
 * wants tickets goes to the back, so one pass of the line serves one ticket each.
 */
public final class Q2073 {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Deque<Integer> line = new ArrayDeque<>();
        for (int i = 0; i < tickets.length; i++) {
            line.addLast(i);
        }
        int seconds = 0;
        while (!line.isEmpty()) {
            int buyer = line.removeFirst();
            seconds++;
            tickets[buyer]--;
            if (buyer == k && tickets[buyer] == 0) {
                return seconds;
            }
            if (tickets[buyer] > 0) {
                line.addLast(buyer);
            }
        }
        return seconds;
    }
}
