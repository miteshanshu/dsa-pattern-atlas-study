package atlas.midlist;

public final class PartitionList86 {
    private PartitionList86() {
    }

    public static MidNode partition(MidNode head, int x) {
        MidNode lessDummy = new MidNode(0);
        MidNode moreDummy = new MidNode(0);
        MidNode less = lessDummy;
        MidNode more = moreDummy;
        for (MidNode node = head; node != null; node = node.next) {
            if (node.value < x) {
                less.next = node;
                less = node;
            } else {
                more.next = node;
                more = node;
            }
        }
        more.next = null;
        less.next = moreDummy.next;
        return lessDummy.next;
    }
}
