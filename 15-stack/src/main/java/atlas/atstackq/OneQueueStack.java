package atlas.atstackq;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Stack over a single queue: a push is an ordinary enqueue at the back, and a
 * pop rotates the queue until the newest value reaches the front, so the cost
 * of taking a value out is paid at the moment it is taken.
 */
public final class OneQueueStack {
    private final Deque<Integer> queue = new ArrayDeque<>();
    private int pushes;
    private int pops;
    private int rotations;

    public void push(int value) {
        queue.addLast(value);
        pushes++;
    }

    public int pop() {
        if (queue.isEmpty()) {
            throw new IllegalStateException("pop on an empty stack");
        }
        rotate(queue.size() - 1);
        pops++;
        return queue.removeFirst();
    }

    public int top() {
        if (queue.isEmpty()) {
            throw new IllegalStateException("top on an empty stack");
        }
        rotate(queue.size() - 1);
        int value = queue.removeFirst();
        queue.addLast(value);
        return value;
    }

    public boolean empty() {
        return queue.isEmpty();
    }

    public QueueStats stats() {
        return new QueueStats(pushes, pops, rotations, queue.size());
    }

    private void rotate(int times) {
        for (int i = 0; i < times; i++) {
            queue.addLast(queue.removeFirst());
            rotations++;
        }
    }
}
