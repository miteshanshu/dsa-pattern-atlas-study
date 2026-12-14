package atlas.partition;

/** Problem 117, Populating Next Right Pointers in Each Node II, in constant space. */
public final class PopulateNext117 {
    public NextNode connect(NextNode root) {
        NextNode level = root;
        while (level != null) {
            NextNode dummy = new NextNode(0);
            NextNode tail = dummy;
            for (NextNode walk = level; walk != null; walk = walk.next) {
                if (walk.left != null) {
                    tail.next = walk.left;
                    tail = walk.left;
                }
                if (walk.right != null) {
                    tail.next = walk.right;
                    tail = walk.right;
                }
            }
            level = dummy.next;
        }
        return root;
    }

    /** The level order read through the next pointers, with a hash at the end of every level. */
    public static String serialized(NextNode root) {
        StringBuilder out = new StringBuilder();
        for (NextNode level = root; level != null; ) {
            NextNode walk = level;
            while (walk != null) {
                if (out.length() > 0) {
                    out.append(' ');
                }
                out.append(walk.value);
                walk = walk.next;
            }
            if (out.length() > 0) {
                out.append(" #");
            }
            NextNode next = null;
            for (walk = level; walk != null && next == null; walk = walk.next) {
                next = walk.left != null ? walk.left : walk.right;
            }
            level = next;
        }
        return out.length() == 0 ? "empty" : out.toString();
    }
}
