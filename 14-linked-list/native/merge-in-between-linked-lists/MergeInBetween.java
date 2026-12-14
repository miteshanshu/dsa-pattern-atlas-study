public final class MergeInBetween {
    public static final class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode before = list1;
        for (int i = 0; i < a - 1; i++) before = before.next;
        ListNode after = before;
        for (int i = 0; i < b - a + 2; i++) after = after.next;
        before.next = list2;
        ListNode last = list2;
        while (last.next != null) last = last.next;
        last.next = after;
        return list1;
    }
}
