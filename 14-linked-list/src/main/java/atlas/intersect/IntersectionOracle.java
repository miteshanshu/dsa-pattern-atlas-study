package atlas.intersect;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/** Independent reference: record every node of the first chain, then walk the second. */
public final class IntersectionOracle {
    private IntersectionOracle() {
    }

    public static INode firstShared(INode first, INode second) {
        Map<INode, Boolean> seen = new IdentityHashMap<>();
        for (INode node = first; node != null; node = node.next) {
            seen.put(node, Boolean.TRUE);
        }
        for (INode node = second; node != null; node = node.next) {
            if (seen.containsKey(node)) {
                return node;
            }
        }
        return null;
    }

    public static List<INode> nodes(INode head) {
        List<INode> out = new ArrayList<>();
        for (INode node = head; node != null; node = node.next) {
            out.add(node);
        }
        return out;
    }
}
