package atlas.twopointers.adapters.convergence;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
class ConvergencePracticeTest {
    static int container(int[] a) {
        int best=0;for(int i=0;i<a.length;i++)for(int j=i+1;j<a.length;j++)
            best=Math.max(best,Math.min(a[i],a[j])*(j-i));return best;
    }
    static int rain(int[] a) {
        int total=0;
        for(int i=0;i<a.length;i++){
            int left=0,right=0;
            for(int j=0;j<=i;j++)left=Math.max(left,a[j]);
            for(int j=i;j<a.length;j++)right=Math.max(right,a[j]);
            total+=Math.min(left,right)-a[i];
        }
        return total;
    }
    @Test void reverseAgainstIndexMapping() {
        Random r=new Random(344);Reverse344 s=new Reverse344();
        for(int t=0;t<30000;t++){
            char[] a=new char[r.nextInt(100)],b=new char[a.length];
            for(int i=0;i<a.length;i++)a[i]=(char)(32+r.nextInt(95));
            for(int i=0;i<a.length;i++)b[i]=a[a.length-1-i];
            s.reverseString(a);assertArrayEquals(b,a);
        }
        char[] a="hello".toCharArray();s.reverseString(a);assertEquals("olleh",new String(a));
        a="Hannah".toCharArray();s.reverseString(a);assertEquals("hannaH",new String(a));
    }
    @Test void containerAgainstAllPairs() {
        Random r=new Random(11);Container11 s=new Container11();
        for(int t=0;t<30000;t++){
            int[]a=new int[r.nextInt(50)];for(int i=0;i<a.length;i++)a[i]=r.nextInt(10001);
            int[] copy=a.clone();assertEquals(container(a),s.maxArea(a));assertArrayEquals(copy,a);
        }
        assertEquals(49,s.maxArea(new int[]{1,8,6,2,5,4,8,3,7}));assertEquals(1,s.maxArea(new int[]{1,1}));
        int[]a=new int[100000];Arrays.fill(a,10000);assertEquals(999990000,s.maxArea(a));
        assertThrows(ArithmeticException.class,()->s.maxArea(new int[]{Integer.MAX_VALUE,0,Integer.MAX_VALUE}));
    }
    @Test void rainAgainstIndependentPerIndexMaxima() {
        Random r=new Random(42);Rain42 s=new Rain42();
        for(int t=0;t<30000;t++){
            int[]a=new int[r.nextInt(50)];for(int i=0;i<a.length;i++)a[i]=r.nextInt(100001);
            int[]copy=a.clone();assertEquals(rain(a),s.trap(a));assertArrayEquals(copy,a);
        }
        assertEquals(6,s.trap(new int[]{0,1,0,2,1,0,1,3,2,1,2,1}));assertEquals(9,s.trap(new int[]{4,2,0,3,2,5}));
        int[]a=new int[20000];a[0]=a[a.length-1]=100000;assertEquals(1999800000,s.trap(a));
        assertThrows(ArithmeticException.class,()->s.trap(new int[]{Integer.MAX_VALUE,0,0,Integer.MAX_VALUE}));
        assertThrows(IllegalArgumentException.class,()->s.trap(new int[]{-1}));
    }
}
