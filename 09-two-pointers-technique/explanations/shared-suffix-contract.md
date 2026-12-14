# Checked identity queries and detached trace labels

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/18-find-intersection-of-linked-lists.md)

## Validation is a separate promise

The checked API accepts null and arbitrary int payloads, but rejects a cycle reachable from either head. It validates both heads before answering, even if the heads are identical. Floyd uses two speeds only to establish termination. The actual intersection query still compares equal-speed references. The caller must keep links stable for the entire call; a successful validation is not a lock or a snapshot.

## Full compiled core

This is the exact Java 17 source compiled by the tests, including all alternative queries and the diagnostic trace.

```java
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
```

## Read-only output and memory

Query methods never assign a node's next. Nested and aligned methods use constant auxiliary state; the identity-set method retains first-chain references and has expected hash lookup costs. The checked switching method uses Floyd validation plus the constant-state trusted loop, remaining O(m+n) time and O(1) auxiliary space. Validation prevents a cyclic input from making the later finite walk hang, provided the caller obeys the no-concurrent-changes contract.

A returned intersection reference is borrowed. It does not freeze that node or its suffix. Trace guard rows retain only numeric labels and update counters, so later link mutations cannot alter old rows. The Trace constructor copies the list to an unmodifiable list, not the graph. traceChecked permits at most 256 combined source occurrences before allocating labels/rows. A shared suffix contributes to both source lengths. This is a diagnostic bound, not a query-size limit.

The aligned and trace methods use checked long increments and checked addition instead of silently wrapping counters. Java collection capacity and available memory still bound the diagnostic objects. The normal switching query has no length counter and no retained records.

## Tests that check the claim

[Core tests](../src/test/java/atlas/twopointers/SharedSuffixTest.java) compare all methods against independent identity membership, snapshot all reachable links, count exact null resets and reject cycles from either head without mutation. They include repeated/full-int values, null heads, shared heads, disjoint equal-length paths, tail-only joins, large chains, exact diagnostic-limit and over-limit cases. Numeric trace snapshots remain stable after later link changes, while the borrowed result identity stays explicit.

For revision, explain why two separately checked chains may still share nodes safely, why an identity set does not require sorted values, why checking only head equality would weaken cycle rejection, and why no general concurrent-mutation guarantee follows from read-only code.


## Visual reasoning

![Diagram: Checked identity queries and detached trace labels](../diagrams/shared-suffix-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Checked call] --> B[Validate first chain]
 B --> C{First cyclic?}
 C -->|yes| X[Reject without writes]
 C -->|no| D[Validate second chain]
 D --> E{Second cyclic?}
 E -->|yes| X
 E -->|no| F[Run chosen finite query]
 F --> G[Return borrowed node]
```

</details>
