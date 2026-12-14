package atlas.mergek;

import java.util.Arrays;
import java.util.List;

/** Independent reference: read every chain into one array, sort it, and build fresh nodes. */
public final class MergeKOracle {
    private MergeKOracle() {
    }

    public static int[] mergedValues(List<KNode> heads) {
        int total = 0;
        for (KNode head : heads) {
            total += KNodeArray.size(head);
        }
        int[] out = new int[total];
        int at = 0;
        for (KNode head : heads) {
            for (KNode node = head; node != null; node = node.next) {
                out[at++] = node.value;
            }
        }
        Arrays.sort(out);
        return out;
    }

    public static KNode merge(List<KNode> heads) {
        return KNodeArray.of(mergedValues(heads));
    }
}
