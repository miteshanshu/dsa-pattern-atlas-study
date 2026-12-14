package atlas.atprefix;

import java.util.ArrayDeque;
import java.util.Deque;

/** 385 Mini Parser: deserialize a nested list, one frame per open bracket. */
public final class Q385 {
    private Q385() {
    }

    public static NestedInt deserialize(String s) {
        Deque<NestedInt> stack = new ArrayDeque<>();
        NestedInt root = null;
        long number = 0;
        int sign = 1;
        boolean has = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '[') {
                NestedInt frame = new NestedInt();
                if (stack.isEmpty()) {
                    root = frame;
                } else {
                    stack.peek().add(frame);
                }
                stack.push(frame);
            } else if (c == ']') {
                if (has) {
                    stack.peek().add(new NestedInt((int) (sign * number)));
                    has = false;
                    number = 0;
                    sign = 1;
                }
                stack.pop();
            } else if (c == ',') {
                if (has) {
                    stack.peek().add(new NestedInt((int) (sign * number)));
                    has = false;
                    number = 0;
                    sign = 1;
                }
            } else if (c == '-') {
                sign = -1;
            } else {
                number = number * 10 + (c - '0');
                has = true;
            }
        }
        if (has) {
            root = new NestedInt((int) (sign * number));
        }
        return root;
    }
}
