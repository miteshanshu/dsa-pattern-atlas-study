package atlas.revlist;

public final class MaxTwinSum2130 {
    private MaxTwinSum2130() {
    }

    public static int pairSum(RevNode head) {
        RevNode slow = head;
        RevNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        RevNode second = reverse(slow);
        int best = Integer.MIN_VALUE;
        RevNode front = head;
        RevNode back = second;
        while (back != null) {
            best = Math.max(best, front.value + back.value);
            front = front.next;
            back = back.next;
        }
        reverse(second);
        return best;
    }

    private static RevNode reverse(RevNode head) {
        RevNode previous = null;
        RevNode current = head;
        while (current != null) {
            RevNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }
}
