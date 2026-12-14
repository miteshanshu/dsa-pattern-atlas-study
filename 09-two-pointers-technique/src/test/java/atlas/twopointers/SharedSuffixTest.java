package atlas.twopointers;

import atlas.twopointers.SharedSuffix.Node;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SharedSuffixTest {
    private record Shape(Node a, Node b, Node common) { }
    private static Node prefix(int n, Node tail, Random random) {
        while (n-- > 0) {
            Node p = new Node(random == null ? 7 : random.nextInt());
            p.next = tail; tail = p;
        }
        return tail;
    }
    private static Shape shape(int a, int b, int c, Random random) {
        Node tail = prefix(c, null, random);
        return new Shape(prefix(a, tail, random), prefix(b, tail, random), tail);
    }
    private static Map<Node, Node> edges(Node a, Node b) {
        Map<Node, Node> map = new IdentityHashMap<>();
        for (Node h : new Node[]{a, b})
            for (Node p = h; p != null && !map.containsKey(p); p = p.next)
                map.put(p, p.next);
        return map;
    }
    private static void unchanged(Map<Node, Node> map) {
        map.forEach((node, next) -> assertSame(next, node.next));
    }
    private static Node model(Node a, Node b) {
        List<Node> first = new ArrayList<>();
        for (Node p = a; p != null; p = p.next) first.add(p);
        for (Node p = b; p != null; p = p.next)
            for (Node q : first) if (p == q) return p;
        return null;
    }
    private static void check(Shape s, boolean small) {
        var before = edges(s.a, s.b);
        if (small) {
            assertSame(s.common, model(s.a, s.b));
            assertSame(s.common, SharedSuffix.nestedChecked(s.a, s.b));
        }
        assertSame(s.common, SharedSuffix.setChecked(s.a, s.b));
        assertSame(s.common, SharedSuffix.alignChecked(s.a, s.b));
        assertSame(s.common, SharedSuffix.switchChecked(s.a, s.b));
        assertSame(s.common, SharedSuffix.switchTrusted(s.a, s.b));
        assertSame(s.common, SharedSuffix.switchChecked(s.b, s.a));
        unchanged(before);
    }
    @Test void exhaustivePrefixSuffixShapesPreserveIdentityAndLinks() {
        for (int a = 0; a <= 12; a++)
            for (int b = 0; b <= 12; b++)
                for (int c = 0; c <= 9; c++) check(shape(a, b, c, null), true);
    }
    @Test void seededFullIntPayloadsDoNotAffectTheResult() {
        Random random = new Random(91_8160);
        for (int i = 0; i < 2500; i++)
            check(shape(random.nextInt(60), random.nextInt(60), random.nextInt(40), random), true);
        Node a = new Node(Integer.MIN_VALUE), b = new Node(Integer.MIN_VALUE);
        check(new Shape(a, b, null), true);
        Node last = new Node(Integer.MAX_VALUE); a.next = last; b.next = last;
        check(new Shape(a, b, last), true);
    }
    @Test void exactGuardTransitionsCountTheNullJump() {
        for (int a = 0; a <= 12; a++)
            for (int b = 0; b <= 12; b++)
                for (int c = 0; c <= 9; c++) {
                    Shape s = shape(a, b, c, null);
                    var before = edges(s.a, s.b);
                    var trace = SharedSuffix.traceChecked(s.a, s.b);
                    long expected = a == b ? a : a + b + c + 1;
                    assertEquals(expected + 1, trace.guards().size());
                    assertSame(s.common, trace.intersection());
                    IdentityHashMap<Node, Long> ids = new IdentityHashMap<>();
                    for (Node head : new Node[]{s.a, s.b})
                        for (Node p = head; p != null; p = p.next)
                            if (!ids.containsKey(p)) ids.put(p, (long) ids.size());
                    Node p = s.a, q = s.b;
                    for (int i = 0; i < trace.guards().size(); i++) {
                        var row = trace.guards().get(i);
                        assertEquals(i, row.update());
                        assertEquals(p == null ? -1 : ids.get(p), row.firstId());
                        assertEquals(q == null ? -1 : ids.get(q), row.secondId());
                        if (i + 1 < trace.guards().size()) {
                            assertNotSame(p, q);
                            p = p == null ? s.b : p.next;
                            q = q == null ? s.a : q.next;
                        }
                    }
                    assertSame(p, q); unchanged(before);
                }
    }
    @Test void traceLabelsAreDetachedAndTheListCannotBeEdited() {
        Shape s = shape(2, 1, 2, null);
        var trace = SharedSuffix.traceChecked(s.a, s.b);
        var rows = new ArrayList<>(trace.guards());
        var copy = new SharedSuffix.Trace(trace.intersection(), rows);
        rows.clear(); assertFalse(copy.guards().isEmpty());
        assertThrows(UnsupportedOperationException.class, () -> copy.guards().clear());
        var old = List.copyOf(copy.guards());
        s.a.next = null; s.common.next = null;
        assertEquals(old, copy.guards());
        assertSame(s.common, copy.intersection()); // Result reference is borrowed.
    }
    private static void reject(Node a, Node b) {
        var before = edges(a, b);
        assertThrows(IllegalArgumentException.class, () -> SharedSuffix.nestedChecked(a, b));
        assertThrows(IllegalArgumentException.class, () -> SharedSuffix.setChecked(a, b));
        assertThrows(IllegalArgumentException.class, () -> SharedSuffix.alignChecked(a, b));
        assertThrows(IllegalArgumentException.class, () -> SharedSuffix.switchChecked(a, b));
        assertThrows(IllegalArgumentException.class, () -> SharedSuffix.traceChecked(a, b));
        unchanged(before);
    }
    @Test void cyclesRejectEvenForNullOtherHeadOrIdenticalHeads() {
        for (int size = 1; size <= 25; size++)
            for (int entry = 0; entry < size; entry++) {
                Node[] nodes = new Node[size];
                for (int i = 0; i < size; i++) nodes[i] = new Node(7);
                for (int i = 1; i < size; i++) nodes[i - 1].next = nodes[i];
                nodes[size - 1].next = nodes[entry];
                reject(nodes[0], null); reject(null, nodes[0]);
                reject(nodes[0], nodes[0]); reject(new Node(7), nodes[0]);
                reject(nodes[size - 1], nodes[0]);
            }
    }
    @Test void largeQueriesRemainAvailableBeyondDiagnosticLimits() {
        check(shape(100000, 99999, 100001, null), false);
        check(shape(120000, 79999, 0, null), false);
        Shape exact = shape(128, 128, 0, null);
        assertNull(SharedSuffix.traceChecked(exact.a, exact.b).intersection());
        Shape over = shape(128, 129, 0, null);
        assertThrows(IllegalArgumentException.class, () -> SharedSuffix.traceChecked(over.a, over.b));
        Node same = prefix(129, null, null);
        assertThrows(IllegalArgumentException.class, () -> SharedSuffix.traceChecked(same, same));
        assertSame(same, SharedSuffix.switchChecked(same, same));
    }
}
