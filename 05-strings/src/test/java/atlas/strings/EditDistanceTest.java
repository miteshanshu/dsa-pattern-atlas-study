package atlas.strings;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class EditDistanceTest {
    private static List<String> binary(int max) {
        List<String> result = new ArrayList<>();
        for (int n = 0; n <= max; n++)
            for (int mask = 0; mask < (1 << n); mask++) {
                StringBuilder b = new StringBuilder();
                for (int i = 0; i < n; i++) b.append((mask & (1 << i)) == 0 ? 'a' : 'b');
                result.add(b.toString());
            }
        return result;
    }

    // Independent shortest-path oracle over actual edited strings, not a DP recurrence.
    private static Map<String, Integer> bfs(String start, int maxLength) {
        Map<String, Integer> distance = new HashMap<>();
        ArrayDeque<String> queue = new ArrayDeque<>();
        distance.put(start, 0); queue.add(start);
        while (!queue.isEmpty()) {
            String s = queue.remove();
            List<String> next = new ArrayList<>();
            for (int i = 0; i < s.length(); i++) {
                next.add(s.substring(0, i) + s.substring(i + 1));
                for (char c : new char[]{'a', 'b'})
                    next.add(s.substring(0, i) + c + s.substring(i + 1));
            }
            if (s.length() < maxLength)
                for (int i = 0; i <= s.length(); i++)
                    for (char c : new char[]{'a', 'b'})
                        next.add(s.substring(0, i) + c + s.substring(i));
            for (String t : next) if (distance.putIfAbsent(t, distance.get(s) + 1) == null) queue.add(t);
        }
        return distance;
    }

    private static void replay(String source, String target, EditDistance.Alignment result) {
        StringBuilder before = new StringBuilder(), after = new StringBuilder();
        int cost = 0;
        for (EditDistance.Step step : result.steps()) {
            before.append(step.before()); after.append(step.after());
            if (step.kind() != EditDistance.Kind.KEEP) cost++;
        }
        assertEquals(source, before.toString()); assertEquals(target, after.toString());
        assertEquals(result.distance(), cost);
        assertThrows(UnsupportedOperationException.class, () -> result.steps().clear());
    }

    @Test void officialExamplesAndOperationDistinctions() {
        assertEquals(3, EditDistance.distanceTable("horse", "ros"));
        assertEquals(5, EditDistance.distanceRolling("intention", "execution"));
        assertEquals(1, EditDistance.distanceTable("a", "b"));
        assertEquals(2, EditDistance.distanceTable("ab", "ba"));
        assertEquals(0, EditDistance.distanceTable("", ""));
        assertEquals(3, EditDistance.distanceRolling("", "abc"));
        assertEquals(3, EditDistance.distanceRolling("abc", ""));
    }

    @Test void all961BinaryPairsAgainstActualEditGraph() {
        List<String> inputs = binary(4);
        for (String a : inputs) {
            Map<String, Integer> oracle = bfs(a, 4);
            for (String b : inputs) {
                int expected = oracle.get(b);
                assertEquals(expected, EditDistance.distanceBrute(a, b), a + "/" + b);
                assertEquals(expected, EditDistance.distanceTable(a, b));
                assertEquals(expected, EditDistance.distanceRolling(a, b));
                var alignment = EditDistance.align(a, b);
                assertEquals(expected, alignment.distance()); replay(a, b, alignment);
            }
        }
    }

    @Test void seededRandomSymmetryBoundsAndWitness() {
        Random r = new Random(720024);
        for (int t = 0; t < 600; t++) {
            String a = random(r, r.nextInt(41)), b = random(r, r.nextInt(41));
            int expected = EditDistance.distanceTable(a, b);
            assertEquals(expected, EditDistance.distanceRolling(a, b));
            assertEquals(expected, EditDistance.distanceRolling(b, a));
            assertTrue(expected >= Math.abs(a.length() - b.length()));
            assertTrue(expected <= Math.max(a.length(), b.length()));
            var alignment = EditDistance.align(a, b);
            assertEquals(expected, alignment.distance()); replay(a, b, alignment);
        }
    }

    private static String random(Random r, int n) {
        StringBuilder b = new StringBuilder();
        while (b.length() < n) b.append((char) ('a' + r.nextInt(3)));
        return b.toString();
    }

    @Test void maximumSizesAndBruteBoundary() {
        String a = "a".repeat(500), b = "b".repeat(500);
        assertEquals(500, EditDistance.distanceTable(a, b));
        assertEquals(500, EditDistance.distanceRolling(a, b));
        assertEquals(0, EditDistance.distanceTable(a, a));
        replay(a, b, EditDistance.align(a, b));
        assertEquals(6, EditDistance.distanceBrute("aaaaaa", "bbbbbb"));
        assertThrows(IllegalArgumentException.class, () -> EditDistance.distanceBrute("a".repeat(7), "b".repeat(6)));
    }

    @Test void validationBeforeEmptyFastPaths() {
        for (String invalid : List.of("A", "a1", " ", "é", "😀", "a".repeat(501))) {
            assertThrows(IllegalArgumentException.class, () -> EditDistance.distanceTable("", invalid));
            assertThrows(IllegalArgumentException.class, () -> EditDistance.distanceRolling(invalid, ""));
            assertThrows(IllegalArgumentException.class, () -> EditDistance.align("", invalid));
            assertThrows(IllegalArgumentException.class, () -> EditDistance.distanceBrute(invalid, ""));
        }
        assertThrows(NullPointerException.class, () -> EditDistance.distanceTable(null, ""));
        assertThrows(NullPointerException.class, () -> EditDistance.distanceRolling("", null));
        assertThrows(NullPointerException.class, () -> EditDistance.align(null, ""));
        assertThrows(NullPointerException.class, () -> EditDistance.distanceBrute("", null));
    }

    @Test void alignmentOwnershipAndStepShape() {
        var step = new EditDistance.Step(EditDistance.Kind.INSERT, "", "a");
        List<EditDistance.Step> steps = new ArrayList<>(List.of(step));
        var alignment = new EditDistance.Alignment(1, steps); steps.clear();
        assertEquals(1, alignment.steps().size());
        assertThrows(IllegalArgumentException.class, () -> new EditDistance.Alignment(0, List.of(step)));
        assertThrows(IllegalArgumentException.class, () -> new EditDistance.Step(EditDistance.Kind.KEEP, "a", "b"));
        assertThrows(IllegalArgumentException.class, () -> new EditDistance.Step(EditDistance.Kind.INSERT, "a", "b"));
        assertThrows(IllegalArgumentException.class, () -> new EditDistance.Step(EditDistance.Kind.DELETE, "", ""));
        assertThrows(IllegalArgumentException.class, () -> new EditDistance.Step(EditDistance.Kind.REPLACE, "a", "a"));
        assertThrows(NullPointerException.class, () -> new EditDistance.Alignment(0, null));
    }
}
