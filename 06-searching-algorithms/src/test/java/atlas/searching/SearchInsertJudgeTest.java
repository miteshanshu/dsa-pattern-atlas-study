package atlas.searching;

import static org.junit.jupiter.api.Assertions.*;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

final class SearchInsertJudgeTest {
    @Test void officialExamplesAndChecked35Boundaries() {
        int[] a = {1,3,5,6};
        assertEquals(2,SearchInsertJudge.searchInsert35(a,5));
        assertEquals(1,SearchInsertJudge.searchInsert35(a,2));
        assertEquals(4,SearchInsertJudge.searchInsert35(a,7));
        assertEquals(0,SearchInsertJudge.searchInsert35(a,0));
        assertThrows(NullPointerException.class, () -> SearchInsertJudge.searchInsert35(null,1));
        for (int[] bad : new int[][]{{},{1,1},{2,1},{-10001},{10001},new int[10001]})
            assertThrows(IllegalArgumentException.class, () -> SearchInsertJudge.searchInsert35(bad,0));
        assertThrows(IllegalArgumentException.class, () -> SearchInsertJudge.searchInsert35(a,10001));
        int[] maximum = new int[10000];
        for (int i=0;i<maximum.length;i++) maximum[i] = i-10000;
        assertEquals(10000,SearchInsertJudge.searchInsert35(maximum,10000));
    }
    @Test void everyVersionTransitionAndVirtualMaximumDomain() {
        assertEquals(4,SearchInsertJudge.firstBad278(5,v -> v>=4));
        assertEquals(1,SearchInsertJudge.firstBad278(1,v -> true));
        for (int n=1;n<=200;n++) for (int bad=1;bad<=n;bad++) {
            final int count=n, first=bad; AtomicInteger calls=new AtomicInteger();
            int found=SearchInsertJudge.firstBad278(n,v -> {
                assertTrue(v>=1&&v<=count); calls.incrementAndGet(); return v>=first;
            });
            assertEquals(bad,found); assertTrue(calls.get()<=32-Integer.numberOfLeadingZeros(n-1));
        }
        for (int bad : new int[]{1,2,1073741824,Integer.MAX_VALUE-1,Integer.MAX_VALUE}) {
            AtomicInteger calls=new AtomicInteger();
            assertEquals(bad,SearchInsertJudge.firstBad278(Integer.MAX_VALUE,v -> {
                assertTrue(v>=1); calls.incrementAndGet();return v>=bad;
            }));
            assertTrue(calls.get()<=31);
        }
        assertThrows(IllegalArgumentException.class, () -> SearchInsertJudge.firstBad278(0,v -> true));
        assertThrows(NullPointerException.class, () -> SearchInsertJudge.firstBad278(1,null));
    }
}
