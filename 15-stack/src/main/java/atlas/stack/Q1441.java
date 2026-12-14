package atlas.stack;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem 1441, Build an Array With Stack Operations.
 * The stream counts from one, so every number the target skips is pushed and popped,
 * and every number it keeps is pushed once.
 */
public final class Q1441 {
    private Q1441() {
    }

    public static List<String> buildArray(int[] target, int n) {
        List<String> operations = new ArrayList<>();
        int next = 1;
        for (int wanted : target) {
            while (next < wanted) {
                operations.add("Push");
                operations.add("Pop");
                next++;
            }
            operations.add("Push");
            next++;
        }
        return operations;
    }

    /** The stack's contents from the bottom to the top after replaying the operations, which has to equal the target. */
    public static java.util.List<Integer> replay(java.util.List<String> operations) {
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
        int next = 1;
        for (String op : operations) {
            if (op.equals("Push")) {
                stack.push(next++);
            } else {
                stack.pop();
            }
        }
        java.util.List<Integer> out = new java.util.ArrayList<>(stack);
        java.util.Collections.reverse(out);
        return out;
    }
}
