package atlas.subsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class IncludeExcludeTest {
    @Test
    void ordersOfTheLesson() {
        assertEquals(List.of("1 2 3", "1 2", "1 3", "1", "2 3", "2", "3", "-"), IncludeExclude.text(IncludeExclude.all(new int[] {1, 2, 3})));
        assertEquals(List.of("-", "1", "1 2", "1 2 3", "1 3", "2", "2 3", "3"), IncludeExclude.text(IncludeExclude.recordEveryCall(new int[] {1, 2, 3})));
        assertEquals(List.of("1 2 2", "1 2", "1", "2 2", "2", "-"), IncludeExclude.text(IncludeExclude.distinct(new int[] {2, 1, 2})));
        assertEquals(List.of("2 3", "1 4"), IncludeExclude.text(IncludeExclude.withSum(new int[] {1, 2, 3, 4}, 5)).stream().sorted(java.util.Comparator.reverseOrder()).toList());
    }

    @Test
    void plainAndLoopFormsMatchTheMaskOracle() {
        Random r = new Random(49);
        for (int n = 0; n <= 12; n++) {
            int[] items = new int[n];
            for (int i = 0; i < n; i++) items[i] = r.nextInt(100);
            assertEquals(SubsetOracle.allByMask(items), IncludeExclude.all(items), "plain n=" + n);
            List<String> loop = IncludeExclude.text(IncludeExclude.recordEveryCall(items));
            List<String> want = IncludeExclude.text(SubsetOracle.allByMask(items));
            Collections.sort(loop);
            Collections.sort(want);
            assertEquals(want, loop, "loop n=" + n);
        }
        for (int n = 0; n <= IncludeExclude.MAX_ITEMS; n++) assertEquals(1 << n, IncludeExclude.loopCalls(n), "calls n=" + n);
        assertEquals(65_536, IncludeExclude.recordEveryCall(new int[16]).size());
    }

    @Test
    void distinctMatchesTheMaskOracleAndNeverRepeats() {
        Random r = new Random(4911);
        for (int rep = 0; rep < 500; rep++) {
            int n = r.nextInt(rep % 25 == 0 ? 13 : 9);
            int[] items = new int[n];
            for (int i = 0; i < n; i++) items[i] = r.nextInt(4);
            List<String> got = IncludeExclude.text(IncludeExclude.distinct(items));
            List<String> sorted = new ArrayList<>(got);
            Collections.sort(sorted);
            assertEquals(SubsetOracle.distinctByMask(items), sorted, java.util.Arrays.toString(items));
            assertEquals(got.size(), new java.util.HashSet<>(got).size());
            assertEquals(true, IncludeExclude.distinctCallCount(items) <= (2 << n) - 1);
        }
        assertEquals(6, IncludeExclude.distinct(new int[] {1, 2, 2}).size());
        assertEquals(11, IncludeExclude.distinctCallCount(new int[] {1, 2, 2}));
        assertEquals(8, IncludeExclude.all(new int[] {1, 2, 2}).size());
    }

    @Test
    void withSumMatchesTheMaskOracleAndTheGuardSavesCalls() {
        Random r = new Random(4912);
        for (int rep = 0; rep < 500; rep++) {
            int n = r.nextInt(11);
            int[] items = new int[n];
            for (int i = 0; i < n; i++) items[i] = 1 + r.nextInt(6);
            int target = r.nextInt(20);
            List<String> got = IncludeExclude.text(IncludeExclude.withSum(items, target));
            Collections.sort(got);
            assertEquals(SubsetOracle.withSumByMask(items, target), got, java.util.Arrays.toString(items) + " " + target);
            assertEquals(true, IncludeExclude.withSumCalls(items, target) <= (2 << n) - 1);
        }
        assertEquals(1, IncludeExclude.withSumCalls(new int[] {1, 2, 3, 4}, 0));
    }

    @Test
    void invalidInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> IncludeExclude.all(null));
        assertThrows(IllegalArgumentException.class, () -> IncludeExclude.recordEveryCall(new int[17]));
        assertThrows(IllegalArgumentException.class, () -> IncludeExclude.distinct(new int[17]));
        assertThrows(IllegalArgumentException.class, () -> IncludeExclude.withSum(new int[] {1, 0}, 3));
        assertThrows(IllegalArgumentException.class, () -> IncludeExclude.withSum(new int[] {1}, -1));
        assertThrows(IllegalArgumentException.class, () -> IncludeExclude.loopCalls(17));
    }
}
