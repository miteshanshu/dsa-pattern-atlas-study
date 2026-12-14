package atlas.sellist;

public final class SwapNodes1721 {
    private SwapNodes1721() {
    }

    public static SelNode swapNodes(SelNode head, int k) {
        SelNode first = head;
        for (int i = 1; i < k; i++) first = first.next;
        SelNode ahead = first;
        SelNode behind = head;
        while (ahead.next != null) {
            ahead = ahead.next;
            behind = behind.next;
        }
        int keep = first.value;
        first.value = behind.value;
        behind.value = keep;
        return head;
    }
}
