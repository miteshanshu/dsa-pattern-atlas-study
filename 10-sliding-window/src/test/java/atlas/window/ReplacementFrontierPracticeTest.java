package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ReplacementFrontierPracticeTest {
    @Test void consecutiveRunExamplesAndDirectRangeOracle() {
        var solver = new ConsecutiveRuns();
        assertEquals(2, solver.maxPower("leetcode"));
        assertEquals(5, solver.maxPower("abbcccddddeeeeedcba"));
        assertEquals(500, solver.maxPower("z".repeat(500)));
        Random random = new Random(1446);
        for (int test = 0; test < 2000; test++) {
            StringBuilder s = new StringBuilder();
            for (int i = random.nextInt(18) + 1; i > 0; i--) s.append((char) ('a' + random.nextInt(4)));
            int expected = 0;
            for (int l = 0; l < s.length(); l++) for (int r = l + 1; r <= s.length(); r++) {
                boolean same = true;
                for (int i = l; i < r; i++) if (s.charAt(i) != s.charAt(l)) same = false;
                if (same) expected = Math.max(expected, r - l);
            }
            assertEquals(expected, solver.maxPower(s.toString()));
        }
    }

    @Test void uniformNativeExamplesAndLibraryCrossCheck() {
        var solver = new UniformReplacements();
        assertEquals(4, solver.characterReplacement("ABAB", 2));
        assertEquals(4, solver.characterReplacement("AABABBA", 1));
        String large = "AZ".repeat(50000);
        assertEquals(100000, solver.characterReplacement(large, 50000));
        assertEquals(1, solver.characterReplacement(large, 0));
        Random random = new Random(424);
        for (int test = 0; test < 2000; test++) {
            StringBuilder s = new StringBuilder();
            for (int i = random.nextInt(16) + 1; i > 0; i--) s.append((char) ('A' + random.nextInt(5)));
            int k = random.nextInt(s.length() + 1);
            assertEquals(ReplacementFrontier.quadratic(s.toString(), k).length(), solver.characterReplacement(s.toString(), k));
        }
    }

    private static String coverOracle(String s, String t) {
        String best = "";
        for (int l = 0; l < s.length(); l++) for (int r = l + 1; r <= s.length(); r++) {
            int[] count = new int[128];
            for (int i = l; i < r; i++) count[s.charAt(i)]++;
            boolean valid = true;
            for (int i = 0; i < t.length(); i++) if (--count[t.charAt(i)] < 0) valid = false;
            if (valid && (best.isEmpty() || r - l < best.length())) best = s.substring(l, r);
        }
        return best;
    }

    @Test void coverCountsMultiplicityAndReversesOptimizationDirection() {
        var solver = new OccurrenceCover();
        assertEquals("BANC", solver.minWindow("ADOBECODEBANC", "ABC"));
        assertEquals("a", solver.minWindow("a", "a"));
        assertEquals("", solver.minWindow("a", "aa"));
        assertEquals("AA", solver.minWindow("BAAC", "AA"));
        assertEquals("b", solver.minWindow("a".repeat(99999) + "b", "b"));
        assertEquals("", solver.minWindow("a".repeat(100000), "b".repeat(100000)));
        Random random = new Random(76);
        String alphabet = "AaB";
        for (int test = 0; test < 2000; test++) {
            StringBuilder s = new StringBuilder(), t = new StringBuilder();
            for (int i = random.nextInt(13) + 1; i > 0; i--) s.append(alphabet.charAt(random.nextInt(3)));
            for (int i = random.nextInt(5) + 1; i > 0; i--) t.append(alphabet.charAt(random.nextInt(3)));
            assertEquals(coverOracle(s.toString(), t.toString()), solver.minWindow(s.toString(), t.toString()));
        }
    }
}
