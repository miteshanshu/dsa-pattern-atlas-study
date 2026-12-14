package atlas.revlist;

public final class RevNodeArray {
    private RevNodeArray() {
    }

    public static RevNode of(int... values) {
        RevNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            RevNode node = new RevNode(values[i]);
            node.next = head;
            head = node;
        }
        return head;
    }

    public static int[] toArray(RevNode head) {
        int count = 0;
        for (RevNode node = head; node != null; node = node.next) count++;
        int[] out = new int[count];
        int i = 0;
        for (RevNode node = head; node != null; node = node.next) out[i++] = node.value;
        return out;
    }
}
