package atlas.stackmatch;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 856, Score of Parentheses.
 * The stack holds the score of every group that is still open, and a closing bracket either adds one
 * for an empty pair or doubles the score of the group it closes.
 */
public final class Q856 {
    private Q856() {
    }

    public static int scoreOfParentheses(String s) {
        Deque<Integer> open = new ArrayDeque<>();
        open.push(0);
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                open.push(0);
            } else {
                int closed = open.pop();
                int score = closed == 0 ? 1 : 2 * closed;
                open.push(open.pop() + score);
            }
        }
        return open.pop();
    }
}
