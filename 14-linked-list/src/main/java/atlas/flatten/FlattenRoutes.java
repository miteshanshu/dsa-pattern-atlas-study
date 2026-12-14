package atlas.flatten;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Three ways to flatten a multilevel chain, each counting the pointer writes it makes.
 * A write is one assignment to a next, prev or child link.
 */
public final class FlattenRoutes {
    private int writes;
    private int visits;

    public int writes() {
        return writes;
    }

    public int visits() {
        return visits;
    }

    public void reset() {
        writes = 0;
        visits = 0;
    }

    private void link(FlatNode from, FlatNode to) {
        if (from != null) {
            from.next = to;
            writes++;
        }
        if (to != null) {
            to.prev = from;
            writes++;
        }
    }

    /** Route one: recurse into the child, splice it in, then carry on after its tail. */
    public FlatNode recursive(FlatNode head) {
        reset();
        walkRecursive(head);
        return head;
    }

    private void walkRecursive(FlatNode head) {
        FlatNode walk = head;
        while (walk != null) {
            visits++;
            FlatNode next = walk.next;
            if (walk.child != null) {
                FlatNode child = walk.child;
                walk.child = null;
                writes++;
                walkRecursive(child);
                FlatNode childTail = tailOf(child);
                link(childTail, next);
                link(walk, child);
                walk = childTail;
            }
            walk = next;
        }
    }

    /** Route two: an explicit stack of the node to resume at after a child run. */
    public FlatNode stack(FlatNode head) {
        reset();
        if (head == null) {
            return null;
        }
        Deque<FlatNode> resume = new ArrayDeque<>();
        FlatNode previous = null;
        FlatNode walk = head;
        while (walk != null) {
            visits++;
            if (previous == null) {
                walk.prev = null;
                writes++;
            } else {
                link(previous, walk);
            }
            previous = walk;
            if (walk.child != null) {
                if (walk.next != null) {
                    resume.push(walk.next);
                }
                FlatNode child = walk.child;
                walk.child = null;
                writes++;
                walk = child;
            } else if (walk.next != null) {
                walk = walk.next;
            } else if (!resume.isEmpty()) {
                walk = resume.pop();
            } else {
                walk = null;
            }
        }
        return head;
    }

    /** Route three: read the depth first order first, then relink the nodes in that order. */
    public FlatNode collectThenRelink(FlatNode head) {
        reset();
        List<FlatNode> order = new ArrayList<>();
        collect(head, order);
        FlatNode previous = null;
        for (FlatNode node : order) {
            visits++;
            if (node.child != null) {
                node.child = null;
                writes++;
            }
            node.prev = previous;
            writes++;
            if (previous != null) {
                previous.next = node;
                writes++;
            }
            previous = node;
        }
        if (previous != null) {
            previous.next = null;
            writes++;
        }
        return head;
    }

    private void collect(FlatNode head, List<FlatNode> order) {
        for (FlatNode walk = head; walk != null; walk = walk.next) {
            order.add(walk);
            if (walk.child != null) {
                collect(walk.child, order);
            }
        }
    }

    /** Not a flatten route: level by level order, shown to differ from depth first. */
    public FlatNode breadth(FlatNode head) {
        reset();
        if (head == null) {
            return null;
        }
        Deque<FlatNode> queue = new ArrayDeque<>();
        queue.add(head);
        FlatNode previous = null;
        while (!queue.isEmpty()) {
            FlatNode walk = queue.poll();
            visits++;
            FlatNode child = walk.child;
            walk.child = null;
            writes++;
            walk.prev = previous;
            writes++;
            if (previous != null) {
                previous.next = walk;
                writes++;
            }
            previous = walk;
            if (walk.next != null) {
                queue.add(walk.next);
            }
            if (child != null) {
                queue.add(child);
            }
        }
        if (previous != null) {
            previous.next = null;
            writes++;
        }
        return head;
    }

    private static FlatNode tailOf(FlatNode head) {
        FlatNode walk = head;
        while (walk.next != null) {
            walk = walk.next;
        }
        return walk;
    }
}
