package atlas.searching;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class UpperBoundJudgeTest {
    @Test void successorLettersAndRangeEndpointsMatchIndependentLinearAnswers() {
        for (int n = 2; n <= 8; n++) letters(new char[n],0,'a');
        for (int n = 0; n <= 8; n++) ranges(new int[n],0,-2);
        assertEquals('c',UpperBoundJudge.nextGreatestLetter(new char[]{'c','f','j'},'a'));
        assertEquals('f',UpperBoundJudge.nextGreatestLetter(new char[]{'c','f','j'},'c'));
        assertEquals('x',UpperBoundJudge.nextGreatestLetter(new char[]{'x','x','y','y'},'z'));
        assertArrayEquals(new int[]{3,4},UpperBoundJudge.searchRange(new int[]{5,7,7,8,8,10},8));
        assertArrayEquals(new int[]{-1,-1},UpperBoundJudge.searchRange(new int[]{5,7,7,8,8,10},6));
        assertArrayEquals(new int[]{-1,-1},UpperBoundJudge.searchRange(new int[0],0));
    }
    private void letters(char[] a,int p,char least) {
        if (p<a.length) {for(char c=least;c<='d';c++){a[p]=c;letters(a,p+1,c);}return;}
        if(a[0]==a[a.length-1])return;
        char[] before=a.clone();
        for(char t='a';t<='z';t++){
            char expected=a[0];for(char c:a)if(c>t){expected=c;break;}
            assertEquals(expected,UpperBoundJudge.nextGreatestLetter(a,t));
        }
        assertArrayEquals(before,a);
    }
    private void ranges(int[] a,int p,int least) {
        if(p<a.length){for(int v=least;v<=2;v++){a[p]=v;ranges(a,p+1,v);}return;}
        int[] before=a.clone();
        for(int t=-3;t<=3;t++){
            int first=-1,last=-1;for(int i=0;i<a.length;i++)if(a[i]==t){if(first<0)first=i;last=i;}
            assertArrayEquals(new int[]{first,last},UpperBoundJudge.searchRange(a,t));
        }
        assertArrayEquals(before,a);
    }
    @Test void closedDistanceIntervalsMatchNestedLoopsAndLeaveBothArraysAlone() {
        Random random=new Random(606);
        for(int round=0;round<15000;round++){
            int[] a=random.ints(1+random.nextInt(10),-1000,1001).toArray();
            int[] b=random.ints(1+random.nextInt(10),-1000,1001).toArray();int d=random.nextInt(101);
            int expected=0;for(int x:a){boolean far=true;for(int y:b)if(Math.abs(x-y)<=d)far=false;if(far)expected++;}
            int[] aa=a.clone(),bb=b.clone();assertEquals(expected,UpperBoundJudge.distanceValue(a,b,d));
            assertArrayEquals(aa,a);assertArrayEquals(bb,b);
        }
        assertEquals(2,UpperBoundJudge.distanceValue(new int[]{4,5,8},new int[]{10,9,1,8},2));
        assertEquals(2,UpperBoundJudge.distanceValue(new int[]{1,4,2,3},new int[]{-4,-3,6,10,20,30},3));
        assertEquals(1,UpperBoundJudge.distanceValue(new int[]{2,1,100,3},new int[]{-5,-2,10,-3,7},6));
        assertEquals(0,UpperBoundJudge.distanceValue(new int[]{-1000,1000},new int[]{-1000,1000},0));
        assertEquals(0,UpperBoundJudge.distanceValue(new int[]{0},new int[]{100},100));
        assertEquals(1,UpperBoundJudge.distanceValue(new int[]{0},new int[]{101},100));
    }
    @Test void officialDomainChecksAndMaximumShapesAreSeparateFromSearch() {
        char[] a=new char[10000];Arrays.fill(a,'a');a[a.length-1]='z';
        assertEquals('z',UpperBoundJudge.nextGreatestLetter(a,'a'));
        int[] same=new int[100000];Arrays.fill(same,1000000000);
        assertArrayEquals(new int[]{0,99999},UpperBoundJudge.searchRange(same,1000000000));
        assertArrayEquals(new int[]{-1,-1},UpperBoundJudge.searchRange(same,-1000000000));
        int[] v=new int[500],w=new int[500];Arrays.fill(v,-1000);Arrays.fill(w,1000);
        assertEquals(500,UpperBoundJudge.distanceValue(v,w,100));
        assertThrows(NullPointerException.class,()->UpperBoundJudge.nextGreatestLetter(null,'a'));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.nextGreatestLetter(new char[]{'a'},'a'));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.nextGreatestLetter(new char[]{'a','a'},'a'));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.nextGreatestLetter(new char[]{'z','a'},'a'));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.nextGreatestLetter(new char[]{'A','z'},'a'));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.nextGreatestLetter(new char[]{'a','z'},'A'));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.nextGreatestLetter(new char[10001],'a'));
        assertThrows(NullPointerException.class,()->UpperBoundJudge.searchRange(null,0));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.searchRange(new int[]{2,1},0));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.searchRange(new int[]{Integer.MIN_VALUE},0));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.searchRange(new int[100001],0));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.searchRange(new int[0],Integer.MAX_VALUE));
        assertThrows(NullPointerException.class,()->UpperBoundJudge.distanceValue(null,new int[]{0},0));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.distanceValue(new int[0],new int[]{0},0));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.distanceValue(new int[]{0},new int[501],0));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.distanceValue(new int[]{1001},new int[]{0},0));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.distanceValue(new int[]{0},new int[]{0},-1));
        assertThrows(IllegalArgumentException.class,()->UpperBoundJudge.distanceValue(new int[]{0},new int[]{0},101));
    }
}
