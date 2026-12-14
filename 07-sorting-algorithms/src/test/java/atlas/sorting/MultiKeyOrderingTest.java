package atlas.sorting;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class MultiKeyOrderingTest {
    private static List<MultiKeyOrdering.Row> reference(List<MultiKeyOrdering.Row> input, MultiKeyOrdering.Tie tie) {
        List<MultiKeyOrdering.Row> remaining = new ArrayList<>(input), out = new ArrayList<>();
        while (!remaining.isEmpty()) {
            int best = 0;
            for (int i = 1; i < remaining.size(); i++) {
                var a = remaining.get(i); var b = remaining.get(best);
                boolean before = a.group() < b.group();
                if (a.group() == b.group()) {
                    before = a.score() > b.score();
                    if (a.score() == b.score() && tie == MultiKeyOrdering.Tie.LABEL_ASCENDING) {
                        before = a.label() != null && (b.label() == null || a.label().compareTo(b.label()) < 0);
                    }
                }
                if (before) best = i;
            }
            out.add(remaining.remove(best));
        }
        return out;
    }

    @Test void alternativesMatchIndependentSelectionAndPreserveOwnership() {
        Random random = new Random(7112026);
        for (int trial = 0; trial < 6000; trial++) {
            List<MultiKeyOrdering.Row> input = new ArrayList<>();
            for (int i = random.nextInt(42); i > 0; i--) input.add(new MultiKeyOrdering.Row(
                    random.nextInt(7) - 3, random.nextInt(9) - 4,
                    random.nextInt(5) == 0 ? null : "v" + random.nextInt(5)));
            List<MultiKeyOrdering.Row> before = new ArrayList<>(input);
            for (var tie : MultiKeyOrdering.Tie.values()) {
                var expected = reference(input, tie);
                assertEquals(expected, MultiKeyOrdering.sorted(input, tie));
                assertEquals(expected, MultiKeyOrdering.insertion(input, tie));
                assertEquals(expected, MultiKeyOrdering.stablePasses(input, tie));
                var measured = MultiKeyOrdering.measured(input, tie);
                assertEquals(expected, measured.rows());
                assertTrue(measured.comparisons() >= 0);
                if (input.size() > 32) assertTrue(measured.decisions().isEmpty());
                else assertEquals(measured.comparisons(), measured.decisions().size());
                assertThrows(UnsupportedOperationException.class, () -> measured.rows().add(new MultiKeyOrdering.Row(0, 0, null)));
                assertThrows(UnsupportedOperationException.class, () -> measured.decisions().clear());
            }
            assertEquals(before, input);
        }
    }

    @Test void comparatorLawsNullFieldsExtremesAndTraceBoundary() {
        List<MultiKeyOrdering.Row> rows = new ArrayList<>();
        for (int group : new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE}) {
            for (long score : new long[]{Long.MIN_VALUE, 0, Long.MAX_VALUE}) {
                for (String label : Arrays.asList(null, "a", "z")) rows.add(new MultiKeyOrdering.Row(group, score, label));
            }
        }
        for (var tie : MultiKeyOrdering.Tie.values()) {
            var c = MultiKeyOrdering.comparator(tie);
            for (var a : rows) for (var b : rows) {
                assertEquals(-Integer.signum(c.compare(b, a)), Integer.signum(c.compare(a, b)));
                for (var z : rows) {
                    int ab = c.compare(a,b), bz = c.compare(b,z), az = c.compare(a,z);
                    if (ab <= 0 && bz <= 0) assertTrue(az <= 0);
                    if (ab == 0) assertEquals(Integer.signum(az), Integer.signum(bz));
                }
            }
        }
        var a = new MultiKeyOrdering.Row(1, 5, "z"); var b = new MultiKeyOrdering.Row(1, 5, "a");
        assertEquals(0, MultiKeyOrdering.comparator(MultiKeyOrdering.Tie.INPUT_ORDER).compare(a,b));
        assertNotEquals(a,b);
        assertSame(a, MultiKeyOrdering.sorted(List.of(a,b), MultiKeyOrdering.Tie.INPUT_ORDER).get(0));
        assertSame(b, MultiKeyOrdering.sorted(List.of(a,b), MultiKeyOrdering.Tie.LABEL_ASCENDING).get(0));
        assertFalse(MultiKeyOrdering.measured(Collections.nCopies(32, a), MultiKeyOrdering.Tie.INPUT_ORDER).decisions().isEmpty());
        assertTrue(MultiKeyOrdering.measured(Collections.nCopies(33, a), MultiKeyOrdering.Tie.INPUT_ORDER).decisions().isEmpty());
        assertThrows(NullPointerException.class, () -> MultiKeyOrdering.sorted(null, MultiKeyOrdering.Tie.INPUT_ORDER));
        assertThrows(NullPointerException.class, () -> MultiKeyOrdering.sorted(Arrays.asList(a, null), MultiKeyOrdering.Tie.INPUT_ORDER));
        assertThrows(NullPointerException.class, () -> MultiKeyOrdering.sorted(List.of(), null));
        List<MultiKeyOrdering.Row> large = new ArrayList<>();
        for (int i = 99999; i >= 0; i--) large.add(new MultiKeyOrdering.Row(i, i, "x"));
        var sorted = MultiKeyOrdering.sorted(large, MultiKeyOrdering.Tie.INPUT_ORDER);
        assertEquals(0, sorted.get(0).group()); assertEquals(99999, sorted.get(99999).group());
        assertEquals(99999, large.get(0).group());
    }

    @Test void native1337MatchesCountingAndDirectSelection() {
        var solver = new atlas.sorting.adapters.multiconditionrows.Solution();
        Random random = new Random(1337711);
        for (int trial = 0; trial < 7000; trial++) {
            int m = 2 + random.nextInt(12), n = 2 + random.nextInt(12), k = 1 + random.nextInt(m);
            int[][] mat = new int[m][n];
            int[] counts = new int[m];
            for (int i = 0; i < m; i++) { counts[i] = random.nextInt(n + 1); Arrays.fill(mat[i], 0, counts[i], 1); }
            int[][] before = Arrays.stream(mat).map(int[]::clone).toArray(int[][]::new);
            int[] expected = new int[k]; boolean[] used = new boolean[m];
            for (int i = 0; i < k; i++) {
                int best = -1;
                for (int j = 0; j < m; j++) if (!used[j] && (best < 0 || counts[j] < counts[best])) best = j;
                used[best] = true; expected[i] = best;
            }
            assertArrayEquals(expected, solver.kWeakestRows(mat,k));
            assertTrue(Arrays.deepEquals(before, mat));
        }
        assertArrayEquals(new int[]{2,0,3}, solver.kWeakestRows(new int[][]{{1,1,0,0,0},{1,1,1,1,0},{1,0,0,0,0},{1,1,0,0,0},{1,1,1,1,1}},3));
        assertArrayEquals(new int[]{0,2}, solver.kWeakestRows(new int[][]{{1,0,0,0},{1,1,1,1},{1,0,0,0},{1,0,0,0}},2));
        int[] indices = new int[100]; for (int i = 0; i < 100; i++) indices[i] = i;
        assertArrayEquals(indices, solver.kWeakestRows(new int[100][100],100));
    }

    private static String[] logOracle(String[] logs) {
        List<String> letters = new ArrayList<>(), digits = new ArrayList<>(), out = new ArrayList<>();
        for (String log : logs) {
            char first = log.charAt(log.indexOf(' ') + 1);
            if (first >= '0' && first <= '9') digits.add(log); else letters.add(log);
        }
        while (!letters.isEmpty()) {
            int best = 0;
            for (int i = 1; i < letters.size(); i++) {
                String a = letters.get(i), b = letters.get(best);
                String ac = a.substring(a.indexOf(' ') + 1), bc = b.substring(b.indexOf(' ') + 1);
                int compare = ac.compareTo(bc);
                if (compare < 0 || (compare == 0 && a.substring(0,a.indexOf(' ')).compareTo(b.substring(0,b.indexOf(' '))) < 0)) best = i;
            }
            out.add(letters.remove(best));
        }
        out.addAll(digits); return out.toArray(String[]::new);
    }

    @Test void native937MatchesPartitionAndSelectionOracle() {
        var solver = new atlas.sorting.adapters.multiconditionlogs.Solution();
        Random random = new Random(937711);
        for (int trial = 0; trial < 7000; trial++) {
            String[] logs = new String[1 + random.nextInt(30)];
            for (int i = 0; i < logs.length; i++) {
                String content = random.nextBoolean() ? "a" + (char)('a'+random.nextInt(4)) + " b" : random.nextInt(10) + " 3";
                logs[i] = "id" + random.nextInt(8) + " " + content;
            }
            String[] before = logs.clone();
            assertArrayEquals(logOracle(logs), solver.reorderLogFiles(logs));
            assertArrayEquals(before, logs);
        }
        assertArrayEquals(new String[]{"let1 art can","let3 art zero","let2 own kit dig","dig1 8 1 5 1","dig2 3 6"},
                solver.reorderLogFiles(new String[]{"dig1 8 1 5 1","let1 art can","dig2 3 6","let2 own kit dig","let3 art zero"}));
        assertArrayEquals(new String[]{"g1 act car","a8 act zoo","ab1 off key dog","a1 9 2 3 1","zo4 4 7"},
                solver.reorderLogFiles(new String[]{"a1 9 2 3 1","g1 act car","zo4 4 7","ab1 off key dog","a8 act zoo"}));
        String[] maximum = new String[100]; for (int i = 0; i < 100; i++) maximum[i] = "x" + i + " " + "a".repeat(95);
        assertArrayEquals(logOracle(maximum), solver.reorderLogFiles(maximum));
    }

    private static int envelopeOracle(int[][] a) {
        int[] memo = new int[a.length]; int best = 0;
        for (int i = 0; i < a.length; i++) best = Math.max(best, envelopeDepth(a, i, memo));
        return best;
    }
    private static int envelopeDepth(int[][] a, int i, int[] memo) {
        if (memo[i] != 0) return memo[i];
        int best = 1;
        for (int j = 0; j < a.length; j++) if (a[j][0] < a[i][0] && a[j][1] < a[i][1]) best = Math.max(best, 1 + envelopeDepth(a,j,memo));
        return memo[i] = best;
    }

    @Test void native354MatchesUnsortedDominanceDagAndEqualWidthBoundaries() {
        var solver = new atlas.sorting.adapters.multiconditionenvelopes.Solution();
        Random random = new Random(354711);
        for (int trial = 0; trial < 10000; trial++) {
            int[][] a = new int[1 + random.nextInt(22)][2];
            for (int[] row : a) { row[0] = 1 + random.nextInt(10); row[1] = 1 + random.nextInt(10); }
            int[][] before = Arrays.stream(a).map(int[]::clone).toArray(int[][]::new);
            assertEquals(envelopeOracle(a), solver.maxEnvelopes(a));
            assertTrue(Arrays.deepEquals(before, a));
        }
        assertEquals(3, solver.maxEnvelopes(new int[][]{{5,4},{6,4},{6,7},{2,3}}));
        assertEquals(1, solver.maxEnvelopes(new int[][]{{1,1},{1,1},{1,1}}));
        assertEquals(1, solver.maxEnvelopes(new int[][]{{2,1},{2,2},{2,3}}));
        int[][] chain = new int[100000][2], sameWidth = new int[100000][2];
        for (int i = 0; i < chain.length; i++) { chain[i] = new int[]{i+1,i+1}; sameWidth[i] = new int[]{1,i+1}; }
        assertEquals(100000, solver.maxEnvelopes(chain));
        assertEquals(1, solver.maxEnvelopes(sameWidth));
    }
}
