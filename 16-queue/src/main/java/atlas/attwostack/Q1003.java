package atlas.attwostack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 1003. Check If Word Is Valid After Substitutions: every "abc" is removed as soon as it forms at the top of
 * the stack, so each character is pushed once and popped at most once.
 */
public final class Q1003 {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            stack.push(s.charAt(i));
            if (stack.size() >= 3 && stack.peek() == 'c') {
                char third = stack.pop();
                char second = stack.pop();
                char first = stack.pop();
                if (first != 'a' || second != 'b' || third != 'c') {
                    stack.push(first);
                    stack.push(second);
                    stack.push(third);
                }
            }
        }
        return stack.isEmpty();
    }
}
