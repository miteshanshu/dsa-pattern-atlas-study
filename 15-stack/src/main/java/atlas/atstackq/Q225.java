package atlas.atstackq;

import java.util.ArrayDeque;
import java.util.Deque;

/** 225. Implement Stack using Queues: the queue-backed stack the problem asks for, in its one-queue form. */
public final class Q225 {
    private final Deque<Integer> queue = new ArrayDeque<>();

    public void push(int x) {
        queue.addLast(x);
    }

    public int pop() {
        rotate(queue.size() - 1);
        return queue.removeFirst();
    }

    public int top() {
        rotate(queue.size() - 1);
        int value = queue.removeFirst();
        queue.addLast(value);
        return value;
    }

    public boolean empty() {
        return queue.isEmpty();
    }

    private void rotate(int times) {
        for (int i = 0; i < times; i++) {
            queue.addLast(queue.removeFirst());
        }
    }
}
