import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] nextLargerNodes(ListNode head) {
        int size = 0;
        for (ListNode node = head; node != null; node = node.next) {
            size++;
        }
        int[] values = new int[size];
        int at = 0;
        for (ListNode node = head; node != null; node = node.next) {
            values[at++] = node.val;
        }
        int[] answer = new int[size];
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            while (!waiting.isEmpty() && values[waiting.peek()] < values[i]) {
                answer[waiting.pop()] = values[i];
            }
            waiting.push(i);
        }
        return answer;
    }
}
