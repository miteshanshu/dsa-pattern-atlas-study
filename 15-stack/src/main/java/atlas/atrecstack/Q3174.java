package atlas.atrecstack;

import java.util.ArrayDeque;
import java.util.Deque;

/** 3174. Clear Digits: every digit removes the closest letter to its left, which is the top of a stack. */
public final class Q3174 {
    private Q3174() {}

    public static String clearDigits(String s) {
        Deque<Character> kept = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                if (!kept.isEmpty()) {
                    kept.pop();
                }
            } else {
                kept.push(c);
            }
        }
        StringBuilder out = new StringBuilder();
        while (!kept.isEmpty()) {
            out.append(kept.removeLast());
        }
        return out.toString();
    }
}
