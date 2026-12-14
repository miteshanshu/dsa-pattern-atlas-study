package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;
import atlas.twopointers.adapters.Longest2360;

class SuccessorCyclePracticeTest {
  @Test void currentOfficial141And142Examples() {
    for (int[][] data : new int[][][] {{{3,2,0,-4},{1}},{{1,2},{0}},{{1},{-1}}}) {
      int[] values = data[0]; int entry = data[1][0];
      var a = new atlas.twopointers.adapters.cycle141.ListNode[values.length];
      var b = new atlas.twopointers.adapters.entry142.ListNode[values.length];
      for (int i = 0; i < values.length; i++) {
        a[i] = new atlas.twopointers.adapters.cycle141.ListNode(values[i]);
        b[i] = new atlas.twopointers.adapters.entry142.ListNode(values[i]);
      }
      for (int i = 1; i < values.length; i++) { a[i-1].next=a[i]; b[i-1].next=b[i]; }
      if (entry >= 0) { a[a.length-1].next=a[entry]; b[b.length-1].next=b[entry]; }
      assertEquals(entry>=0,new atlas.twopointers.adapters.cycle141.Cycle141().hasCycle(a[0]));
      assertSame(entry<0?null:b[entry],new atlas.twopointers.adapters.entry142.Entry142().detectCycle(b[0]));
      assertEquals(values[values.length-1],a[a.length-1].val);
    }
    assertFalse(new atlas.twopointers.adapters.cycle141.Cycle141().hasCycle(null));
    assertNull(new atlas.twopointers.adapters.entry142.Entry142().detectCycle(null));
  }
  @Test void currentOfficial2360ExamplesAndEarlierComponentTrap() {
    assertEquals(3,SuccessorCycles.longest(new int[]{3,3,4,2,3}));
    assertEquals(-1,SuccessorCycles.longest(new int[]{2,-1,3,1}));
    assertEquals(2,SuccessorCycles.longest(new int[]{1,0,0,2,5,4}));
    assertEquals(-1,SuccessorCycles.longest(new int[]{-1,0,1,2,3}));
  }
  @Test void exhaustivePartialFunctionalGraphsThrough5() {
    for(int n=0;n<=5;n++) {
      int count=1;for(int i=0;i<n;i++)count*=n+1;
      for(int code=0;code<count;code++) {
        int[] a=new int[n];int rest=code;
        for(int i=0;i<n;i++){a[i]=rest%(n+1)-1;rest/=n+1;}
        int[] before=a.clone();int expected=SuccessorCycles.byFreshPaths(a);
        assertEquals(expected,SuccessorCycles.longest(a));
        assertEquals(expected,new Longest2360().longestCycle(a));
        assertArrayEquals(before,a);
      }
    }
  }
  @Test void seededMapsAndDeepIterativeStress() {
    Random r=new Random(2360916);
    for(int k=0;k<2000;k++) {
      int n=1+r.nextInt(80);int[] a=new int[n];
      for(int i=0;i<n;i++)a[i]=r.nextInt(n+1)-1;
      assertEquals(SuccessorCycles.byFreshPaths(a),SuccessorCycles.longest(a));
    }
    int[] a=new int[100000];for(int i=0;i<a.length-1;i++)a[i]=i+1;
    a[a.length-1]=50000;assertEquals(50000,SuccessorCycles.longest(a));
    a[a.length-1]=-1;assertEquals(-1,SuccessorCycles.longest(a));
  }
  @Test void checkedGraphDomainAndBoundaryCases() {
    assertThrows(NullPointerException.class,()->SuccessorCycles.longest(null));
    for(int[] a:new int[][]{{-2},{1},{1,9},{0,-2}}) {
      int[] before=a.clone();
      assertThrows(IllegalArgumentException.class,()->SuccessorCycles.longest(a));
      assertArrayEquals(before,a);
    }
    assertEquals(-1,SuccessorCycles.longest(new int[0]));
    assertEquals(1,SuccessorCycles.longest(new int[]{0}));
    assertEquals(-1,SuccessorCycles.longest(new int[]{-1}));
  }
}
