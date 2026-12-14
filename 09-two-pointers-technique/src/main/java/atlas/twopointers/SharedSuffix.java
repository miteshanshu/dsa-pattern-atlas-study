package atlas.twopointers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/** Identity queries only. Callers must keep next links stable during every call. */
public final class SharedSuffix {
    private SharedSuffix() { }
    public static final class Node {
        public final int value;
        public Node next;
        public Node(int value) { this.value = value; }
    }
    /** Cursor labels are detached numeric snapshots; -1 means null. */
    public record Guard(long update, long firstId, long secondId) { }
    public record Trace(Node intersection, List<Guard> guards) {
        public Trace { guards = List.copyOf(guards); }
    }
    public static final int TRACE_OCCURRENCE_LIMIT = 256;

    /** O(m+n+mn), constant auxiliary state, including validation. */
    public static Node nestedChecked(Node first, Node second) {
        finite(first); finite(second);
        for (Node a = first; a != null; a = a.next)
            for (Node b = second; b != null; b = b.next)
                if (a == b) return a;
        return null;
    }

    /** Expected O(m+n), O(m+1) identity-set storage, including validation. */
    public static Node setChecked(Node first, Node second) {
        finite(first); finite(second);
        Set<Node> seen = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Node a = first; a != null; a = a.next) seen.add(a);
        for (Node b = second; b != null; b = b.next)
            if (seen.contains(b)) return b;
        return null;
    }

    /** O(m+n), constant auxiliary state. Lengths count occurrences in each chain. */
    public static Node alignChecked(Node first, Node second) {
        finite(first); finite(second);
        long m = size(first), n = size(second);
        while (m > n) { first = first.next; m--; }
        while (n > m) { second = second.next; n--; }
        while (first != second) { first = first.next; second = second.next; }
        return first;
    }

    /** Validates both heads even if equal or null, then performs the trusted walk. */
    public static Node switchChecked(Node first, Node second) {
        finite(first); finite(second);
        return switchTrusted(first, second);
    }

    /** Both chains must terminate at null. Returns the first shared node, never a value. */
    public static Node switchTrusted(Node headA, Node headB) {
        Node a = headA, b = headB;
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        return a;
    }

    /** Diagnostic only: O(m+n) retained data, not the constant-space query. */
    public static Trace traceChecked(Node headA, Node headB) {
        finite(headA); finite(headB);
        long occurrences = Math.addExact(size(headA), size(headB));
        if (occurrences > TRACE_OCCURRENCE_LIMIT)
            throw new IllegalArgumentException("Trace accepts at most 256 source occurrences");
        IdentityHashMap<Node, Long> labels = new IdentityHashMap<>();
        for (Node head : new Node[]{headA, headB})
            for (Node p = head; p != null; p = p.next)
                if (!labels.containsKey(p)) labels.put(p, (long) labels.size());
        List<Guard> guards = new ArrayList<>();
        Node a = headA, b = headB;
        long update = 0;
        guards.add(new Guard(update, label(labels, a), label(labels, b)));
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
            guards.add(new Guard(++update, label(labels, a), label(labels, b)));
        }
        return new Trace(a, guards);
    }

    private static long label(IdentityHashMap<Node, Long> labels, Node node) {
        return node == null ? -1 : labels.get(node);
    }
    private static long size(Node head) {
        long count = 0;
        for (Node p = head; p != null; p = p.next) count = Math.incrementExact(count);
        return count;
    }
    private static void finite(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next; fast = fast.next.next;
            if (slow == fast) throw new IllegalArgumentException("Cyclic source");
        }
    }
}
