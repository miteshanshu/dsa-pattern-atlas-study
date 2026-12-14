package atlas.dupback;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import atlas.dupback.DuplicateSubsets.Result;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DuplicateSubsetsTest {
    private static List<String> sorted(List<List<Integer>> subsets) {
        List<String> lines = new ArrayList<>();
        for (List<Integer> one : subsets) lines.add(one.toString());
        lines.sort(null);
        return lines;
    }

    @Test
    void theLessonNumbers() {
        int[] a = {1, 2, 2};
        Result without = DuplicateSubsets.withoutSkipping(a);
        Result with = DuplicateSubsets.withSkipping(a);
        assertEquals(8, without.subsets().size());
        assertEquals(8, without.calls());
        assertEquals(3, without.depth());
        assertEquals(6, with.subsets().size());
        assertEquals(6, with.calls());
        assertEquals(3, with.depth());
        assertEquals(6, DuplicateSubsets.distinctCount(a));
        assertEquals(List.of(List.of(), List.of(1), List.of(1, 2), List.of(1, 2, 2), List.of(2), List.of(2, 2)), with.subsets());
        assertEquals(List.of("subset []", "subset [1]", "subset [1, 2]", "subset [1, 2, 2]", "skip 2 at position 2",
            "subset [2]", "subset [2, 2]", "skip 2 at position 2"), DuplicateSubsets.trace(a));
        assertEquals(4, DuplicateSubsets.distinctCount(new int[] {1, 1, 1}));
        assertEquals(4, DuplicateSubsets.withSkipping(new int[] {1, 1, 1}).subsets().size());
        assertEquals(8, DuplicateSubsets.withSkipping(new int[] {3, 1, 2}).subsets().size());
        assertEquals(1, DuplicateSubsets.withSkipping(new int[0]).subsets().size());
        assertEquals(1, DuplicateSubsets.withSkipping(new int[0]).calls());
        assertEquals(0, DuplicateSubsets.withSkipping(new int[0]).depth());
        assertEquals(1, DuplicateSubsets.distinctCount(new int[0]));
    }

    @Test
    void rejectedInputs() {
        assertThrows(IllegalArgumentException.class, () -> DuplicateSubsets.withoutSkipping(null));
        assertThrows(IllegalArgumentException.class, () -> DuplicateSubsets.withSkipping(null));
        assertThrows(IllegalArgumentException.class, () -> DuplicateSubsets.distinctCount(null));
        assertThrows(IllegalArgumentException.class, () -> DuplicateSubsets.trace(null));
        assertThrows(IllegalArgumentException.class, () -> DuplicateSubsets.withSkipping(new int[DuplicateSubsets.LIMIT + 1]));
        assertThrows(IllegalArgumentException.class, () -> DuplicateSubsets.distinctCount(new int[DuplicateSubsets.LIMIT + 1]));
    }

    @Test
    void randomArraysMatchTheMaskOracle() {
        Random r = new Random(60);
        for (int round = 0; round < 300; round++) {
            int[] a = new int[r.nextInt(10)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(4);
            List<List<Integer>> byMask = DuplicateOracle.distinctByMask(a);
            Result with = DuplicateSubsets.withSkipping(a);
            Result without = DuplicateSubsets.withoutSkipping(a);
            assertEquals(sorted(byMask), sorted(with.subsets()));
            assertEquals(byMask.size(), with.subsets().size());
            assertEquals(DuplicateSubsets.distinctCount(a), with.subsets().size());
            assertEquals(with.subsets().size(), with.calls());
            assertEquals(1L << a.length, without.subsets().size());
            assertEquals(1L << a.length, without.calls());
            assertEquals(a.length, with.depth());
        }
    }

    @Test
    void theRepeatsWithoutTheSkip() {
        List<List<Integer>> without = DuplicateSubsets.withoutSkipping(new int[] {2, 2}).subsets();
        assertEquals(4, without.size());
        assertEquals(3, DuplicateSubsets.withSkipping(new int[] {2, 2}).subsets().size());
        int twice = 0;
        for (List<Integer> one : without) if (one.equals(List.of(2))) twice++;
        assertEquals(2, twice);
        assertTrue(without.contains(List.of(2, 2)));
    }
}
