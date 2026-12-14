package atlas.hashing;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class ConsecutiveRunsTest {
    @Test void examplesAndBothIntegerBoundaries() {
        assertEquals(4,ConsecutiveRuns.bySequenceStarts(new int[]{100,4,200,1,3,2}));
        assertEquals(9,ConsecutiveRuns.bySequenceStarts(new int[]{0,3,7,2,5,8,4,6,0,1}));
        assertEquals(3,ConsecutiveRuns.bySequenceStarts(new int[]{1,0,1,2}));
        assertEquals(1,ConsecutiveRuns.bySequenceStarts(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE}));
        assertEquals(2,ConsecutiveRuns.bySequenceStarts(new int[]{Integer.MIN_VALUE,Integer.MIN_VALUE+1,Integer.MAX_VALUE}));
        assertEquals(0,ConsecutiveRuns.bySequenceStarts(new int[0]));
        assertThrows(NullPointerException.class,()->ConsecutiveRuns.bySequenceStarts(null));
        assertThrows(NullPointerException.class,()->ConsecutiveRuns.bySortingCopy(null));
    }
    @Test void randomInputsAndExactExpansionAccounting() {
        Random random=new Random(8102026);
        for(int t=0;t<15000;t++) {
            int[] a=new int[random.nextInt(80)];
            for(int i=0;i<a.length;i++)a[i]=t%3==0?random.nextInt():random.nextInt(65)-32;
            int[] before=a.clone();
            ConsecutiveRuns.Measurement m=ConsecutiveRuns.measure(a);
            assertEquals(ConsecutiveRuns.bySortingCopy(a),m.longest());
            assertEquals((long)m.distinct()-m.starts(),m.successfulExtensions());
            assertArrayEquals(before,a);
        }
    }
    @Test void duplicateStartsNeverRepeatTheRun() {
        int[] a=new int[200000];for(int i=100000;i<a.length;i++)a[i]=i-100000;
        ConsecutiveRuns.Measurement m=ConsecutiveRuns.measure(a);
        assertEquals(100000,m.longest());assertEquals(1,m.starts());assertEquals(99999,m.successfulExtensions());
    }
}
