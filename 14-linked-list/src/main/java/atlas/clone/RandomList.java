package atlas.clone;

/** Builds the random chains of the clone lesson and reads their shape back. */
public final class RandomList {
    private RandomList() {
    }

    /**
     * Builds a chain from values and, for each node, the index its random link points at,
     * with minus one meaning no random link.
     */
    public static RandomNode of(int[] values, int[] randomIndex) {
        if (values.length == 0) {
            return null;
        }
        RandomNode[] nodes = new RandomNode[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new RandomNode(values[i]);
            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }
        for (int i = 0; i < values.length; i++) {
            nodes[i].random = randomIndex[i] < 0 ? null : nodes[randomIndex[i]];
        }
        return nodes[0];
    }

    public static int length(RandomNode head) {
        int count = 0;
        for (RandomNode walk = head; walk != null; walk = walk.next) {
            count++;
        }
        return count;
    }

    /** Values in order, each followed by where its random link points, as an index. */
    public static String shape(RandomNode head) {
        StringBuilder out = new StringBuilder();
        for (RandomNode walk = head; walk != null; walk = walk.next) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(walk.value).append(':').append(indexOf(head, walk.random));
        }
        return out.length() == 0 ? "empty" : out.toString();
    }

    private static int indexOf(RandomNode head, RandomNode target) {
        int at = 0;
        for (RandomNode walk = head; walk != null; walk = walk.next) {
            if (walk == target) {
                return at;
            }
            at++;
        }
        return -1;
    }

    /** True when no node of the copy is a node of the original. */
    public static boolean disjoint(RandomNode original, RandomNode copy) {
        for (RandomNode a = original; a != null; a = a.next) {
            for (RandomNode b = copy; b != null; b = b.next) {
                if (a == b) {
                    return false;
                }
            }
        }
        return true;
    }

    /** True when the random links of the copy stay inside the copy. */
    public static boolean randomsInside(RandomNode copy) {
        for (RandomNode walk = copy; walk != null; walk = walk.next) {
            RandomNode target = walk.random;
            if (target == null) {
                continue;
            }
            boolean found = false;
            for (RandomNode probe = copy; probe != null; probe = probe.next) {
                if (probe == target) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }
}
