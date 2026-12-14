package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ContainerDominanceTest {
    @Test void examplesAndWrongGreedyChoices() {
        assertAllVariants(new int[]{1,8,6,2,5,4,8,3,7}, 49);
        assertAllVariants(new int[]{1,1}, 1);
        assertAllVariants(new int[]{1,100,100}, 100);
        assertAllVariants(new int[]{8,1,1,8,7}, 28);
        assertAllVariants(new int[]{2,9,1,8}, 16);
        assertAllVariants(new int[]{0,0,0,0}, 0);
    }

    @Test void completeSmallHeightSpacesAndWitnesses() {
        for (int n = 0; n <= 7; n++) {
            int count = 1;
            for (int i = 0; i < n; i++) count *= 4;
            for (int code = 0; code < count; code++) {
                int[] h = new int[n];
                for (int i = 0, k = code; i < n; i++, k /= 4) h[i] = k % 4;
                assertAllVariants(h, oracle(null, h));
            }
        }
    }

    @Test void orderedNonuniformCoordinatesAndInputPreservation() {
        Random random = new Random(910);
        for (int trial = 0; trial < 3000; trial++) {
            int n = random.nextInt(35), current = -10000;
            int[] x = new int[n], h = new int[n];
            for (int i = 0; i < n; i++) {
                current += 1 + random.nextInt(50);
                x[i] = current;
                h[i] = random.nextInt(1000);
            }
            int[] originalX = x.clone(), originalH = h.clone();
            long expected = oracle(x, h);
            for (var result : new ContainerDominance.Result[]{
                    ContainerDominance.allPairsAt(x,h), ContainerDominance.shorterEndAt(x,h),
                    ContainerDominance.skipDominatedAt(x,h)}) check(result,x,h,expected);
            assertArrayEquals(originalX,x);
            assertArrayEquals(originalH,h);
        }
        int[] x = {0,1,100}, h = {10,10,1};
        assertEquals(100, ContainerDominance.shorterEndAt(x,h).area());
        assertEquals(10, ContainerDominance.shorterEnd(h).area());
    }

    @Test void zeroTieAndMeasuredWorkContracts() {
        int[] h = {0,0,0,0};
        assertEquals(1,ContainerDominance.allPairs(h).right());
        assertEquals(3,ContainerDominance.shorterEnd(h).right());
        assertEquals(3,ContainerDominance.skipDominated(h).right());
        assertEquals(6,ContainerDominance.allPairs(h).pairsMeasured());
        assertEquals(3,ContainerDominance.shorterEnd(h).pairsMeasured());
        assertEquals(1,ContainerDominance.skipDominated(h).pairsMeasured());
        assertEquals(3,ContainerDominance.skipDominated(h).endpointsRetired());
        for (int n = 0; n < 100; n++) {
            int[] flat = new int[n]; Arrays.fill(flat,7);
            assertEquals(Math.max(0,n-1),ContainerDominance.shorterEnd(flat).pairsMeasured());
            assertEquals(Math.max(0,n-1),ContainerDominance.skipDominated(flat).endpointsRetired());
            assertEquals(n < 2 ? 0 : 1,ContainerDominance.skipDominated(flat).pairsMeasured());
        }
    }

    @Test void fullIntArithmeticAndLargeLinearCases() {
        int[] x = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        int[] h = {Integer.MAX_VALUE, Integer.MAX_VALUE};
        long area = 9223372030412324865L;
        assertEquals(area,ContainerDominance.allPairsAt(x,h).area());
        assertEquals(area,ContainerDominance.shorterEndAt(x,h).area());
        assertEquals(area,ContainerDominance.skipDominatedAt(x,h).area());
        int[] many = new int[200000]; Arrays.fill(many,Integer.MAX_VALUE);
        assertEquals(199999L*Integer.MAX_VALUE,ContainerDominance.shorterEnd(many).area());
        assertEquals(199999L*Integer.MAX_VALUE,ContainerDominance.skipDominated(many).area());
        assertEquals(1,ContainerDominance.skipDominated(many).pairsMeasured());
    }

    @Test void badContractsAndNoPair() {
        assertThrows(NullPointerException.class,()->ContainerDominance.shorterEnd(null));
        assertThrows(NullPointerException.class,()->ContainerDominance.allPairs(null));
        assertThrows(NullPointerException.class,()->ContainerDominance.skipDominated(null));
        assertThrows(NullPointerException.class,()->ContainerDominance.shorterEndAt(null,new int[0]));
        assertThrows(NullPointerException.class,()->ContainerDominance.allPairsAt(new int[0],null));
        assertThrows(IllegalArgumentException.class,()->ContainerDominance.shorterEnd(new int[]{2,-1,3}));
        assertThrows(IllegalArgumentException.class,()->ContainerDominance.allPairs(new int[]{-1}));
        assertThrows(IllegalArgumentException.class,()->ContainerDominance.skipDominated(new int[]{-1}));
        assertThrows(IllegalArgumentException.class,()->ContainerDominance.shorterEndAt(new int[]{1},new int[0]));
        assertThrows(IllegalArgumentException.class,()->ContainerDominance.allPairsAt(new int[]{1,1},new int[]{1,1}));
        assertThrows(IllegalArgumentException.class,()->ContainerDominance.skipDominatedAt(new int[]{2,1},new int[]{1,1}));
        assertAllVariants(new int[0],0);
        assertAllVariants(new int[]{5},0);
        assertEquals(-1,ContainerDominance.shorterEnd(new int[]{5}).left());
        assertEquals(-1,ContainerDominance.skipDominated(new int[0]).right());
    }

    private static long oracle(int[] x,int[] h) {
        long best = 0;
        for(int i=0;i<h.length;i++) for(int j=i+1;j<h.length;j++) {
            long width = x == null ? j-i : (long)x[j]-x[i];
            long area = width * (h[i] < h[j] ? h[i] : h[j]);
            if(area>best)best=area;
        }
        return best;
    }
    private static void assertAllVariants(int[] h,long expected) {
        int[] saved = h.clone();
        var baseline=ContainerDominance.allPairs(h);
        var one=ContainerDominance.shorterEnd(h);
        var skip=ContainerDominance.skipDominated(h);
        for(var r:new ContainerDominance.Result[]{baseline,one,skip})check(r,null,h,expected);
        assertEquals((long)h.length*(h.length-1)/2,baseline.pairsMeasured());
        assertEquals(Math.max(0,h.length-1),one.pairsMeasured());
        assertEquals(Math.max(0,h.length-1),skip.endpointsRetired());
        assertTrue(skip.pairsMeasured()<=one.pairsMeasured());
        assertArrayEquals(saved,h);
    }
    private static void check(ContainerDominance.Result r,int[] x,int[] h,long expected) {
        assertEquals(expected,r.area());
        if(h.length<2){assertEquals(-1,r.left());assertEquals(-1,r.right());return;}
        assertTrue(0<=r.left()&&r.left()<r.right()&&r.right()<h.length);
        long width=x==null?r.right()-r.left():(long)x[r.right()]-x[r.left()];
        assertEquals(r.area(),width*Math.min(h[r.left()],h[r.right()]));
    }
}
