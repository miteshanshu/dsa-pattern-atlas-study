package atlas.ilist;

public final class InsNodeArray {
    private InsNodeArray() {
    }

    public static int[] toArray(InsNode head) {
        int count = 0;
        for (InsNode node = head; node != null; node = node.next) count++;
        int[] out = new int[count];
        int i = 0;
        for (InsNode node = head; node != null; node = node.next) out[i++] = node.value;
        return out;
    }
}
