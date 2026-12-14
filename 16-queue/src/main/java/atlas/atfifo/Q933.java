package atlas.atfifo;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 933. Number of Recent Calls: a queue of the timestamps inside the window, where an arriving time
 * drops every time that has fallen out of it.
 */
public final class Q933 {
    private final Deque<Integer> window = new ArrayDeque<>();

    public int ping(int t) {
        window.addLast(t);
        while (window.peekFirst() < t - 3000) {
            window.removeFirst();
        }
        return window.size();
    }
}
