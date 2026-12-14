package atlas.mergetwo;

import java.util.ArrayDeque;
import java.util.Deque;

/** Practice 1019: for each node, the value of the first later node that is strictly larger, or zero. */
public final class NextGreater1019 {
    private NextGreater1019() {
    }

    public static int[] nextLarger(int[] values) {
        int[] answer = new int[values.length];
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int i = 0; i < values.length; i++) {
            while (!waiting.isEmpty() && values[waiting.peek()] < values[i]) {
                answer[waiting.pop()] = values[i];
            }
            waiting.push(i);
        }
        return answer;
    }

    public static int[] nextLarger(MgNode head) {
        return nextLarger(MgNodeArray.values(head));
    }
}
