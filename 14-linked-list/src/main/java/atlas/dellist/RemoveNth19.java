package atlas.dellist;

public final class RemoveNth19 {
    private RemoveNth19() {
    }

    public static DelNode removeNthFromEnd(DelNode head, int n) {
        DelNode dummy = new DelNode(0);
        dummy.next = head;
        DelNode ahead = dummy;
        for (int i = 0; i < n; i++) ahead = ahead.next;
        DelNode behind = dummy;
        while (ahead.next != null) {
            ahead = ahead.next;
            behind = behind.next;
        }
        behind.next = behind.next.next;
        return dummy.next;
    }
}
