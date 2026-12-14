package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ReplacementFrontierTest {
    private static ReplacementFrontier.Range oracle(String s, int k) {
        int start = 0, length = 0;
        for (int l = 0; l < s.length(); l++) {
            for (int r = l + 1; r <= s.length(); r++) {
                boolean possible = false;
                for (char target = 'A'; target <= 'Z'; target++) {
                    int edits = 0;
                    for (int i = l; i < r; i++) if (s.charAt(i) != target) edits++;
                    if (edits <= k) possible = true;
                }
                if (possible && r - l > length) { start = l; length = r - l; }
            }
        }
        return new ReplacementFrontier.Range(start, start + length);
    }

    private static void check(String s, int k) {
        var expected = oracle(s, k);
        assertEquals(expected, ReplacementFrontier.quadratic(s, k), s + "/" + k);
        assertEquals(expected, ReplacementFrontier.byFixedTargets(s, k), s + "/" + k);
        assertEquals(expected, ReplacementFrontier.exact(s, k), s + "/" + k);
        assertEquals(expected.length(), ReplacementFrontier.historicalLength(s, k));
        var plan = ReplacementFrontier.plan(s, k);
        assertEquals(expected, plan.range());
        assertTrue(plan.editIndices().size() <= k);
        if (s.isEmpty()) { assertTrue(plan.target().isEmpty()); return; }
        int[] counts = new int[26];
        for (int i = expected.start(); i < expected.end(); i++) counts[s.charAt(i) - 'A']++;
        int target = 0;
        for (int i = 1; i < 26; i++) if (counts[i] > counts[target]) target = i;
        assertEquals(target + 'A', plan.target().orElseThrow());
        List<Integer> actual = new ArrayList<>();
        for (int i = expected.start(); i < expected.end(); i++) {
            if (s.charAt(i) != target + 'A') actual.add(i);
        }
        assertEquals(actual, plan.editIndices());
        char[] edited = s.toCharArray();
        for (int i : plan.editIndices()) edited[i] = (char) plan.target().orElseThrow();
        for (int i = expected.start(); i < expected.end(); i++) assertEquals(target + 'A', edited[i]);
    }

    @Test void examplesAndDeterministicPlan() {
        check("ABAB", 2); check("AABABBA", 1); check("ABAA", 0);
        check("", 0); check("A", 0); check("ZZZ", Integer.MAX_VALUE);
        var p = ReplacementFrontier.plan("ABBA", 2);
        assertEquals('A', p.target().orElseThrow());
        assertEquals(List.of(1, 2), p.editIndices());
        assertEquals(new ReplacementFrontier.Range(0, 4), ReplacementFrontier.exact("AABABBA", 1));
    }

    @Test void exhaustiveThreeLetterInputs() {
        for (int n = 0; n <= 6; n++) {
            int bound = 1; for (int i = 0; i < n; i++) bound *= 3;
            for (int mask = 0; mask < bound; mask++) {
                int value = mask; StringBuilder s = new StringBuilder();
                for (int i = 0; i < n; i++) { s.append((char) ('A' + value % 3)); value /= 3; }
                for (int k = 0; k <= n + 1; k++) check(s.toString(), k);
            }
        }
    }

    @Test void randomAlphabetAndLargeBudgets() {
        Random r = new Random(0x10_14);
        for (int test = 0; test < 600; test++) {
            int n = r.nextInt(13); StringBuilder s = new StringBuilder();
            for (int i = 0; i < n; i++) s.append((char) ('A' + r.nextInt(26)));
            check(s.toString(), test % 17 == 0 ? Integer.MAX_VALUE : r.nextInt(n + 2));
        }
    }

    @Test void exactTraceChecksAllRetainedStatesAndCaps() {
        String s = "AABABBA";
        var full = ReplacementFrontier.trace(s, 1, 99);
        assertEquals(7, full.processed()); assertEquals(7, full.steps().size());
        assertEquals(full.best(), ReplacementFrontier.trace(s, 1, 0).best());
        assertTrue(ReplacementFrontier.trace(s, 1, 0).steps().isEmpty());
        assertEquals(full.steps().subList(0, 2), ReplacementFrontier.trace(s, 1, 2).steps());
        int previousLeft = 0, removed = 0;
        for (var step : full.steps()) {
            int[] counts = new int[26];
            for (int i = step.left(); i < step.end(); i++) counts[s.charAt(i) - 'A']++;
            int target = 0;
            for (int i = 1; i < 26; i++) if (counts[i] > counts[target]) target = i;
            assertEquals('A' + target, step.target()); assertEquals(counts[target], step.maximum());
            assertEquals(step.end() - step.left() - counts[target], step.deficit());
            assertTrue(step.deficit() <= 1); assertEquals(step.left() - previousLeft, step.removed());
            assertEquals(oracle(s.substring(0, step.end()), 1), step.best());
            previousLeft = step.left(); removed += step.removed();
        }
        assertEquals(removed, full.removals());
        assertThrows(UnsupportedOperationException.class, () -> full.steps().clear());
        assertThrows(UnsupportedOperationException.class, () -> ReplacementFrontier.plan(s, 1).editIndices().clear());
    }

    @Test void validateWholeInputEvenWithZeroRetention() {
        assertThrows(NullPointerException.class, () -> ReplacementFrontier.exact(null, 0));
        assertThrows(IllegalArgumentException.class, () -> ReplacementFrontier.trace("", -1, 0));
        assertThrows(IllegalArgumentException.class, () -> ReplacementFrontier.trace("", 0, -1));
        for (String s : List.of("a", "A B", "A\0", "A\uD83D\uDE00", "A[")) {
            assertThrows(IllegalArgumentException.class, () -> ReplacementFrontier.trace(s, Integer.MAX_VALUE, 0));
            assertThrows(IllegalArgumentException.class, () -> ReplacementFrontier.quadratic(s, 0));
            assertThrows(IllegalArgumentException.class, () -> ReplacementFrontier.byFixedTargets(s, 0));
            assertThrows(IllegalArgumentException.class, () -> ReplacementFrontier.historicalLength(s, 0));
        }
    }

    @Test void recordShapeAndDefensiveCopies() {
        var range = new ReplacementFrontier.Range(0, 3);
        List<Integer> edits = new ArrayList<>(List.of(1));
        var p = new ReplacementFrontier.Plan(range, OptionalInt.of('A'), edits); edits.clear();
        assertEquals(List.of(1), p.editIndices());
        assertThrows(IllegalArgumentException.class, () -> new ReplacementFrontier.Range(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> new ReplacementFrontier.Plan(range, OptionalInt.empty(), List.of()));
        assertThrows(IllegalArgumentException.class, () -> new ReplacementFrontier.Plan(range, OptionalInt.of('A'), List.of(2, 1)));
        assertThrows(IllegalArgumentException.class, () -> new ReplacementFrontier.Plan(new ReplacementFrontier.Range(2, 2), OptionalInt.empty(), List.of()));
        assertThrows(IllegalArgumentException.class, () -> new ReplacementFrontier.Trace(range, 2, 0, List.of()));
    }

    @Test void officialMaximumAndWitnessVersusHistoricalPositions() {
        String s = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".repeat(3846) + "ABCD";
        assertEquals(100000, s.length());
        assertEquals(100000, ReplacementFrontier.exact(s, Integer.MAX_VALUE).length());
        assertEquals(1, ReplacementFrontier.exact(s, 0).length());
        assertEquals(100000, ReplacementFrontier.historicalLength(s, 100000));
        assertEquals(2, ReplacementFrontier.plan("ABBA", 2).editIndices().size());
        assertEquals(4, ReplacementFrontier.historicalLength("AABABBA", 1));
        assertEquals(2, 4 - 2); // Final historical ABBA needs two edits, not one.
    }
}
