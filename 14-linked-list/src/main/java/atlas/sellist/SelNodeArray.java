package atlas.sellist;

public final class SelNodeArray {
    private SelNodeArray() {
    }

    public static int[] toArray(SelNode head) {
        int count = 0;
        for (SelNode node = head; node != null; node = node.next) count++;
        int[] out = new int[count];
        int i = 0;
        for (SelNode node = head; node != null; node = node.next) out[i++] = node.value;
        return out;
    }
}
