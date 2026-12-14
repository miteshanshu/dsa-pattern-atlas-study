package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class IntervalIntersectionPracticeTest {

    @Test
    void q15FirstExample() {
        assertEquals(Set.of(List.of(-1, -1, 2), List.of(-1, 0, 1)),
                new HashSet<>(Q15.threeSum(new int[] {-1, 0, 1, 2, -1, -4})));
    }

    @Test
    void q15WithNoTriple() {
        assertTrue(Q15.threeSum(new int[] {0, 1, 1}).isEmpty());
    }

    @Test
    void q15WithThreeZeros() {
        assertEquals(List.of(List.of(0, 0, 0)), Q15.threeSum(new int[] {0, 0, 0}));
    }

    @Test
    void q15WithFewerThanThreeValues() {
        assertTrue(Q15.threeSum(new int[] {0, 1}).isEmpty());
        assertTrue(Q15.threeSum(new int[0]).isEmpty());
    }

    @Test
    void q15ReturnsNoDuplicates() {
        List<List<Integer>> triples = Q15.threeSum(new int[] {-2, 0, 0, 2, 2, -2});
        assertEquals(triples.size(), new HashSet<>(triples).size());
        assertEquals(Set.of(List.of(-2, 0, 2)), new HashSet<>(triples));
    }

    @Test
    void q15MatchesABruteForceOnRandomCases() {
        Random random = new Random(15);
        for (int i = 0; i < 120; i++) {
            int size = random.nextInt(7);
            int[] nums = new int[size];
            for (int j = 0; j < size; j++) {
                nums[j] = random.nextInt(7) - 3;
            }
            Set<List<Integer>> expected = new HashSet<>();
            for (int a = 0; a < size; a++) {
                for (int b = a + 1; b < size; b++) {
                    for (int c = b + 1; c < size; c++) {
                        if (nums[a] + nums[b] + nums[c] == 0) {
                            int[] triple = {nums[a], nums[b], nums[c]};
                            Arrays.sort(triple);
                            expected.add(List.of(triple[0], triple[1], triple[2]));
                        }
                    }
                }
            }
            List<List<Integer>> got = Q15.threeSum(nums);
            assertEquals(expected, new HashSet<>(got), Arrays.toString(nums));
            assertEquals(got.size(), new HashSet<>(got).size(), Arrays.toString(nums));
        }
    }

    @Test
    void q392FirstExample() {
        assertTrue(Q392.isSubsequence("abc", "ahbgdc"));
    }

    @Test
    void q392SecondExample() {
        assertFalse(Q392.isSubsequence("axc", "ahbgdc"));
    }

    @Test
    void q392WithAnEmptyCandidate() {
        assertTrue(Q392.isSubsequence("", "anything"));
    }

    @Test
    void q392WithACandidateLongerThanTheText() {
        assertFalse(Q392.isSubsequence("abcd", "abc"));
    }

    @Test
    void q392MatchesABruteForceOnRandomCases() {
        Random random = new Random(392);
        for (int i = 0; i < 150; i++) {
            String text = randomString(random, random.nextInt(8));
            String candidate = randomString(random, random.nextInt(5));
            assertEquals(isSubsequenceSlow(candidate, text), Q392.isSubsequence(candidate, text),
                    candidate + " in " + text);
        }
    }

    private static String randomString(Random random, int size) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < size; i++) {
            out.append((char) ('a' + random.nextInt(3)));
        }
        return out.toString();
    }

    private static boolean isSubsequenceSlow(String candidate, String text) {
        List<int[]> positions = new ArrayList<>();
        int from = 0;
        for (int i = 0; i < candidate.length(); i++) {
            int found = text.indexOf(candidate.charAt(i), from);
            if (found < 0) {
                return false;
            }
            positions.add(new int[] {i, found});
            from = found + 1;
        }
        return positions.size() == candidate.length();
    }
}
