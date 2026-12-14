package atlas.sorting.adapters.multiway23;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Solution {
    private record Head(ListNode node, int source) { }
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<Head> heads = new PriorityQueue<>(Comparator.comparingInt((Head h) -> h.node().val)
                .thenComparingInt(Head::source));
        for (int r = 0; r < lists.length; r++) if (lists[r] != null) heads.offer(new Head(lists[r], r));
        ListNode dummy = new ListNode(), tail = dummy;
        while (!heads.isEmpty()) {
            Head next = heads.remove();
            tail.next = new ListNode(next.node().val); tail = tail.next;
            if (next.node().next != null) heads.offer(new Head(next.node().next, next.source()));
        }
        return dummy.next;
    }
}
