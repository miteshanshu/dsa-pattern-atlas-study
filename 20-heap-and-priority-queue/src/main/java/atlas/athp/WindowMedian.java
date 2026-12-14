package atlas.athp;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Keeps the median of a window that slides: two heaps facing each other, with removals left behind.
 *
 * <p>The smaller half sits in a max heap and the larger half in a min heap, as in the row before this
 * one. A value that leaves the window cannot be taken out of the middle of a heap, so it is recorded
 * as delayed instead, and the delay is only acted on when that value reaches the front. That is what
 * makes a removal cheap: the value is marked, and the heaps are tidied when the mark reaches a front.</p>
 */
public final class WindowMedian {

    private final PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> upper = new PriorityQueue<>();
    private final Map<Integer, Integer> delayed = new HashMap<>();
    private int delayedLower;
    private int delayedUpper;
    private int adds;
    private int removes;
    private int pushes;
    private int moves;
    private int skipped;

    /** Adds a value to the window. */
    public void add(int value) {
        adds++;
        if (lower.isEmpty() || value <= lower.peek()) {
            lower.add(value);
        } else {
            upper.add(value);
        }
        pushes++;
        balance();
    }

    /** Records a value as leaving the window, to be tidied when it reaches a front. */
    public void remove(int value) {
        removes++;
        prune();
        if (!lower.isEmpty() && value <= lower.peek()) {
            delayedLower++;
        } else {
            delayedUpper++;
        }
        delayed.merge(value, 1, Integer::sum);
        balance();
    }

    /** The median of the values in the window. */
    public double median() {
        prune();
        if (lower.isEmpty() && upper.isEmpty()) {
            throw new IllegalStateException("empty window");
        }
        if (lowerSize() > upperSize()) {
            return lower.peek();
        }
        return (lower.peek() + upper.peek()) / 2.0;
    }

    private int lowerSize() {
        return lower.size() - delayedLower;
    }

    private int upperSize() {
        return upper.size() - delayedUpper;
    }

    private void balance() {
        prune();
        while (lowerSize() > upperSize() + 1) {
            upper.add(lower.poll());
            pushes++;
            moves++;
            prune();
        }
        while (upperSize() > lowerSize()) {
            lower.add(upper.poll());
            pushes++;
            moves++;
            prune();
        }
    }

    private void prune() {
        while (!lower.isEmpty() && delayed.getOrDefault(lower.peek(), 0) > 0) {
            delayed.merge(lower.peek(), -1, Integer::sum);
            lower.poll();
            if (delayedLower > 0) {
                delayedLower--;
            }
            skipped++;
        }
        while (!upper.isEmpty() && delayed.getOrDefault(upper.peek(), 0) > 0) {
            delayed.merge(upper.peek(), -1, Integer::sum);
            upper.poll();
            if (delayedUpper > 0) {
                delayedUpper--;
            }
            skipped++;
        }
    }

    /** How many values were added. */
    public int adds() {
        return adds;
    }

    /** How many values were recorded as leaving. */
    public int removes() {
        return removes;
    }

    /** How many values entered a heap. */
    public int pushes() {
        return pushes;
    }

    /** How many values moved from one heap to the other. */
    public int moves() {
        return moves;
    }

    /** How many delayed values were thrown away when they reached a front. */
    public int skipped() {
        return skipped;
    }
}
