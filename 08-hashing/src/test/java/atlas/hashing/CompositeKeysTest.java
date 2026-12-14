package atlas.hashing;
import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CompositeKeysTest {
    private record Colliding(int a,int b) { @Override public int hashCode() { return 0; } }
    private record ArrayRecord(int[] a) { }
    @Test void fullWidthPackingAndEquality() {
        int[] edges = {Integer.MIN_VALUE,Integer.MAX_VALUE,-1,0,1,31,65536};
        Set<Long> seen = new HashSet<>(); long checks = 0;
        for (int a:edges) for (int b:edges) {
            assertTrue(seen.add(CompositeKeys.pack(a,b)));
            assertEquals(new CompositeKeys.Pair(a,b),CompositeKeys.unpack(CompositeKeys.pack(a,b))); checks++;
        }
        Random r = new Random(818);
        for (int k=0;k<100000;k++) {
            int a=r.nextInt(),b=r.nextInt();
            assertEquals(new CompositeKeys.Pair(a,b),CompositeKeys.unpack(CompositeKeys.pack(a,b)));
            assertEquals(CompositeKeys.unordered(a,b),CompositeKeys.unordered(b,a));checks+=2;
        }
        assertNotEquals(CompositeKeys.pack(1,32),CompositeKeys.pack(2,1));
        assertEquals(31*1+32,31*2+1);
        assertNotEquals(CompositeKeys.pack(1,-1),CompositeKeys.pack(2,-1));
        assertNotEquals(((long)1)<<32,1<<32);
        System.out.println("custom core encoding checks: "+checks);
    }
    @Test void contentIdentityAndForcedCollisions() {
        Map<Colliding,Integer> map = new HashMap<>();
        for(int i=0;i<500;i++)map.put(new Colliding(i,-i),i);
        for(int i=0;i<500;i++)assertEquals(i,map.get(new Colliding(i,-i)));
        int[] source={1,2}; CompositeKeys.VectorKey a=new CompositeKeys.VectorKey(source);
        source[0]=99; int[] output=a.values();output[1]=99;
        CompositeKeys.VectorKey b=new CompositeKeys.VectorKey(new int[]{1,2});
        assertEquals(a,b);assertEquals(a.hashCode(),b.hashCode());
        assertNotEquals(new ArrayRecord(new int[]{1}),new ArrayRecord(new int[]{1}));
        assertEquals(Map.of(new CompositeKeys.Pair(1,2),2L),CompositeKeys.frequencies(new int[][]{{1,2},{2,1}},true));
        assertEquals(2,CompositeKeys.frequencies(new int[][]{{1,2},{2,1}},false).size());
        assertThrows(UnsupportedOperationException.class,()->CompositeKeys.frequencies(new int[][]{{1,2}},false).clear());
        assertThrows(IllegalArgumentException.class,()->CompositeKeys.frequencies(new int[][]{{1}},false));
        assertThrows(NullPointerException.class,()->new CompositeKeys.VectorKey(null));
        assertThrows(NullPointerException.class,()->CompositeKeys.frequencies(null,false));
    }
    @Test void normalizedDirectionsAndExtremeDifferences() {
        assertEquals(new CompositeKeys.Direction(1,2),new CompositeKeys.Direction(-2,-4));
        assertEquals(new CompositeKeys.Direction(1,0),new CompositeKeys.Direction(-300,0));
        assertEquals(new CompositeKeys.Direction(0,1),new CompositeKeys.Direction(0,-300));
        assertEquals(new CompositeKeys.Direction(1,1),CompositeKeys.direction(Integer.MIN_VALUE,Integer.MIN_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE));
        assertEquals(new CompositeKeys.Direction(4294967295L,1),CompositeKeys.direction(0,Integer.MIN_VALUE,1,Integer.MAX_VALUE));
        assertThrows(IllegalArgumentException.class,()->new CompositeKeys.Direction(0,0));
        assertThrows(IllegalArgumentException.class,()->new CompositeKeys.Direction(Long.MIN_VALUE,1));
        assertThrows(IllegalArgumentException.class,()->new CompositeKeys.Direction(Long.MAX_VALUE,1));
        Random random=new Random(1818);
        for(int k=0;k<30000;k++) {
            int x=random.nextInt(),y=random.nextInt(),u=random.nextInt(),v=random.nextInt();
            assertEquals(CompositeKeys.direction(x,y,u,v),CompositeKeys.direction(u,v,x,y));
        }
    }
}
