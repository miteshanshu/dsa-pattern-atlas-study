package atlas.dellist;

public final class DelNodeArray {
    private DelNodeArray() {
    }

    public static int[] toArray(DelNode head) {
        int count = 0;
        for (DelNode node = head; node != null; node = node.next) count++;
        int[] out = new int[count];
        int i = 0;
        for (DelNode node = head; node != null; node = node.next) out[i++] = node.value;
        return out;
    }
}
