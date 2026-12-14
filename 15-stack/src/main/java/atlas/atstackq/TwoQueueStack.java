package atlas.atstackq;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Stack over two queues: a push parks the new value in the second queue, moves
 * everything from the first queue behind it, then swaps the two, so the front
 * of the first queue is always the newest value and a pop is a plain dequeue.
 */
public final class TwoQueueStack {
    private Deque<Integer> front = new ArrayDeque<>();
    private Deque<Integer> spare = new ArrayDeque<>();
    private int pushes;
    private int pops;
    private int moves;

    public void push(int value) {
        spare.addLast(value);
        while (!front.isEmpty()) {
            spare.addLast(front.removeFirst());
            moves++;
        }
        Deque<Integer> swap = front;
        front = spare;
        spare = swap;
        pushes++;
    }

    public int pop() {
        if (front.isEmpty()) {
            throw new IllegalStateException("pop on an empty stack");
        }
        pops++;
        return front.removeFirst();
    }

    public int top() {
        if (front.isEmpty()) {
            throw new IllegalStateException("top on an empty stack");
        }
        return front.peekFirst();
    }

    public boolean empty() {
        return front.isEmpty();
    }

    public QueueStats stats() {
        return new QueueStats(pushes, pops, moves, front.size());
    }
}
