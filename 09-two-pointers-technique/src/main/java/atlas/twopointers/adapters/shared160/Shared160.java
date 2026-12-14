package atlas.twopointers.adapters.shared160;

/** The judge supplies ListNode. Inputs are acyclic and remain unchanged. */
public class Shared160 {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        return a;
    }
}
