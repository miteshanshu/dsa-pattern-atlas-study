package atlas.hashing;

import atlas.hashing.nativeadapters.SetDirect705;
import atlas.hashing.nativeadapters.SetConsecutive128;
import atlas.hashing.nativeadapters.SetMissing41;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class SetMembershipNativeTest {
    private static int longest(int[] values) {
        int[] a = values.clone(); Arrays.sort(a); int best = 0, length = 0;
        for (int i = 0; i < a.length; i++) {
            if (i > 0 && a[i] == a[i - 1]) continue;
            length = i > 0 && (long)a[i] - a[i - 1] == 1 ? length + 1 : 1;
            best = Math.max(best, length);
        }
        return best;
    }
    private static int missing(int[] a) {
        for (int wanted = 1; wanted <= a.length + 1; wanted++) {
            boolean found = false;
            for (int value : a) if (value == wanted) { found = true; break; }
            if (!found) return wanted;
        }
        throw new AssertionError();
    }
    @Test void directAddressHistoryMatchesIndependentTreeAndOfficialExample() {
        var set = new SetDirect705();
        set.add(1); set.add(2); assertTrue(set.contains(1)); assertFalse(set.contains(3));
        set.add(2); assertTrue(set.contains(2)); set.remove(2); assertFalse(set.contains(2));
        var model = new TreeSet<Integer>();model.add(1);Random random = new Random(705);
        for (int i = 0; i < 200000; i++) {
            int key = i % 29 == 0 ? 1000000 : random.nextInt(10001);
            switch (random.nextInt(3)) {
                case 0 -> { set.add(key); model.add(key); }
                case 1 -> { set.remove(key); model.remove(key); }
                default -> assertEquals(model.contains(key), set.contains(key));
            }
        }
        set.add(0); assertTrue(set.contains(0)); set.remove(0); assertFalse(set.contains(0));
        assertThrows(IllegalArgumentException.class, () -> set.add(-1));
        assertThrows(IllegalArgumentException.class, () -> set.contains(1000001));
    }
    @Test void consecutiveUsesDistinctStartsWithoutWrappingIntegerBoundaries() {
        var solver = new SetConsecutive128();
        assertEquals(4, solver.longestConsecutive(new int[]{100,4,200,1,3,2}));
        assertEquals(9, solver.longestConsecutive(new int[]{0,3,7,2,5,8,4,6,0,1}));
        assertEquals(4, solver.longestConsecutive(new int[]{1,0,1,2,3}));
        assertEquals(3, solver.longestConsecutive(new int[]{1,0,1,2}));
        assertEquals(2, solver.longestConsecutive(new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE+1}));
        assertEquals(0, solver.longestConsecutive(new int[0]));
        Random random = new Random(128);
        for (int trial = 0; trial < 10000; trial++) {
            int[] a = new int[random.nextInt(51)];for(int i=0;i<a.length;i++)a[i]=random.nextInt(81)-40;
            int[] before = a.clone(); assertEquals(longest(a), solver.longestConsecutive(a));assertArrayEquals(before,a);
        }
        int[] repeated = new int[100000];Arrays.fill(repeated,7);assertEquals(1,solver.longestConsecutive(repeated));
        int[] descending = new int[100000];for(int i=0;i<descending.length;i++)descending[i]=100000-i;
        assertEquals(100000,solver.longestConsecutive(descending));
        assertThrows(NullPointerException.class, () -> solver.longestConsecutive(null));
    }
    @Test void missingPositiveHomePlacementMatchesScanAndPreservesMultiset() {
        var solver = new SetMissing41();
        assertEquals(3, solver.firstMissingPositive(new int[]{1,2,0}));
        assertEquals(2, solver.firstMissingPositive(new int[]{3,4,-1,1}));
        assertEquals(1, solver.firstMissingPositive(new int[]{7,8,9,11,12}));
        assertEquals(1, solver.firstMissingPositive(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE}));
        assertEquals(1, solver.firstMissingPositive(new int[0]));
        Random random = new Random(41);
        for (int trial = 0; trial < 10000; trial++) {
            int[] a = new int[random.nextInt(51)];for(int i=0;i<a.length;i++)a[i]=random.nextInt(81)-20;
            int expected=missing(a);int[] sorted=a.clone();Arrays.sort(sorted);
            assertEquals(expected,solver.firstMissingPositive(a));Arrays.sort(a);assertArrayEquals(sorted,a);
        }
        int[] all = new int[100000];for(int i=0;i<all.length;i++)all[i]=all.length-i;
        assertEquals(100001,solver.firstMissingPositive(all));
        int[] duplicate = new int[100000];Arrays.fill(duplicate,1);assertEquals(2,solver.firstMissingPositive(duplicate));
        assertThrows(NullPointerException.class, () -> solver.firstMissingPositive(null));
    }
}
