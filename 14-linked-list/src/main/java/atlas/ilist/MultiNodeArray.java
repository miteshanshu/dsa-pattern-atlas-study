package atlas.ilist;

public final class MultiNodeArray {
    private MultiNodeArray() {
    }

    public static int[] toArray(MultiNode head) {
        int count = 0;
        for (MultiNode node = head; node != null; node = node.next) count++;
        int[] out = new int[count];
        int i = 0;
        for (MultiNode node = head; node != null; node = node.next) out[i++] = node.value;
        return out;
    }
}
