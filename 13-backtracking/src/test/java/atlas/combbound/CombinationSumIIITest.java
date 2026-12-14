package atlas.combbound;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the sixth lesson of chapter 13: exactly k different numbers from 1 to 9 that add up to n. */
class CombinationSumIIITest {
    @Test
    void officialCasesOfTheRow() {
        assertEquals(List.of(List.of(1, 2, 4)), CombinationSumIII.pruned(3, 7).combinations());
        assertEquals(List.of(List.of(1, 2, 6), List.of(1, 3, 5), List.of(2, 3, 4)), CombinationSumIII.pruned(3, 9).combinations());
        assertEquals(List.of(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9)), CombinationSumIII.pruned(9, 45).combinations());
        assertTrue(CombinationSumIII.pruned(4, 1).combinations().isEmpty());
        assertEquals(1, CombinationSumIII.pruned(2, 3).combinations().size());
        assertEquals(5, CombinationSumIII.pruned(3, 7).calls());
        assertEquals(3, CombinationSumIII.pruned(3, 7).depth());
        assertEquals(512, CombinationSumIII.bySubsets(3, 7).calls());
    }

    @Test
    void bothFormsAgreeWithTheTables() {
        Random random = new Random(4064);
        for (int round = 0; round < 300; round++) {
            int k = 1 + random.nextInt(CombinationSumIII.MAX_K);
            int n = 1 + random.nextInt(CombinationSumIII.MAX_N);
            long byDp = BoundOracle.countByDp(k, n);
            assertEquals(byDp, BoundOracle.countByMask(k, n), k + " " + n);
            assertEquals(byDp, CombinationSumIII.countPruned(k, n), k + " " + n);
            List<List<Integer>> bounded = CombinationSumIII.pruned(k, n).combinations();
            List<List<Integer>> plain = CombinationSumIII.bySubsets(k, n).combinations();
            assertEquals(byDp, bounded.size(), k + " " + n);
            assertEquals(BoundOracle.sortedTexts(plain), BoundOracle.sortedTexts(bounded), k + " " + n);
        }
    }

    @Test
    void everyAnswerIsStrictlyIncreasingAndInRange() {
        for (int k = 1; k <= CombinationSumIII.MAX_K; k++) {
            for (int n = 1; n <= CombinationSumIII.MAX_N; n++) {
                List<List<Integer>> answers = CombinationSumIII.pruned(k, n).combinations();
                List<String> seen = new ArrayList<>();
                for (List<Integer> answer : answers) {
                    assertEquals(k, answer.size(), k + " " + n);
                    int sum = 0;
                    int previous = 0;
                    for (int value : answer) {
                        assertTrue(value > previous && value >= 1 && value <= 9, answer.toString());
                        previous = value;
                        sum += value;
                    }
                    assertEquals(n, sum, answer.toString());
                    assertTrue(!seen.contains(answer.toString()), "repeated answer " + answer);
                    seen.add(answer.toString());
                }
            }
        }
    }

    @Test
    void rejectsBadInput() {
        assertThrows(IllegalArgumentException.class, () -> CombinationSumIII.pruned(0, 7));
        assertThrows(IllegalArgumentException.class, () -> CombinationSumIII.pruned(10, 7));
        assertThrows(IllegalArgumentException.class, () -> CombinationSumIII.pruned(3, 0));
        assertThrows(IllegalArgumentException.class, () -> CombinationSumIII.pruned(3, 46));
        assertThrows(IllegalArgumentException.class, () -> CombinationSumIII.countPruned(3, 46));
    }

    @Test
    void traceShowsTheBounds() {
        List<String> lines = CombinationSumIII.trace(3, 7);
        assertEquals(9, lines.size());
        assertTrue(lines.contains("answer [1, 2, 4]"), lines.toString());
        assertTrue(lines.contains("stop at 3 with 2 slots open and 6 left, the smallest sum is 7"), lines.toString());
        assertTrue(lines.contains("stop at 2 with 3 slots open and 7 left, the smallest sum is 9"), lines.toString());
    }
}
