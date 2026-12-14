package atlas.atstack2;

import java.util.ArrayDeque;
import java.util.Deque;

/** 1111 Maximum Nesting Depth of Two Valid Parentheses Strings: a depth pass that splits by parity. */
public final class Q1111 {
    private Q1111() {
    }

    public static int[] maxDepthAfterSplit(String seq) {
        int[] answer = new int[seq.length()];
        Deque<Integer> open = new ArrayDeque<>();
        for (int i = 0; i < seq.length(); i++) {
            if (seq.charAt(i) == '(') {
                int depth = open.size() + 1;
                answer[i] = depth % 2;
                open.push(depth);
            } else {
                int depth = open.pop();
                answer[i] = depth % 2;
            }
        }
        return answer;
    }
}
