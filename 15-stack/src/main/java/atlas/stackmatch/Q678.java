package atlas.stackmatch;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 678, Valid Parenthesis String.
 * Openers wait on a stack of their indices, stars wait on a stack of theirs, and a closer first matches the
 * most recent opener it can and only then a star. What is left at the end has to be closable by the stars.
 */
public final class Q678 {
    private Q678() {
    }

    public static boolean checkValidString(String s) {
        Deque<Integer> open = new ArrayDeque<>();
        Deque<Integer> stars = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                open.push(i);
            } else if (c == '*') {
                stars.push(i);
            } else {
                if (!open.isEmpty()) {
                    open.pop();
                } else if (!stars.isEmpty()) {
                    stars.pop();
                } else {
                    return false;
                }
            }
        }
        while (!open.isEmpty()) {
            if (stars.isEmpty() || stars.pop() < open.pop()) {
                return false;
            }
        }
        return true;
    }
}
