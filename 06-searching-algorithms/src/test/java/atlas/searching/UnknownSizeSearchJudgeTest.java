package atlas.searching;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class UnknownSizeSearchJudgeTest {
    @Test void allFiveOfficialExamples() {
        assertEquals(4, UnknownSizeSearchJudge.binarySearch704(new int[]{-1,0,3,5,9,12},9));
        assertEquals(-1, UnknownSizeSearchJudge.binarySearch704(new int[]{-1,0,3,5,9,12},2));
        assertEquals(2, UnknownSizeSearchJudge.searchInsert35(new int[]{1,3,5,6},5));
        assertEquals(1, UnknownSizeSearchJudge.searchInsert35(new int[]{1,3,5,6},2));
        assertEquals(4, UnknownSizeSearchJudge.searchInsert35(new int[]{1,3,5,6},7));
    }
    @Test void domainBoundariesAndRejection() {
        assertThrows(NullPointerException.class, () -> UnknownSizeSearchJudge.binarySearch704(null,0));
        for (int[] a : new int[][]{new int[0],new int[10001],{1,1},{2,1},{-10000},{10000}})
            assertThrows(IllegalArgumentException.class, () -> UnknownSizeSearchJudge.binarySearch704(a,0));
        assertThrows(IllegalArgumentException.class, () -> UnknownSizeSearchJudge.binarySearch704(new int[]{0},10000));
        assertThrows(IllegalArgumentException.class, () -> UnknownSizeSearchJudge.searchInsert35(new int[]{0},10001));
        assertThrows(IllegalArgumentException.class, () -> UnknownSizeSearchJudge.searchInsert35(new int[]{-10001},0));
        assertEquals(0, UnknownSizeSearchJudge.binarySearch704(new int[]{-9999},-9999));
        assertEquals(1, UnknownSizeSearchJudge.searchInsert35(new int[]{-10000},10000));
        int[] maximum = new int[10000]; for (int i=0;i<maximum.length;i++)maximum[i]=i;
        assertEquals(9999, UnknownSizeSearchJudge.binarySearch704(maximum,9999));
        assertEquals(10000, UnknownSizeSearchJudge.searchInsert35(maximum,10000));
    }
    @Test void randomDistinctOfficialInputsAgainstLinearOracle() {
        Random random = new Random(70435);
        for (int trial = 0; trial < 10000; trial++) {
            int n = 1 + random.nextInt(300), target = random.nextInt(2001)-1000;
            int[] a = new int[n]; int start = random.nextInt(1001)-1000;
            for (int i=0;i<n;i++)a[i]=start+3*i;
            int p=0;while(p<n&&a[p]<target)p++;
            assertEquals(p,UnknownSizeSearchJudge.searchInsert35(a,target));
            assertEquals(p<n&&a[p]==target?p:-1,UnknownSizeSearchJudge.binarySearch704(a,target));
        }
    }
}
