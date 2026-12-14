package atlas.reclist;

public final class RecNodeArray {
    private RecNodeArray() {
    }

    public static RecNode of(int... values) {
        RecNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            RecNode node = new RecNode(values[i]);
            node.next = head;
            head = node;
        }
        return head;
    }

    public static int[] toArray(RecNode head) {
        int count = 0;
        for (RecNode node = head; node != null; node = node.next) count++;
        int[] out = new int[count];
        int i = 0;
        for (RecNode node = head; node != null; node = node.next) out[i++] = node.value;
        return out;
    }
}
