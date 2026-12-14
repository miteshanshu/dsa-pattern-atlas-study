public final class Partition {
    private Partition() {
    }

    public static MidFind.Node partition(MidFind.Node head, int x) {
        MidFind.Node lessDummy = new MidFind.Node(0);
        MidFind.Node moreDummy = new MidFind.Node(0);
        MidFind.Node less = lessDummy;
        MidFind.Node more = moreDummy;
        for (MidFind.Node node = head; node != null; node = node.next) {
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
