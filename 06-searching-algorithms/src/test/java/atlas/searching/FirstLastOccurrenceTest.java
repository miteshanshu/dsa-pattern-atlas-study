package atlas.searching;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class FirstLastOccurrenceTest {
    @Test void exhaustiveSortedRangesMatchIndependentFullScan() {
        for (int n = 0; n <= 8; n++) generate(new int[n],0,-2);
    }
    static void generate(int[] a,int index,int least) {
        if(index<a.length) {for(int value=least;value<=2;value++){a[index]=value;generate(a,index+1,value);}return;}
        for(int from=0;from<=a.length;from++)for(int to=from;to<=a.length;to++)for(int target=-3;target<=3;target++)check(a,from,to,target);
    }
    static void check(int[] a,int from,int to,long target) {
        int first=-1,last=-1,count=0;for(int i=from;i<to;i++)if(a[i]==target){if(first<0)first=i;last=i;count++;}
        var expected=new FirstLastOccurrence.Matches(first,last);int[] before=a.clone();
        assertEquals(expected,FirstLastOccurrence.direct(a,from,to,target));
        assertEquals(expected,FirstLastOccurrence.boundaries(a,from,to,target));
        assertEquals(expected,FirstLastOccurrence.linear(a,from,to,target));
        assertEquals(expected,FirstLastOccurrence.checked(a,from,to,target));
        assertEquals(count,expected.count());assertEquals(count>0,expected.found());assertArrayEquals(before,a);
    }
    @Test void extremesEmptyAndNarrowSelectedRangesHaveAbsoluteEndpoints() {
        int[] a={Integer.MIN_VALUE,Integer.MIN_VALUE,0,Integer.MAX_VALUE,Integer.MAX_VALUE};
        for(int from=0;from<=a.length;from++)for(int to=from;to<=a.length;to++)for(long t:new long[]{Long.MIN_VALUE,(long)Integer.MIN_VALUE-1,Integer.MIN_VALUE,0,Integer.MAX_VALUE,(long)Integer.MAX_VALUE+1,Long.MAX_VALUE})check(a,from,to,t);
        int[] outside={9,1,2,2,3,-8};assertEquals(new FirstLastOccurrence.Matches(2,3),FirstLastOccurrence.checked(outside,1,5,2));
        int[] full=new int[100000];Arrays.fill(full,7);check(full,0,full.length,7);check(full,1,99999,7);check(full,0,full.length,8);
    }
    @Test void traceShrinksAndOwnsItsSavedSteps() {
        int[] a={1,3,3,3,8,12};var trace=FirstLastOccurrence.inspect(a,0,a.length,3);
        assertEquals(new FirstLastOccurrence.Matches(1,3),trace.matches());
        int previous=Integer.MAX_VALUE;boolean phase=true;
        for(var s:trace.steps()) {
            if(phase!=s.seekingFirst()){phase=s.seekingFirst();previous=Integer.MAX_VALUE;}
            assertTrue(s.high()-s.low()<previous);previous=s.high()-s.low();
            assertTrue(s.low()<=s.middle()&&s.middle()<s.high());
            if(s.saved()!=-1)assertEquals(3,a[s.saved()]);
        }
        assertThrows(UnsupportedOperationException.class,()->trace.steps().clear());
        var mutable=new ArrayList<FirstLastOccurrence.Step>(trace.steps());var copy=new FirstLastOccurrence.Trace(trace.matches(),mutable);mutable.clear();assertFalse(copy.steps().isEmpty());
        assertThrows(IllegalArgumentException.class,()->new FirstLastOccurrence.Matches(-1,2));
        assertThrows(IllegalArgumentException.class,()->new FirstLastOccurrence.Matches(0,Integer.MAX_VALUE));
        assertEquals(Integer.MAX_VALUE,new FirstLastOccurrence.Matches(0,Integer.MAX_VALUE-1).count());
        assertThrows(NullPointerException.class,()->new FirstLastOccurrence.Trace(null,List.of()));
        assertThrows(NullPointerException.class,()->FirstLastOccurrence.direct(null,0,0,0));
        assertThrows(IndexOutOfBoundsException.class,()->FirstLastOccurrence.direct(a,-1,2,3));
        assertThrows(IndexOutOfBoundsException.class,()->FirstLastOccurrence.direct(a,3,2,3));
        assertThrows(IndexOutOfBoundsException.class,()->FirstLastOccurrence.direct(a,0,7,3));
        assertThrows(IllegalArgumentException.class,()->FirstLastOccurrence.checked(new int[]{2,1},0,2,1));
    }
}
