package atlas.backtrack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class BacktrackPracticeTest {
    private static Set<String> asSet(List<String> lines) {
        return new HashSet<>(lines);
    }

    @Test
    void tripletExamples() {
        assertEquals(4, GoodTriplets.count(new int[] {3, 0, 1, 1, 9, 7}, 7, 2, 3));
        assertEquals(0, GoodTriplets.count(new int[] {1, 1, 2, 2, 3}, 0, 0, 1));
        assertEquals(1, GoodTriplets.count(new int[] {1, 2, 3}, 1, 1, 2));
        assertEquals(0, GoodTriplets.count(new int[] {1, 2, 3}, 0, 1, 2));
    }

    @Test
    void tripletRandomCasesAndRejectedInputs() {
        Random r = new Random(59);
        for (int round = 0; round < 200; round++) {
            int[] arr = new int[3 + r.nextInt(10)];
            for (int i = 0; i < arr.length; i++) arr[i] = r.nextInt(11);
            int a = r.nextInt(11);
            int b = r.nextInt(11);
            int c = r.nextInt(11);
            assertEquals(BacktrackOracle.triples(arr, a, b, c), GoodTriplets.count(arr, a, b, c));
        }
        assertThrows(IllegalArgumentException.class, () -> GoodTriplets.count(null, 1, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> GoodTriplets.count(new int[] {1, 2}, 1, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> GoodTriplets.count(new int[GoodTriplets.LIMIT + 1], 1, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> GoodTriplets.count(new int[] {1, 2, 3}, -1, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> GoodTriplets.count(new int[] {1, 2, 3}, 1, 1, 1001));
    }

    @Test
    void letterCaseExamples() {
        assertEquals(List.of("a1b2", "a1B2", "A1b2", "A1B2"), LetterCasePermutation.permute("a1b2"));
        assertEquals(List.of("3z4", "3Z4"), LetterCasePermutation.permute("3z4"));
        assertEquals(List.of("ab", "aB", "Ab", "AB"), LetterCasePermutation.permute("ab"));
        assertEquals(List.of("A", "a"), LetterCasePermutation.permute("A"));
        assertEquals(List.of("12"), LetterCasePermutation.permute("12"));
    }

    @Test
    void letterCaseRandomCasesAndRejectedInputs() {
        Random r = new Random(59);
        String pool = "abcXYZ019";
        for (int round = 0; round < 200; round++) {
            int length = 1 + r.nextInt(6);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) text.append(pool.charAt(r.nextInt(pool.length())));
            String s = text.toString();
            List<String> got = LetterCasePermutation.permute(s);
            List<String> want = BacktrackOracle.caseStrings(s);
            assertEquals(want.size(), got.size());
            assertEquals(asSet(want), asSet(got));
        }
        assertThrows(IllegalArgumentException.class, () -> LetterCasePermutation.permute(null));
        assertThrows(IllegalArgumentException.class, () -> LetterCasePermutation.permute(""));
        assertThrows(IllegalArgumentException.class, () -> LetterCasePermutation.permute("abcdefghijklm"));
        assertThrows(IllegalArgumentException.class, () -> LetterCasePermutation.permute("a-b"));
    }

    @Test
    void goodSubsetsExamples() {
        assertEquals(6, GoodSubsets.count(new int[] {1, 2, 3, 4}));
        assertEquals(5, GoodSubsets.count(new int[] {4, 2, 3, 15}));
        assertEquals(1, GoodSubsets.count(new int[] {2}));
        assertEquals(0, GoodSubsets.count(new int[] {1}));
        assertEquals(0, GoodSubsets.count(new int[] {4}));
        assertEquals(5, GoodSubsets.count(new int[] {2, 2, 3}));
    }

    @Test
    void goodSubsetsRandomCasesAndTheLongArray() {
        Random r = new Random(59);
        for (int round = 0; round < 200; round++) {
            int[] nums = new int[1 + r.nextInt(10)];
            for (int i = 0; i < nums.length; i++) nums[i] = 1 + r.nextInt(30);
            assertEquals(BacktrackOracle.goodSubsetsByIndexSubsets(nums), GoodSubsets.count(nums));
        }
        int[] longArray = new int[GoodSubsets.LIMIT];
        for (int i = 0; i < longArray.length; i++) longArray[i] = i % 2 == 0 ? 2 : 1;
        long ones = 1;
        for (int i = 0; i < 50000; i++) ones = ones * 2 % 1_000_000_007L;
        assertEquals((int) (50000L * ones % 1_000_000_007L), GoodSubsets.count(longArray));
        assertThrows(IllegalArgumentException.class, () -> GoodSubsets.count(null));
        assertThrows(IllegalArgumentException.class, () -> GoodSubsets.count(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> GoodSubsets.count(new int[] {0}));
        assertThrows(IllegalArgumentException.class, () -> GoodSubsets.count(new int[] {31}));
        assertThrows(IllegalArgumentException.class, () -> GoodSubsets.count(new int[GoodSubsets.LIMIT + 1]));
    }
}
