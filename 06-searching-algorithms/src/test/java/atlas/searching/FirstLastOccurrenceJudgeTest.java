package atlas.searching;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class FirstLastOccurrenceJudgeTest {
    @Test void rangeJudgeMatchesIndependentScanAndOfficialExamples() {
        Random random=new Random(60734);
        for(int k=0;k<10000;k++){int[] a=random.ints(random.nextInt(100),-20,21).sorted().toArray();int t=random.nextInt(45)-22;int first=-1,last=-1;for(int i=0;i<a.length;i++)if(a[i]==t){if(first==-1)first=i;last=i;}int[] before=a.clone();assertArrayEquals(new int[]{first,last},FirstLastOccurrenceJudge.searchRange(a,t));assertArrayEquals(before,a);}
        assertArrayEquals(new int[]{3,4},FirstLastOccurrenceJudge.searchRange(new int[]{5,7,7,8,8,10},8));
        assertArrayEquals(new int[]{-1,-1},FirstLastOccurrenceJudge.searchRange(new int[]{5,7,7,8,8,10},6));
        assertArrayEquals(new int[]{-1,-1},FirstLastOccurrenceJudge.searchRange(new int[0],0));
        int[] max=new int[100000];Arrays.fill(max,1000000000);assertArrayEquals(new int[]{0,99999},FirstLastOccurrenceJudge.searchRange(max,1000000000));
        assertThrows(IllegalArgumentException.class,()->FirstLastOccurrenceJudge.searchRange(new int[]{2,1},1));
        assertThrows(IllegalArgumentException.class,()->FirstLastOccurrenceJudge.searchRange(new int[100001],1));
        assertThrows(IllegalArgumentException.class,()->FirstLastOccurrenceJudge.searchRange(new int[]{Integer.MAX_VALUE},1));
    }
    @Test void targetIndicesMatchSortedCopyOracleAcrossUnsortedInputs() {
        for(int n=1;n<=7;n++){int states=(int)Math.pow(4,n);for(int mask=0;mask<states;mask++){int[] a=new int[n];int x=mask;for(int i=0;i<n;i++){a[i]=x%4+1;x/=4;}for(int target=1;target<=5;target++){int[] sorted=a.clone();Arrays.sort(sorted);List<Integer> expected=new ArrayList<>();for(int i=0;i<n;i++)if(sorted[i]==target)expected.add(i);int[] before=a.clone();assertEquals(expected,FirstLastOccurrenceJudge.targetIndices(a,target));assertEquals(expected,FirstLastOccurrenceJudge.targetIndicesByCount(a,target));assertArrayEquals(before,a);}}}
        assertEquals(List.of(1,2),FirstLastOccurrenceJudge.targetIndices(new int[]{1,2,5,2,3},2));
        assertEquals(List.of(3),FirstLastOccurrenceJudge.targetIndices(new int[]{1,2,5,2,3},3));
        assertEquals(List.of(4),FirstLastOccurrenceJudge.targetIndices(new int[]{1,2,5,2,3},5));
        int[] max=new int[100];Arrays.fill(max,100);assertEquals(100,FirstLastOccurrenceJudge.targetIndices(max,100).size());
        var owned=FirstLastOccurrenceJudge.targetIndices(max,100);max[0]=1;assertEquals(100,owned.size());assertThrows(UnsupportedOperationException.class,()->owned.clear());
        assertThrows(IllegalArgumentException.class,()->FirstLastOccurrenceJudge.targetIndices(new int[0],1));
        assertThrows(IllegalArgumentException.class,()->FirstLastOccurrenceJudge.targetIndices(new int[]{0},1));
        assertThrows(IllegalArgumentException.class,()->FirstLastOccurrenceJudge.targetIndices(new int[]{1},101));
    }
}
