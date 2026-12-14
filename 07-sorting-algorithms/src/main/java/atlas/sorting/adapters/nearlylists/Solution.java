package atlas.sorting.adapters.nearlylists;

import java.util.Comparator;
import java.util.PriorityQueue;

public class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> heads = new PriorityQueue<>(Comparator.comparingInt(n -> n.val));
        for (ListNode head : lists) if (head != null) heads.offer(head);
        ListNode dummy = new ListNode(), tail = dummy;
        while (!heads.isEmpty()) {
            ListNode node = heads.remove();
            ListNode following = node.next;
            tail.next = node; tail = node;
            if (following != null) heads.offer(following);
        }
        tail.next = null;
        return dummy.next;
    }
}
