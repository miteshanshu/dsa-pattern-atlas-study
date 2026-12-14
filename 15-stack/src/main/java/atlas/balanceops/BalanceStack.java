package atlas.balanceops;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The same answer by the matching pass: openers wait on a stack, a closer with an empty stack is paid for with an
 * added opener, and what is left on the stack at the end is paid for with added closers.
 */
public final class BalanceStack {
    private BalanceStack() {
    }

    public static BalanceResult count(String s) {
        Deque<Integer> open = new ArrayDeque<>();
        int before = 0;
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < s.length(); i++) {
            reads++;
            if (s.charAt(i) == '(') {
                open.push(i);
                pushes++;
            } else if (open.isEmpty()) {
                before++;
            } else {
                open.pop();
                pops++;
            }
        }
        return new BalanceResult(before + open.size(), before, open.size(), reads, pushes, pops, 0);
    }
}
