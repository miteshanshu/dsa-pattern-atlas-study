package atlas.twopointers;

import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import atlas.twopointers.adapters.restoration.Duplicate1089;
import atlas.twopointers.adapters.restoration.StablePivot2161;

class RestorationTransfersTest {
    private static int[] expanded(int[] a) {
        ArrayList<Integer> output=new ArrayList<>();
        for(int x:a){output.add(x);if(x==0)output.add(0);}
        int[] result=new int[a.length];
        for(int i=0;i<a.length;i++)result[i]=output.get(i);
        return result;
    }

    private static int[] partition(int[] a,int pivot) {
        ArrayList<Integer> lo=new ArrayList<>(),eq=new ArrayList<>(),hi=new ArrayList<>();
        for(int x:a){if(x<pivot)lo.add(x);else if(x==pivot)eq.add(x);else hi.add(x);}
        lo.addAll(eq);lo.addAll(hi);
        return lo.stream().mapToInt(Integer::intValue).toArray();
    }

    @Test void duplicateZerosBothOfficialExamplesAndBoundaryCut() {
        Duplicate1089 solution=new Duplicate1089();
        int[] a={1,0,2,3,0,4,5,0};solution.duplicateZeros(a);
        assertArrayEquals(new int[]{1,0,0,2,3,0,0,4},a);
        int[] b={1,2,3};solution.duplicateZeros(b);assertArrayEquals(new int[]{1,2,3},b);
        for(int[] input:new int[][]{{0},{1,0},{0,0,0},{0,1,0},{1,0,2,0}}){
            int[] expected=expanded(input),v=input.clone();solution.duplicateZeros(v);assertArrayEquals(expected,v);
        }
    }

    @Test void reverseExpansionAgainstExhaustiveIndependentBuffer() {
        Duplicate1089 solution=new Duplicate1089();
        for(int n=0;n<=8;n++){
            int total=1;for(int i=0;i<n;i++)total*=3;
            for(int mask=0;mask<total;mask++){
                int c=mask;int[] a=new int[n];for(int i=0;i<n;i++){a[i]=c%3;c/=3;}
                int[] expected=expanded(a);solution.duplicateZeros(a);assertArrayEquals(expected,a);
            }
        }
    }

    @Test void stablePivotBothExamplesAndDetachedOutput() {
        StablePivot2161 solution=new StablePivot2161();
        int[] a={9,12,5,10,14,3,10};int[] old=a.clone();
        int[] result=solution.pivotArray(a,10);
        assertArrayEquals(new int[]{9,5,3,10,10,12,14},result);
        assertNotSame(a,result);assertArrayEquals(old,a);
        assertArrayEquals(new int[]{-3,2,4,3},solution.pivotArray(new int[]{-3,4,3,2},2));
    }

    @Test void stablePivotAgainstIndependentBucketsAndFullInts() {
        StablePivot2161 solution=new StablePivot2161();Random random=new Random(2161907);
        for(int trial=0;trial<6000;trial++){
            int[] a=new int[1+random.nextInt(80)];
            for(int i=0;i<a.length;i++)a[i]=random.nextInt(11)-5;
            int pivot=a[random.nextInt(a.length)],old[]=a.clone();
            assertArrayEquals(partition(a,pivot),solution.pivotArray(a,pivot));assertArrayEquals(old,a);
        }
        int[] a={Integer.MAX_VALUE,0,Integer.MIN_VALUE,0,Integer.MAX_VALUE};
        assertArrayEquals(partition(a,0),solution.pivotArray(a,0));
    }

    @Test void transferMethodsHandleMaximumOfficialLengths() {
        int[] zeros=new int[10000];new Duplicate1089().duplicateZeros(zeros);assertArrayEquals(new int[10000],zeros);
        int[] a=new int[100000];for(int i=0;i<a.length;i++)a[i]=i%19-9;
        assertArrayEquals(partition(a,0),new StablePivot2161().pivotArray(a,0));
    }
}
