package atlas.atreverse;

import java.util.ArrayDeque;
import java.util.Deque;

/** Reverses a line with a stack: drain the line onto the stack, then pour it back. */
public final class StackReversal {
    private int pushes;
    private int pops;

    public void reverse(RingLine line) {
        Deque<Integer> stack = new ArrayDeque<>();
        while (!line.isEmpty()) {
            stack.push(line.dequeue());
            pushes++;
        }
        while (!stack.isEmpty()) {
            line.enqueue(stack.pop());
            pops++;
        }
    }

    public int pushes() {
        return pushes;
    }

    public int pops() {
        return pops;
    }
}
