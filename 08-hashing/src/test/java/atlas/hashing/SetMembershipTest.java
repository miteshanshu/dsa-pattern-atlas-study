package atlas.hashing;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class SetMembershipTest {
    private record Key(int value) {
        @Override public int hashCode() { return 17; }
    }
    @Test void equalityCollisionsNullAndRemovalPreserveMembership() {
        var set = new SetMembership.ChainedSet<Key>(1);
        assertTrue(set.add(null)); assertFalse(set.add(null));
        for (int i = 0; i < 300; i++) assertTrue(set.add(new Key(i)));
        for (int i = 0; i < 300; i++) assertFalse(set.add(new Key(i)));
        assertEquals(301, set.size());
        for (int i = 0; i < 300; i += 2) assertTrue(set.remove(new Key(i)));
        for (int i = 0; i < 300; i++) assertEquals(i % 2 == 1, set.contains(new Key(i)));
        assertTrue(set.remove(null)); assertFalse(set.remove(null));
        assertEquals(150, set.size()); assertTrue(set.invariantHolds());
    }
    @Test void randomizedPoliciesMatchIndependentLinearModel() {
        Random random = new Random(802);
        var hashed = new SetMembership.ChainedSet<Integer>();
        var linear = new SetMembership.LinearSet<Integer>();
        List<Integer> model = new ArrayList<>();
        for (int i = 0; i < 200000; i++) {
            Integer value = i % 43 == 0 ? null : random.nextInt(401) - 200;
            int at = model.indexOf(value);
            switch (random.nextInt(3)) {
                case 0 -> { boolean expected = at < 0; if (expected) model.add(value);
                    assertEquals(expected, hashed.add(value)); assertEquals(expected, linear.add(value)); }
                case 1 -> { boolean expected = at >= 0; if (expected) model.remove(at);
                    assertEquals(expected, hashed.remove(value)); assertEquals(expected, linear.remove(value)); }
                default -> { assertEquals(at >= 0, hashed.contains(value)); assertEquals(at >= 0, linear.contains(value)); }
            }
            assertEquals(model.size(), hashed.size()); assertEquals(model.size(), linear.size());
            if (i % 1000 == 0) assertTrue(hashed.invariantHolds());
        }
        assertTrue(hashed.invariantHolds());
        assertEquals(new HashSet<>(model), new HashSet<>(linear.snapshot()));
    }
    @Test void duplicateInsertionDoesNotGrowAndSnapshotIsDetachedButShallow() {
        var set = new SetMembership.ChainedSet<String>(4);
        set.add("Aa"); set.add("BB"); set.add(null);
        int capacity = set.capacity(); var old = set.snapshot();
        for (int i = 0; i < 10000; i++) assertFalse(set.add(new String("Aa")));
        assertEquals(capacity, set.capacity()); set.add("C");
        assertEquals(3, old.size()); assertEquals(4, set.size());
        assertThrows(UnsupportedOperationException.class, () -> old.buckets().clear());
        assertThrows(UnsupportedOperationException.class, () -> old.buckets().get(0).clear());
        class Mutable { int id = 7; public int hashCode() { return id; }
            public boolean equals(Object o) { return o instanceof Mutable m && id == m.id; } }
        Mutable key = new Mutable(); var risky = new SetMembership.ChainedSet<Mutable>();
        risky.add(key); var observation = risky.snapshot(); key.id = 8;
        assertEquals(8, observation.buckets().stream().flatMap(List::stream).findFirst().orElseThrow().id);
        assertFalse(risky.invariantHolds());
    }
    @Test void orderAndMembershipKeepTheirDifferentOutputContracts() {
        List<String> input = Arrays.asList("BB", null, "Aa", "BB", null, "C", new String("Aa"));
        var output = SetMembership.firstOccurrences(input);
        assertEquals(Arrays.asList("BB", null, "Aa", "C"), output);
        assertThrows(UnsupportedOperationException.class, () -> output.add("X"));
        assertEquals(List.of(true, false, true, true), SetMembership.membership(input, Arrays.asList("Aa", "Z", null, "Aa")));
        assertEquals(List.of(), SetMembership.firstOccurrences(List.of()));
        assertThrows(NullPointerException.class, () -> SetMembership.firstOccurrences(null));
        assertThrows(NullPointerException.class, () -> SetMembership.membership(null, List.of()));
        assertThrows(NullPointerException.class, () -> SetMembership.membership(List.of(), null));
    }
    @Test void ownedTraceMatchesCollisionBoundaryAndRejectsInvalidCommands() {
        var trace = SetMembership.trace(List.of(
            new SetMembership.Operation(SetMembership.Action.ADD, "Aa"),
            new SetMembership.Operation(SetMembership.Action.ADD, "BB"),
            new SetMembership.Operation(SetMembership.Action.ADD, new String("Aa")),
            new SetMembership.Operation(SetMembership.Action.REMOVE, "Aa"),
            new SetMembership.Operation(SetMembership.Action.CONTAINS, "BB")));
        assertEquals(List.of(true, true, false, true, true), trace.stream().map(SetMembership.Step::result).toList());
        assertEquals(List.of(1, 2, 2, 1, 1), trace.stream().map(s -> s.after().size()).toList());
        assertEquals(1, trace.get(0).after().size());
        assertThrows(UnsupportedOperationException.class, trace::clear);
        assertThrows(IllegalArgumentException.class, () -> SetMembership.trace(Collections.nCopies(49, new SetMembership.Operation(SetMembership.Action.ADD, "x"))));
        assertThrows(NullPointerException.class, () -> new SetMembership.Operation(null, "x"));
        assertThrows(NullPointerException.class, () -> SetMembership.trace(Arrays.asList((SetMembership.Operation)null)));
        assertThrows(IllegalArgumentException.class, () -> new SetMembership.ChainedSet<>(0));
    }
    @Test void largeGrowthAndExtremesKeepAllEqualClasses() {
        var set = new SetMembership.ChainedSet<Integer>();
        set.add(Integer.MIN_VALUE); set.add(Integer.MAX_VALUE);
        for (int i = 0; i < 50000; i++) assertTrue(set.add(i));
        for (int i = 49999; i >= 0; i--) { assertTrue(set.contains(i)); assertTrue(set.remove(i)); }
        assertEquals(2, set.size()); assertTrue(set.contains(Integer.MIN_VALUE));
        assertTrue(set.contains(Integer.MAX_VALUE)); assertTrue(set.invariantHolds());
    }
}
