package atlas.backtrack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import atlas.backtrack.SubsetGeneration.Result;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SubsetGenerationTest {
    private static List<String> sorted(List<List<Integer>> subsets) {
        List<String> lines = new ArrayList<>();
        for (List<Integer> one : subsets) lines.add(one.toString());
        lines.sort(null);
        return lines;
    }

    @Test
    void theLessonNumbers() {
        int[] three = {1, 2, 3};
        Result pick = SubsetGeneration.pickNotPick(three);
        Result include = SubsetGeneration.includeExclude(three);
        assertEquals(8, pick.subsets().size());
        assertEquals(15, pick.calls());
        assertEquals(3, pick.depth());
        assertEquals(8, include.subsets().size());
        assertEquals(8, include.calls());
        assertEquals(3, include.depth());
        assertEquals(8, SubsetGeneration.countByMask(3));
        assertEquals(List.of(List.of(), List.of(3), List.of(2), List.of(2, 3), List.of(1), List.of(1, 3), List.of(1, 2),
            List.of(1, 2, 3)), pick.subsets());
        assertEquals(List.of(List.of(), List.of(1), List.of(1, 2), List.of(1, 2, 3), List.of(1, 3), List.of(2), List.of(2, 3),
            List.of(3)), include.subsets());
        assertEquals(sorted(pick.subsets()), sorted(include.subsets()));
        assertEquals(List.of("not pick 1", "not pick 2", "subset []", "pick 2", "subset [2]", "pick 1", "not pick 2",
            "subset [1]", "pick 2", "subset [1, 2]"), SubsetGeneration.trace(new int[] {1, 2}));
        Result emptyPick = SubsetGeneration.pickNotPick(new int[0]);
        assertEquals(List.of(List.of()), emptyPick.subsets());
        assertEquals(1, emptyPick.calls());
        assertEquals(0, emptyPick.depth());
        assertEquals(1, SubsetGeneration.includeExclude(new int[0]).calls());
        assertEquals(1, SubsetGeneration.countByMask(0));
    }

    @Test
    void rejectedInputs() {
        assertThrows(IllegalArgumentException.class, () -> SubsetGeneration.pickNotPick(null));
        assertThrows(IllegalArgumentException.class, () -> SubsetGeneration.includeExclude(null));
        assertThrows(IllegalArgumentException.class, () -> SubsetGeneration.trace(null));
        assertThrows(IllegalArgumentException.class, () -> SubsetGeneration.pickNotPick(new int[SubsetGeneration.LIMIT + 1]));
        assertThrows(IllegalArgumentException.class, () -> SubsetGeneration.includeExclude(new int[SubsetGeneration.LIMIT + 1]));
        assertThrows(IllegalArgumentException.class, () -> SubsetGeneration.countByMask(-1));
        assertThrows(IllegalArgumentException.class, () -> SubsetGeneration.countByMask(31));
    }

    @Test
    void randomArraysMatchTheMaskOracle() {
        Random r = new Random(59);
        for (int round = 0; round < 300; round++) {
            int[] a = new int[r.nextInt(11)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(41) - 20;
            List<List<Integer>> byMask = BacktrackOracle.byMask(a);
            Result pick = SubsetGeneration.pickNotPick(a);
            Result include = SubsetGeneration.includeExclude(a);
            assertEquals(byMask, pick.subsets());
            assertEquals(sorted(byMask), sorted(include.subsets()));
            assertEquals(SubsetGeneration.countByMask(a.length), pick.subsets().size());
            assertEquals(SubsetGeneration.countByMask(a.length + 1) - 1, pick.calls());
            assertEquals(SubsetGeneration.countByMask(a.length), include.calls());
            assertEquals(a.length, pick.depth());
            assertEquals(a.length, include.depth());
        }
        int[] full = new int[SubsetGeneration.LIMIT];
        for (int i = 0; i < full.length; i++) full[i] = i + 1;
        assertEquals(65536, SubsetGeneration.pickNotPick(full).subsets().size());
        assertEquals(131071, SubsetGeneration.pickNotPick(full).calls());
        assertEquals(65536, SubsetGeneration.includeExclude(full).calls());
    }

    @Test
    void theMissingCopyKeepsOneList() {
        List<List<Integer>> broken = SubsetGeneration.pickNotPickWithoutCopy(new int[] {1, 2, 3});
        assertEquals(8, broken.size());
        assertEquals(List.of(), broken.get(0));
        for (int i = 1; i < broken.size(); i++) {
            assertSame(broken.get(0), broken.get(i));
            assertEquals(List.of(), broken.get(i));
        }
        assertTrue(broken.get(0).isEmpty());
    }
}
