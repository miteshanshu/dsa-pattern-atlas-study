package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class ForwardPointersTest {
    private static int[] filtered(int[] values,int removed) {
        return Arrays.stream(values).filter(v->v!=removed).toArray();
    }
    private static String encoded(char[] chars) {
        StringBuilder out=new StringBuilder();
        for(int i=0;i<chars.length;) {
            int j=i+1;while(j<chars.length&&chars[j]==chars[i])j++;
            out.append(chars[i]);if(j-i>1)out.append(j-i);i=j;
        }
        return out.toString();
    }
    private static int orbitOracle(int[] next,int head) {
        Set<Integer> seen=new HashSet<>();int node=head;
        while(node!=-1&&seen.add(node))node=next[node];return node;
    }
    @Test void exhaustiveStableFilteringAndRunCaps() {
        for(int n=0;n<=8;n++) {
            int count=(int)Math.pow(3,n);
            for(int code=0;code<count;code++) {
                int[] a=new int[n];int x=code;for(int i=0;i<n;i++){a[i]=x%3-1;x/=3;}
                for(int removed=-2;removed<=2;removed++) {
                    int[] expected=filtered(a,removed),b=a.clone(),c=a.clone();
                    assertArrayEquals(expected,ForwardPointers.withoutValueCopy(a,removed));
                    assertArrayEquals(expected,Arrays.copyOf(b,ForwardPointers.removeStable(b,removed)));
                    assertArrayEquals(expected,Arrays.copyOf(c,ForwardPointers.removeByShifting(c,removed)));
                }
                Arrays.sort(a);
                for(int k=0;k<=4;k++) {
                    List<Integer> out=new ArrayList<>();Map<Integer,Integer> counts=new HashMap<>();
                    for(int value:a)if(counts.merge(value,1,Integer::sum)<=k)out.add(value);
                    int[] b=a.clone();assertArrayEquals(out.stream().mapToInt(v->v).toArray(),Arrays.copyOf(b,ForwardPointers.capSortedRuns(b,k)));
                }
            }
        }
    }
    @Test void exhaustiveCompressionIncludesDigitsAndNulCodeUnits() {
        char[] alphabet={'a','7','\0'};
        for(int n=0;n<=9;n++)for(int code=0;code<(int)Math.pow(3,n);code++) {
            char[] a=new char[n];int x=code;for(int i=0;i<n;i++){a[i]=alphabet[x%3];x/=3;}
            String expected=encoded(a);int size=ForwardPointers.compressRuns(a);assertEquals(expected,new String(a,0,size));assertTrue(size<=n);
        }
        for(int n:new int[]{1,2,9,10,11,99,100,999,1000,10000,200000}) {
            char[] a=new char[n];Arrays.fill(a,'x');assertEquals(n==1?"x":"x"+n,new String(a,0,ForwardPointers.compressRuns(a)));
        }
    }
    @Test void exhaustiveFunctionalGraphsAndEveryHead() {
        for(int n=0;n<=5;n++)for(int code=0;code<(int)Math.pow(n+1,n);code++) {
            int[] next=new int[n];int x=code;for(int i=0;i<n;i++){next[i]=x%(n+1)-1;x/=n+1;}
            int[] before=next.clone();
            for(int head=-1;head<n;head++) {
                int expected=orbitOracle(next,head);
                assertEquals(expected,ForwardPointers.cycleEntryVisited(next,head));
                assertEquals(expected,ForwardPointers.cycleEntryFloyd(next,head));
            }
            assertArrayEquals(before,next);
        }
    }
    @Test void randomFullIntValuesAndLongOrbit() {
        Random random=new Random(902);
        for(int trial=0;trial<10000;trial++) {
            int[] a=new int[random.nextInt(100)];for(int i=0;i<a.length;i++)a[i]=random.nextBoolean()?random.nextInt():0;
            int removed=trial%2==0?0:Integer.MIN_VALUE;int[] expected=filtered(a,removed),b=a.clone();
            assertArrayEquals(expected,Arrays.copyOf(b,ForwardPointers.removeStable(b,removed)));
        }
        int n=200000;int[] next=new int[n];for(int i=0;i<n-1;i++)next[i]=i+1;next[n-1]=-1;
        assertEquals(-1,ForwardPointers.cycleEntryFloyd(next,0));next[n-1]=n/3;assertEquals(n/3,ForwardPointers.cycleEntryFloyd(next,0));
        assertEquals(n/3,ForwardPointers.cycleEntryVisited(next,0));
    }
    @Test void explicitContractsAndNoMutationBeforeValidation() {
        assertThrows(NullPointerException.class,()->ForwardPointers.removeStable(null,0));
        assertThrows(NullPointerException.class,()->ForwardPointers.withoutValueCopy(null,0));
        assertThrows(NullPointerException.class,()->ForwardPointers.removeByShifting(null,0));
        assertThrows(NullPointerException.class,()->ForwardPointers.capSortedRuns(null,1));
        assertThrows(NullPointerException.class,()->ForwardPointers.compressRuns(null));
        assertThrows(NullPointerException.class,()->ForwardPointers.cycleEntryFloyd(null,-1));
        int[] bad={2,1,0},before=bad.clone();assertThrows(IllegalArgumentException.class,()->ForwardPointers.capSortedRuns(bad,2));assertArrayEquals(before,bad);
        assertThrows(IllegalArgumentException.class,()->ForwardPointers.capSortedRuns(bad,-1));assertArrayEquals(before,bad);
        assertThrows(IllegalArgumentException.class,()->ForwardPointers.cycleEntryFloyd(new int[]{1,7},-1));
        assertThrows(IllegalArgumentException.class,()->ForwardPointers.cycleEntryVisited(new int[]{-2},0));
        assertThrows(IllegalArgumentException.class,()->ForwardPointers.cycleEntryFloyd(new int[0],0));
        int[] extreme={Integer.MIN_VALUE,Integer.MIN_VALUE,0,Integer.MAX_VALUE};assertEquals(3,ForwardPointers.capSortedRuns(extreme,1));
        char[] paired="😀😀".toCharArray();assertEquals(4,ForwardPointers.compressRuns(paired));
    }
}
