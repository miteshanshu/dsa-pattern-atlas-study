package atlas.combdup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class CombinationSumIITest {
    private static String sortedText(List<List<Integer>> lists) {
        List<String> parts = new ArrayList<>();
        for (List<Integer> one : lists) {
            parts.add(one.toString());
        }
        Collections.sort(parts);
        return parts.toString();
    }

    @Test
    void naiveRepeatsWhereTheSkipDoesNot() {
        int[] repeated = {10, 1, 2, 7, 6, 1, 5};
        assertEquals(6, CombinationSumII.naive(repeated, 8).combinations().size());
        CombinationSumII.Result distinct = CombinationSumII.distinct(repeated, 8);
        assertEquals(List.of(List.of(1, 1, 6), List.of(1, 2, 5), List.of(1, 7), List.of(2, 6)), distinct.combinations());
        assertEquals(17, distinct.calls());
        assertEquals(3, distinct.depth());
        assertEquals(distinct.combinations(), CombinationSumII.distinctByPickSkip(repeated, 8).combinations());
    }

    @Test
    void bothFormsAgreeWithTheMaskAndTheCount() {
        Random random = new Random(1063);
        for (int round = 0; round < 300; round++) {
            int size = 1 + random.nextInt(6);
            int[] candidates = new int[size];
            for (int i = 0; i < size; i++) {
                candidates[i] = 1 + random.nextInt(6);
            }
            int target = random.nextInt(21);
            List<List<Integer>> want = ComboDupOracle.byMask(candidates, target);
            assertEquals(sortedText(want), sortedText(CombinationSumII.distinct(candidates, target).combinations()));
            assertEquals(sortedText(want), sortedText(CombinationSumII.distinctByPickSkip(candidates, target).combinations()));
            assertEquals(want.size(), CombinationSumII.countDistinct(candidates, target));
        }
    }

    @Test
    void manyCopiesOfOneValue() {
        assertEquals(1, CombinationSumII.countDistinct(new int[] {2, 2, 2, 2}, 6));
        assertEquals(1, CombinationSumII.distinct(new int[] {2, 2, 2, 2}, 6).combinations().size());
        assertEquals(List.of(List.of(2, 2, 2)), CombinationSumII.distinct(new int[] {2, 2, 2, 2}, 6).combinations());
        assertEquals(1, CombinationSumII.countDistinct(new int[] {5}, 0));
        assertEquals(0, CombinationSumII.countDistinct(new int[] {5}, 4));
    }

    @Test
    void rejectsBadInput() {
        assertThrows(IllegalArgumentException.class, () -> CombinationSumII.distinct(null, 5));
        assertThrows(IllegalArgumentException.class, () -> CombinationSumII.distinct(new int[] {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, 5));
        assertThrows(IllegalArgumentException.class, () -> CombinationSumII.distinct(new int[] {1}, CombinationSumII.MAX_TARGET + 1));
        assertThrows(IllegalArgumentException.class, () -> CombinationSumII.distinct(new int[] {0}, 5));
        assertThrows(IllegalArgumentException.class, () -> CombinationSumII.countDistinct(null, 5));
    }

    @Test
    void traceShowsTheSkip() {
        List<String> lines = CombinationSumII.trace(new int[] {1, 1, 2, 5}, 3);
        assertTrue(lines.contains("skip duplicate 1 at index 1"));
        assertTrue(lines.contains("answer [1, 2]"));
        assertEquals(10, lines.size());
    }
}
