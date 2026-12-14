package atlas.searching;

import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LowerBoundJudgeTest {
    @Test void insertExamplesEverySmallDistinctSetAndMaxDomain() {
        assertEquals(2, LowerBoundJudge.searchInsert(new int[]{1,3,5,6}, 5));
        assertEquals(1, LowerBoundJudge.searchInsert(new int[]{1,3,5,6}, 2));
        assertEquals(4, LowerBoundJudge.searchInsert(new int[]{1,3,5,6}, 7));
        for (int mask = 1; mask < 1024; mask++) {
            int[] a = new int[Integer.bitCount(mask)]; int j = 0;
            for (int bit = 0; bit < 10; bit++) if ((mask & (1 << bit)) != 0) a[j++] = bit - 5;
            for (int target = -6; target <= 5; target++) {
                int expected = 0; for (int x : a) if (x < target) expected++;
                assertEquals(expected, LowerBoundJudge.searchInsert(a, target));
            }
        }
        int[] max = new int[10000]; for (int i = 0; i < max.length; i++) max[i] = i - 5000;
        assertEquals(10000, LowerBoundJudge.searchInsert(max, 10000));
        assertThrows(IllegalArgumentException.class, () -> LowerBoundJudge.searchInsert(new int[0], 0));
        assertThrows(IllegalArgumentException.class, () -> LowerBoundJudge.searchInsert(new int[]{1,1}, 0));
        assertThrows(IllegalArgumentException.class, () -> LowerBoundJudge.searchInsert(new int[]{2,1}, 0));
        assertThrows(IllegalArgumentException.class, () -> LowerBoundJudge.searchInsert(new int[]{10001}, 0));
        assertThrows(IllegalArgumentException.class, () -> LowerBoundJudge.searchInsert(new int[]{0}, -10001));
        assertThrows(NullPointerException.class, () -> LowerBoundJudge.searchInsert(null, 0));
    }
    @Test void firstBadChecksEverySmallBoundaryAndMaximumIntegerWithoutOverflow() {
        for (int n = 1; n <= 256; n++) for (int bad = 1; bad <= n; bad++) {
            int size = n, boundary = bad; int[] calls = {0};
            assertEquals(bad, LowerBoundJudge.firstBadVersion(n, version -> {
                assertTrue(version >= 1 && version <= size); calls[0]++; return version >= boundary;
            }));
            assertTrue(calls[0] <= 32 - Integer.numberOfLeadingZeros(n));
        }
        for (int bad : new int[]{1,2,1073741824,Integer.MAX_VALUE - 1,Integer.MAX_VALUE})
            assertEquals(bad, LowerBoundJudge.firstBadVersion(Integer.MAX_VALUE, v -> v >= bad));
        assertThrows(IllegalArgumentException.class, () -> LowerBoundJudge.firstBadVersion(0, i -> true));
        assertThrows(NullPointerException.class, () -> LowerBoundJudge.firstBadVersion(1, null));
    }
    @Test void successfulPairsMatchAllPairsOraclePreserveInputsAndUseLongProducts() {
        assertArrayEquals(new int[]{4,0,3}, LowerBoundJudge.successfulPairs(new int[]{5,1,3},new int[]{1,2,3,4,5},7));
        assertArrayEquals(new int[]{2,0,2}, LowerBoundJudge.successfulPairs(new int[]{3,1,2},new int[]{8,5,8},16));
        for (int length = 1; length <= 5; length++) {
            int variants = (int) Math.pow(3, length);
            for (int code = 0; code < variants; code++) {
                int[] potions = new int[length]; int value = code;
                for (int i = 0; i < length; i++) { potions[i] = value % 3 + 1; value /= 3; }
                int[] spells = {1,2,3,4}; int[] old = potions.clone();
                for (long success = 1; success <= 13; success++) {
                    int[] expected = new int[spells.length];
                    for (int i = 0; i < spells.length; i++) for (int p : potions)
                        if ((long) spells[i] * p >= success) expected[i]++;
                    assertArrayEquals(expected, LowerBoundJudge.successfulPairs(spells,potions,success));
                    assertArrayEquals(old,potions); assertArrayEquals(new int[]{1,2,3,4},spells);
                }
            }
        }
        int[] max = new int[100000]; Arrays.fill(max,100000);
        int[] result = LowerBoundJudge.successfulPairs(max,max,10000000000L);
        for (int count : result) assertEquals(100000,count);
        result[0] = -1; assertEquals(100000, LowerBoundJudge.successfulPairs(max,max,10000000000L)[0]);
        assertThrows(IllegalArgumentException.class, () -> LowerBoundJudge.successfulPairs(new int[]{0},new int[]{1},1));
        assertThrows(IllegalArgumentException.class, () -> LowerBoundJudge.successfulPairs(new int[]{1},new int[]{100001},1));
        assertThrows(IllegalArgumentException.class, () -> LowerBoundJudge.successfulPairs(new int[]{1},new int[0],1));
        assertThrows(IllegalArgumentException.class, () -> LowerBoundJudge.successfulPairs(new int[]{1},new int[]{1},0));
        assertThrows(IllegalArgumentException.class, () -> LowerBoundJudge.successfulPairs(new int[]{1},new int[]{1},10000000001L));
        assertThrows(NullPointerException.class, () -> LowerBoundJudge.successfulPairs(null,new int[]{1},1));
    }
}
