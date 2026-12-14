package atlas.mergetwo;

/** Independent reference: read both chains into arrays, merge the arrays, build fresh nodes. */
public final class MergeOracle {
    private MergeOracle() {
    }

    public static int[] mergeValues(int[] a, int[] b) {
        int[] out = new int[a.length + b.length];
        int i = 0;
        int j = 0;
        int at = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                out[at++] = a[i++];
            } else {
                out[at++] = b[j++];
            }
        }
        while (i < a.length) {
            out[at++] = a[i++];
        }
        while (j < b.length) {
            out[at++] = b[j++];
        }
        return out;
    }

    public static MgNode merge(MgNode a, MgNode b) {
        return MgNodeArray.of(mergeValues(MgNodeArray.values(a), MgNodeArray.values(b)));
    }
}
