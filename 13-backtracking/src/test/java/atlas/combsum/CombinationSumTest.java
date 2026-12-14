package atlas.combsum;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class CombinationSumTest {
    @Test
    void withReuseOnSeven() {
        CombinationSum.Result result = CombinationSum.withReuse(new int[] {2, 3, 6, 7}, 7);
        assertEquals(2, result.combinations().size());
        assertEquals(List.of(List.of(2, 2, 3), List.of(7)), result.combinations());
        assertEquals(55, result.calls());
        assertEquals(4, result.depth());
    }

    @Test
    void withoutReuseOnSeven() {
        CombinationSum.Result result = CombinationSum.withoutReuse(new int[] {2, 3, 6, 7}, 7);
        assertEquals(1, result.combinations().size());
        assertEquals(List.of(List.of(7)), result.combinations());
    }

    @Test
    void countAgreesWithTheMultisetOracle() {
        Random random = new Random(1062);
        for (int round = 0; round < 300; round++) {
            int size = 1 + random.nextInt(4);
            int[] candidates = new int[size];
            for (int i = 0; i < size; i++) {
                candidates[i] = 1 + random.nextInt(6);
            }
            int target = random.nextInt(21);
            List<List<Integer>> want = ComboOracle.multisets(candidates, target);
            assertEquals(want.size(), CombinationSum.withReuse(candidates, target).combinations().size());
            assertEquals(want.size(), CombinationSum.countWithReuse(candidates, target));
        }
    }

    @Test
    void rejectsBadInput() {
        assertThrows(IllegalArgumentException.class, () -> CombinationSum.withReuse(null, 5));
        assertThrows(IllegalArgumentException.class, () -> CombinationSum.withReuse(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9}, 5));
        assertThrows(IllegalArgumentException.class, () -> CombinationSum.withReuse(new int[] {2}, CombinationSum.MAX_TARGET + 1));
        assertThrows(IllegalArgumentException.class, () -> CombinationSum.withReuse(new int[] {0}, 5));
        assertEquals(1, CombinationSum.withReuse(new int[] {5}, 5).combinations().size());
        assertEquals(1, CombinationSum.countWithReuse(new int[] {5}, 0));
    }

    @Test
    void traceShowsTheDecisions() {
        List<String> lines = CombinationSum.trace(new int[] {2, 3}, 5);
        assertTrue(lines.contains("take 2 at index 0 again"));
        assertTrue(lines.contains("skip 2 at index 0"));
        assertTrue(lines.contains("answer [2, 3]"));
        assertTrue(lines.size() > 10);
    }
}
