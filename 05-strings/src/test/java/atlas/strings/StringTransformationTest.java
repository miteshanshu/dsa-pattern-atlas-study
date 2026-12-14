package atlas.strings;

import org.junit.jupiter.api.Test;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class StringTransformationTest {
    private static List<String> words(String alphabet, int length) {
        List<String> out = new ArrayList<>();
        out.add("");
        for (int n = 0; n < length; n++) {
            List<String> next = new ArrayList<>();
            for (String s : out) for (int k = 0; k < alphabet.length(); k++) next.add(s + alphabet.charAt(k));
            out = next;
        }
        return out;
    }

    private static Set<String> reachable(String start) {
        Set<String> seen = new HashSet<>();
        ArrayDeque<String> queue = new ArrayDeque<>();
        seen.add(start);
        queue.add(start);
        while (!queue.isEmpty()) {
            String s = queue.remove();
            for (int i = 0; i + 1 < s.length(); i++) {
                String pair = s.substring(i, i + 2);
                if (!pair.equals("XL") && !pair.equals("RX")) continue;
                String t = s.substring(0, i) + s.charAt(i + 1) + s.charAt(i) + s.substring(i + 2);
                if (seen.add(t)) queue.add(t);
            }
        }
        return seen;
    }

    private static void witness(String start, String target) {
        var plan = StringTransformation.planLR(start, target);
        assertTrue(plan.possible());
        char[] current = start.toCharArray();
        for (var step : plan.swaps()) {
            int i = step.leftIndex();
            assertTrue(i >= 0 && i + 1 < current.length);
            String pair = new String(current, i, 2);
            assertTrue(pair.equals("XL") || pair.equals("RX"));
            char c = current[i]; current[i] = current[i + 1]; current[i + 1] = c;
        }
        assertEquals(target, new String(current));
        assertThrows(UnsupportedOperationException.class, () -> plan.swaps().add(new StringTransformation.Swap(0)));
    }

    @Test void lrDecisionAndGreedyWitnessMatchCompleteMoveGraphThroughLengthFive() {
        for (int n = 0; n <= 5; n++) {
            List<String> all = words("LRX", n);
            for (String start : all) {
                Set<String> reach = reachable(start);
                for (String target : all) {
                    boolean expected = reach.contains(target);
                    assertEquals(expected, StringTransformation.canMoveLR(start, target), start + " / " + target);
                    if (expected) witness(start, target);
                    else {
                        var p = StringTransformation.planLR(start, target);
                        assertFalse(p.possible()); assertTrue(p.swaps().isEmpty());
                    }
                }
            }
        }
    }

    @Test void lrBoundariesAndDirectionAreNotCharacterMultisets() {
        assertFalse(StringTransformation.canMoveLR("LX", "XL"));
        assertFalse(StringTransformation.canMoveLR("XR", "RX"));
        assertFalse(StringTransformation.canMoveLR("LR", "RL"));
        assertFalse(StringTransformation.canMoveLR("X", "L"));
        assertFalse(StringTransformation.canMoveLR("", "X"));
        assertTrue(StringTransformation.canMoveLR("X".repeat(10000), "X".repeat(10000)));
        assertTrue(StringTransformation.canMoveLR("R" + "X".repeat(9999), "X".repeat(9999) + "R"));
        assertThrows(IllegalArgumentException.class, () -> StringTransformation.canMoveLR("?", ""));
        assertThrows(IllegalArgumentException.class, () -> StringTransformation.canMoveLR("", "?"));
        assertThrows(IllegalArgumentException.class, () -> StringTransformation.canMoveLR("X".repeat(10001), ""));
        assertThrows(NullPointerException.class, () -> StringTransformation.canMoveLR(null, ""));
        assertThrows(NullPointerException.class, () -> StringTransformation.canMoveLR("", null));
        assertThrows(IllegalArgumentException.class, () -> StringTransformation.planLR("X".repeat(201), "X".repeat(201)));
    }

    @Test void greedyWitnessSurvivesSeededLegalWalksAndQuadraticOutput() {
        Random random = new Random(522L);
        for (int t = 0; t < 300; t++) {
            char[] a = new char[40];
            for (int i = 0; i < a.length; i++) a[i] = "LRX".charAt(random.nextInt(3));
            String start = new String(a);
            for (int k = 0; k < 500; k++) {
                int i = random.nextInt(a.length - 1);
                if ((a[i] == 'X' && a[i + 1] == 'L') || (a[i] == 'R' && a[i + 1] == 'X')) {
                    char c = a[i]; a[i] = a[i + 1]; a[i + 1] = c;
                }
            }
            witness(start, new String(a));
        }
        String start = "R".repeat(100) + "X".repeat(100), target = "X".repeat(100) + "R".repeat(100);
        witness(start, target);
        assertEquals(10000, StringTransformation.planLR(start, target).swaps().size());
    }

    private static Set<String> subsequences(String s) {
        Set<String> out = new HashSet<>();
        for (int mask = 0; mask < (1 << s.length()); mask++) {
            StringBuilder b = new StringBuilder();
            for (int i = 0; i < s.length(); i++) if ((mask & (1 << i)) != 0) b.append(s.charAt(i));
            out.add(b.toString());
        }
        return out;
    }

    private static boolean subsequence(String kept, String s) {
        int i = 0;
        for (int j = 0; j < s.length() && i < kept.length(); j++) if (kept.charAt(i) == s.charAt(j)) i++;
        return i == kept.length();
    }

    private static void deletionCheck(String a, String b, int expected) {
        var p = StringTransformation.planDeletions(a, b);
        assertEquals(expected, p.operations());
        assertTrue(subsequence(p.retained(), a)); assertTrue(subsequence(p.retained(), b));
        assertEquals(expected, a.length() + b.length() - 2 * p.retained().length());
        assertEquals(expected, StringTransformation.minimumDeletionsRolling(a, b));
        if (a.length() + b.length() <= 18)
            assertEquals(expected, StringTransformation.minimumDeletionsDirect(a, b));
    }

    @Test void deletionMethodsMatchEnumeratedCommonSubsequencesThroughLengthFive() {
        List<String> all = new ArrayList<>();
        for (int n = 0; n <= 5; n++) all.addAll(words("ab", n));
        for (String a : all) {
            Set<String> left = subsequences(a);
            for (String b : all) {
                int best = 0;
                for (String candidate : subsequences(b)) if (left.contains(candidate)) best = Math.max(best, candidate.length());
                deletionCheck(a, b, a.length() + b.length() - 2 * best);
            }
        }
    }

    @Test void deletionKeepsUtf16UnitsWithoutSurrogateRepair() {
        String[] values = {"", "a", "\uD83D\uDE00", "\uDE00\uD83D", "\uD800", "\uDC00", "é", "e\u0301"};
        for (String a : values) for (String b : values) {
            int best = 0;
            for (String s : subsequences(a)) if (subsequences(b).contains(s)) best = Math.max(best, s.length());
            deletionCheck(a, b, a.length() + b.length() - 2 * best);
        }
    }

    @Test void deletionLimitsAndRepeatedCallsStayIndependent() {
        deletionCheck("a".repeat(500), "b".repeat(500), 1000);
        deletionCheck("a".repeat(500), "a".repeat(500), 0);
        deletionCheck("", "abc", 3);
        deletionCheck("sea", "eat", 2);
        deletionCheck("leetcode", "etco", 4);
        assertThrows(IllegalArgumentException.class, () -> StringTransformation.minimumDeletionsDirect("a".repeat(10), "b".repeat(9)));
        assertThrows(IllegalArgumentException.class, () -> StringTransformation.planDeletions("a".repeat(501), ""));
        assertThrows(IllegalArgumentException.class, () -> StringTransformation.minimumDeletionsRolling("", "a".repeat(501)));
        assertThrows(NullPointerException.class, () -> StringTransformation.planDeletions(null, ""));
        assertThrows(NullPointerException.class, () -> StringTransformation.minimumDeletionsRolling("", null));
    }
}
