package atlas.atring;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 1823. Find the Winner of the Circular Game: the friends wait in a ring, every k-th leaves, and the
 * counting resumes at the next friend, so a queue rotated k - 1 times and polled once replays it.
 */
public final class Q1823 {
    public int findTheWinner(int n, int k) {
        Deque<Integer> ring = new ArrayDeque<>();
        for (int friend = 1; friend <= n; friend++) {
            ring.addLast(friend);
        }
        while (ring.size() > 1) {
            for (int step = 0; step < (k - 1) % ring.size(); step++) {
                ring.addLast(ring.removeFirst());
            }
            ring.removeFirst();
        }
        return ring.peekFirst();
    }
}
