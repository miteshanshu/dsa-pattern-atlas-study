package atlas.removen;

/** Independent reference: read every value into an array and drop the n-th from the end. */
public final class RemoveNOracle {
    private RemoveNOracle() {
    }

    public static int[] removedValues(RNode head, int n) {
        int[] values = RNodeList.values(head);
        int[] out = new int[values.length - 1];
        int drop = values.length - n;
        int at = 0;
        for (int i = 0; i < values.length; i++) {
            if (i != drop) {
                out[at++] = values[i];
            }
        }
        return out;
    }
}
