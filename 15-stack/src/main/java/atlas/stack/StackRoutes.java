package atlas.stack;

import java.util.ArrayList;
import java.util.List;

/**
 * The same operations run against both implementations, with what each one pays.
 * A write is one assignment into the array or to a link, a copy is one element moved during a growth,
 * and remembered is one slot or one node held beyond the values themselves.
 */
public final class StackRoutes {
    private int writes;
    private int copies;
    private int grows;
    private int remembered;

    public int writes() {
        return writes;
    }

    public int copies() {
        return copies;
    }

    public int grows() {
        return grows;
    }

    public int remembered() {
        return remembered;
    }

    private void reset() {
        writes = 0;
        copies = 0;
        grows = 0;
        remembered = 0;
    }

    /** Runs a script of operations on the array stack: a positive number pushes it, zero pops, a negative number peeks. */
    public int[] array(int capacity, int[] ops) {
        reset();
        ArrayStack stack = new ArrayStack(capacity);
        List<Integer> answers = new ArrayList<>();
        for (int op : ops) {
            if (op > 0) {
                stack.push(op);
            } else if (op == 0) {
                answers.add(stack.pop());
            } else {
                answers.add(stack.peek());
            }
        }
        writes = stack.writes();
        copies = stack.copies();
        grows = stack.grows();
        remembered = stack.capacity();
        return answers.stream().mapToInt(Integer::intValue).toArray();
    }

    /** Runs the same script on the linked stack. */
    public int[] linked(int[] ops) {
        reset();
        NodeStack stack = new NodeStack();
        List<Integer> answers = new ArrayList<>();
        for (int op : ops) {
            if (op > 0) {
                stack.push(op);
            } else if (op == 0) {
                answers.add(stack.pop());
            } else {
                answers.add(stack.peek());
            }
        }
        writes = stack.writes();
        remembered = stack.nodes();
        return answers.stream().mapToInt(Integer::intValue).toArray();
    }
}
