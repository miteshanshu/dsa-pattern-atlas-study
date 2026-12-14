package atlas.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 71, Simplify Path.
 * The path is read as segments between slashes: a real name is pushed, a single period is dropped,
 * and a double period pops the last name, so the stack ends as the canonical path.
 */
public final class Q71 {
    private Q71() {
    }

    public static String simplifyPath(String path) {
        Deque<String> parts = new ArrayDeque<>();
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) {
                continue;
            }
            if (part.equals("..")) {
                if (!parts.isEmpty()) {
                    parts.pop();
                }
                continue;
            }
            parts.push(part);
        }
        StringBuilder out = new StringBuilder();
        while (!parts.isEmpty()) {
            out.insert(0, "/" + parts.pop());
        }
        return out.length() == 0 ? "/" : out.toString();
    }
}
