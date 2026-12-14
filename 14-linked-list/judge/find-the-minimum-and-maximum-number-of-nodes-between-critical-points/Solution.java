class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int[] none = {-1, -1};
        if (head == null || head.next == null || head.next.next == null) {
            return none;
        }
        ListNode previous = head;
        ListNode current = head.next;
        int index = 1;
        int firstAt = -1;
        int lastAt = -1;
        int min = Integer.MAX_VALUE;
        while (current.next != null) {
            boolean peak = current.val > previous.val && current.val > current.next.val;
            boolean trough = current.val < previous.val && current.val < current.next.val;
            if (peak || trough) {
                if (firstAt < 0) {
                    firstAt = index;
                } else {
                    min = Math.min(min, index - lastAt);
                }
                lastAt = index;
            }
            previous = current;
            current = current.next;
            index++;
        }
        if (firstAt < 0 || firstAt == lastAt) {
            return none;
        }
        return new int[] {min, lastAt - firstAt};
    }
}
