package atlas.dellist;

import java.util.HashMap;
import java.util.Map;

public final class RemoveZeroSum1171 {
    private RemoveZeroSum1171() {
    }

    public static DelNode removeZeroSumSublists(DelNode head) {
        DelNode dummy = new DelNode(0);
        dummy.next = head;
        Map<Integer, DelNode> lastSeen = new HashMap<>();
        int prefix = 0;
        for (DelNode node = dummy; node != null; node = node.next) {
            prefix += node.value;
            lastSeen.put(prefix, node);
        }
        prefix = 0;
        for (DelNode node = dummy; node != null; node = node.next) {
            prefix += node.value;
            node.next = lastSeen.get(prefix).next;
        }
        return dummy.next;
    }
}
