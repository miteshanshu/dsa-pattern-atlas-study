package atlas.dupback;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class DuplicatePracticeTest {
    @Test
    void similarStringsExamples() {
        assertEquals(2, SimilarStrings.count(new String[] {"aba", "aabb", "abcd", "bac", "aabc"}));
        assertEquals(3, SimilarStrings.count(new String[] {"aabb", "ab", "ba"}));
        assertEquals(0, SimilarStrings.count(new String[] {"nba", "cba", "dba"}));
        assertEquals(0, SimilarStrings.count(new String[] {"a"}));
        assertEquals("ab", SimilarStrings.key("aabb"));
    }

    @Test
    void similarStringsRandomCasesAndRejectedInputs() {
        Random r = new Random(60);
        for (int round = 0; round < 200; round++) {
            String[] words = new String[1 + r.nextInt(8)];
            for (int i = 0; i < words.length; i++) {
                StringBuilder text = new StringBuilder();
                int length = 1 + r.nextInt(4);
                for (int j = 0; j < length; j++) text.append((char) ('a' + r.nextInt(4)));
                words[i] = text.toString();
            }
            assertEquals(DuplicateOracle.similarPairs(words), SimilarStrings.count(words));
        }
        assertThrows(IllegalArgumentException.class, () -> SimilarStrings.count(null));
        assertThrows(IllegalArgumentException.class, () -> SimilarStrings.count(new String[0]));
        assertThrows(IllegalArgumentException.class, () -> SimilarStrings.count(new String[SimilarStrings.LIMIT + 1]));
        assertThrows(IllegalArgumentException.class, () -> SimilarStrings.count(new String[] {""}));
        assertThrows(IllegalArgumentException.class, () -> SimilarStrings.count(new String[] {"Ab"}));
    }

    @Test
    void doubledPairsExamples() {
        assertFalse(DoubledPairs.canReorder(new int[] {3, 1, 3, 6}));
        assertFalse(DoubledPairs.canReorder(new int[] {2, 1, 2, 6}));
        assertTrue(DoubledPairs.canReorder(new int[] {4, -2, 2, -4}));
        assertTrue(DoubledPairs.canReorder(new int[] {0, 0}));
        assertTrue(DoubledPairs.canReorder(new int[] {1, 2, 1, 2, 3, 6}));
        assertTrue(DoubledPairs.canReorder(new int[] {1, 2, 1, 2}));
    }

    @Test
    void doubledPairsRandomCasesAndRejectedInputs() {
        Random r = new Random(60);
        for (int round = 0; round < 200; round++) {
            int[] arr = new int[2 + 2 * r.nextInt(4)];
            for (int i = 0; i < arr.length; i++) arr[i] = r.nextInt(13) - 6;
            assertEquals(DuplicateOracle.doubledPairsByMatching(arr), DoubledPairs.canReorder(arr));
        }
        assertThrows(IllegalArgumentException.class, () -> DoubledPairs.canReorder(null));
        assertThrows(IllegalArgumentException.class, () -> DoubledPairs.canReorder(new int[] {1, 2, 4}));
        assertThrows(IllegalArgumentException.class, () -> DoubledPairs.canReorder(new int[DoubledPairs.LIMIT + 2]));
        assertThrows(IllegalArgumentException.class, () -> DoubledPairs.canReorder(new int[] {1, 100_001}));
    }

    @Test
    void distributeExamples() {
        assertFalse(DistributeIntegers.canDistribute(new int[] {1, 2, 3, 4}, new int[] {2}));
        assertTrue(DistributeIntegers.canDistribute(new int[] {1, 2, 3, 3}, new int[] {2}));
        assertTrue(DistributeIntegers.canDistribute(new int[] {1, 1, 2, 2}, new int[] {2, 2}));
        assertTrue(DistributeIntegers.canDistribute(new int[] {1, 1}, new int[] {2}));
        assertFalse(DistributeIntegers.canDistribute(new int[] {1}, new int[] {2}));
        assertFalse(DistributeIntegers.canDistribute(new int[] {1, 1, 1}, new int[] {2, 2}));
    }

    @Test
    void distributeRandomCasesAndRejectedInputs() {
        Random r = new Random(60);
        for (int round = 0; round < 200; round++) {
            int[] nums = new int[1 + r.nextInt(8)];
            for (int i = 0; i < nums.length; i++) nums[i] = 1 + r.nextInt(4);
            int[] quantity = new int[1 + r.nextInt(5)];
            for (int i = 0; i < quantity.length; i++) quantity[i] = 1 + r.nextInt(3);
            assertEquals(DuplicateOracle.distributeByAssignment(nums, quantity),
                DistributeIntegers.canDistribute(nums, quantity));
        }
        assertThrows(IllegalArgumentException.class, () -> DistributeIntegers.canDistribute(null, new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> DistributeIntegers.canDistribute(new int[0], new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> DistributeIntegers.canDistribute(new int[] {1}, new int[0]));
        assertThrows(IllegalArgumentException.class, () -> DistributeIntegers.canDistribute(new int[] {1}, new int[11]));
        assertThrows(IllegalArgumentException.class, () -> DistributeIntegers.canDistribute(new int[] {0}, new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> DistributeIntegers.canDistribute(new int[] {1}, new int[] {0}));
    }
}
