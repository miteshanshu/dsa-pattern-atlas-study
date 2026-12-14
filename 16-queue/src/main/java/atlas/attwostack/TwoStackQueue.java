package atlas.attwostack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The same queue written as a class: the inbox takes every push, and the outbox is filled from it once, so a
 * pop reads the oldest value after at most one move per value.
 */
public final class TwoStackQueue {
    private final Deque<Integer> inbox = new ArrayDeque<>();
    private final Deque<Integer> outbox = new ArrayDeque<>();

    public void push(int x) {
        inbox.push(x);
    }

    public int pop() {
        fill();
        return outbox.pop();
    }

    public int peek() {
        fill();
        return outbox.peek();
    }

    public boolean empty() {
        return inbox.isEmpty() && outbox.isEmpty();
    }

    private void fill() {
        if (outbox.isEmpty()) {
            while (!inbox.isEmpty()) {
                outbox.push(inbox.pop());
            }
        }
    }
}
