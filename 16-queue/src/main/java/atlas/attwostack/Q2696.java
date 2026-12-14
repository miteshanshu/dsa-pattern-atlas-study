package atlas.attwostack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 2696. Minimum String Length After Removing Substrings: a stack holds the letters that survived, and a pair
 * "AB" or "CD" is removed as soon as it forms at the top, so each letter is pushed once and popped once.
 */
public final class Q2696 {
    public int minLength(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char letter = s.charAt(i);
            if (!stack.isEmpty() && ((stack.peek() == 'A' && letter == 'B') || (stack.peek() == 'C' && letter == 'D'))) {
                stack.pop();
            } else {
                stack.push(letter);
            }
        }
        return stack.size();
    }
}
