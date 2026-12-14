package atlas.stack;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** The answers a stack has to give, read from a library deque, so the reference shares no code with either implementation. */
public final class StackOracle {
    private StackOracle() {
    }

    /** Runs the script and returns one answer per pop and per peek, in order. */
    public static int[] answers(int[] ops) {
        Deque<Integer> stack = new ArrayDeque<>();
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
        return answers.stream().mapToInt(Integer::intValue).toArray();
    }

    /** The contents from the bottom to the top after the script. */
    public static List<Integer> contents(int[] ops) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int op : ops) {
            if (op > 0) {
                stack.push(op);
            } else if (op == 0 && !stack.isEmpty()) {
                stack.pop();
            }
        }
        List<Integer> out = new ArrayList<>(stack);
        java.util.Collections.reverse(out);
        return out;
    }
}
