package atlas.searching;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RecursiveBinarySearchJudgeTest {
    @Test void officialExamplesAndMaximumDomain() {
        assertEquals(4, RecursiveBinarySearchJudge.search704(new int[]{-1,0,3,5,9,12},9));
        assertEquals(-1, RecursiveBinarySearchJudge.search704(new int[]{-1,0,3,5,9,12},2));
        int[] a = new int[10_000]; for(int i=0;i<a.length;i++) a[i]=i-5000;
        for(int target:new int[]{-5000,-4999,0,4998,4999}) assertEquals(target+5000,RecursiveBinarySearchJudge.search704(a,target));
        assertEquals(-1, RecursiveBinarySearchJudge.search704(a,9999));
        assertEquals(0, RecursiveBinarySearchJudge.search704(new int[]{-9999},-9999));
    }
    @Test void rejectsEveryOfficialDomainViolation() {
        assertThrows(NullPointerException.class, () -> RecursiveBinarySearchJudge.search704(null,0));
        for(int[] a:new int[][]{new int[0],new int[10_001],{1,1},{2,1},{-10_000},{10_000}})
            assertThrows(IllegalArgumentException.class, () -> RecursiveBinarySearchJudge.search704(a,0));
        for(int target:new int[]{-10_000,10_000}) assertThrows(IllegalArgumentException.class, () -> RecursiveBinarySearchJudge.search704(new int[]{0},target));
    }
}
