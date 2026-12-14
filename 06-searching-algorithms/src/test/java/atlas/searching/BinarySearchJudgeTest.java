package atlas.searching;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BinarySearchJudgeTest {
    @Test void officialExamplesAndLimits() {
        int[] a = {-1,0,3,5,9,12};
        assertEquals(4, BinarySearchJudge.search704(a, 9));
        assertEquals(-1, BinarySearchJudge.search704(a, 2));
        assertEquals(6, BinarySearch.guessNumber(10, x -> Integer.compare(6,x)));
        assertEquals(1, BinarySearch.guessNumber(1, x -> Integer.compare(1,x)));
        assertEquals(1, BinarySearch.guessNumber(2, x -> Integer.compare(1,x)));
        int[] max = new int[10_000];
        for (int i=0;i<max.length;i++) max[i]=i-5_000;
        assertEquals(9_999, BinarySearchJudge.search704(max,4_999));
        assertEquals(-1, BinarySearchJudge.search704(max,9_999));
    }
    @Test void completeDomainIsCheckedBeforeSearch() {
        assertThrows(NullPointerException.class, () -> BinarySearchJudge.search704(null,0));
        for (int[] a : new int[][]{new int[0],new int[10_001],{1,1},{2,1},{0,10_000},{-10_000,0}})
            assertThrows(IllegalArgumentException.class, () -> BinarySearchJudge.search704(a,0));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchJudge.search704(new int[]{1},10_000));
        assertThrows(IllegalArgumentException.class, () -> BinarySearchJudge.search704(new int[]{1},-10_000));
    }
}
