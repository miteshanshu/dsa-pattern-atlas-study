package atlas.hashing;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class MappingLookupTest {
    private record Key(int id, int forcedHash) {
        @Override public int hashCode() { return forcedHash; }
    }
    private static <K,V> MappingLookup.Lookup<V> expected(Map<K,V> map, K key) {
        return new MappingLookup.Lookup<>(map.containsKey(key), map.get(key));
    }
    @Test void nullPresenceReplacementAndDetachedStructure() {
        var map = new MappingLookup.ChainedMap<String,Integer>(1);
        assertEquals(new MappingLookup.Lookup<Integer>(false,null),map.get(null));
        assertEquals(new MappingLookup.Lookup<Integer>(false,null),map.put(null,null));
        assertTrue(map.containsKey(null));
        assertEquals(new MappingLookup.Lookup<Integer>(true,null),map.put(null,4));
        var saved=map.snapshot();
        assertEquals(new MappingLookup.Lookup<>(true,4),map.put(null,5));
        assertEquals(1,saved.size());
        assertEquals(4,saved.buckets().stream().flatMap(List::stream).findFirst().orElseThrow().value());
        assertThrows(UnsupportedOperationException.class,()->saved.buckets().clear());
        assertThrows(UnsupportedOperationException.class,()->saved.buckets().get(0).clear());
        assertEquals(new MappingLookup.Lookup<>(true,5),map.remove(null));
        assertFalse(map.remove(null).present());
        assertTrue(map.invariantHolds());
        assertThrows(IllegalArgumentException.class,()->new MappingLookup.ChainedMap<>(0));
        assertThrows(IllegalArgumentException.class,()->new MappingLookup.ChainedMap<>(Integer.MAX_VALUE));
    }
    @Test void allCollisionsRemoveHeadMiddleTailAndSignedHashes() {
        for(int hash:new int[]{0,-1,Integer.MIN_VALUE,Integer.MAX_VALUE}) {
            var map=new MappingLookup.ChainedMap<Key,Integer>(2);
            for(int i=0;i<90;i++)assertFalse(map.put(new Key(i,hash),i).present());
            int capacity=map.capacity();
            for(int i=0;i<90;i++)assertEquals(new MappingLookup.Lookup<>(true,i),map.put(new Key(i,hash),-i));
            assertEquals(capacity,map.capacity());
            for(int i=0;i<90;i+=2){assertEquals(new MappingLookup.Lookup<>(true,-i),map.remove(new Key(i,hash)));assertTrue(map.invariantHolds());}
            for(int i=89;i>=1;i-=2)assertEquals(new MappingLookup.Lookup<>(true,-i),map.remove(new Key(i,hash)));
            assertEquals(0,map.size());assertTrue(map.invariantHolds());
        }
    }
    @Test void randomHistoriesAgainstIndependentJdkMapAndLinearBaseline() {
        Random random=new Random(8012026L);
        for(int trial=0;trial<250;trial++) {
            var map=new MappingLookup.ChainedMap<Key,Integer>(1+random.nextInt(9));
            var baseline=new MappingLookup.LinearMap<Key,Integer>();
            Map<Key,Integer> oracle=new HashMap<>();
            for(int step=0;step<600;step++) {
                int id=random.nextInt(32);Key key=id==0?null:new Key(id,id%4==0?Integer.MIN_VALUE:id%3);
                Integer value=random.nextInt(7)==0?null:random.nextInt();
                var old=expected(oracle,key);int action=random.nextInt(3);
                if(action==0){assertEquals(old,map.put(key,value));assertEquals(old,baseline.put(key,value));oracle.put(key,value);}
                else if(action==1){assertEquals(old,map.remove(key));assertEquals(old,baseline.remove(key));oracle.remove(key);}
                else{assertEquals(old,map.get(key));assertEquals(old,baseline.get(key));}
                assertEquals(oracle.size(),map.size());assertEquals(oracle.size(),baseline.size());
                if(step%40==0)assertTrue(map.invariantHolds());
            }
            assertTrue(map.invariantHolds());
        }
    }
    @Test void resizingThresholdAndLargeDrain() {
        var map=new MappingLookup.ChainedMap<Integer,Integer>(4);
        for(int i=0;i<3;i++)map.put(i,-i);
        assertEquals(4,map.capacity());
        map.put(1,9);assertEquals(4,map.capacity());
        map.put(3,-3);assertEquals(8,map.capacity());
        for(int i=4;i<100000;i++)map.put(i,-i);
        for(int i=0;i<100000;i++)assertEquals(i==1?9:-i,map.get(i).value());
        for(int i=99999;i>=0;i--)assertTrue(map.remove(i).present());
        assertEquals(0,map.size());assertTrue(map.invariantHolds());
    }
    @Test void brokenMutableKeyIsExposedNotRepairedByHashing() {
        class Mutable {
            int id=1;
            @Override public int hashCode(){return id;}
            @Override public boolean equals(Object o){return o instanceof Mutable m && id==m.id;}
        }
        var map=new MappingLookup.ChainedMap<Mutable,Integer>();var key=new Mutable();map.put(key,8);key.id=2;
        assertFalse(map.get(key).present());assertFalse(map.invariantHolds());
        key.id=1;assertEquals(8,map.get(key).value());assertTrue(map.invariantHolds());
    }
    @Test void ownedTraceKeepsPastStatesAndExplicitAbsence() {
        var commands=List.of(new MappingLookup.Operation(MappingLookup.Action.PUT,"Aa",1),new MappingLookup.Operation(MappingLookup.Action.PUT,"BB",2),new MappingLookup.Operation(MappingLookup.Action.PUT,"Aa",null),new MappingLookup.Operation(MappingLookup.Action.GET,"Aa",null),new MappingLookup.Operation(MappingLookup.Action.REMOVE,"BB",null));
        var trace=MappingLookup.trace(commands);
        assertEquals(5,trace.size());assertEquals(1,trace.get(0).after().size());assertEquals(2,trace.get(1).after().size());
        assertEquals(new MappingLookup.Lookup<Integer>(true,null),trace.get(3).result());
        assertEquals(new MappingLookup.Lookup<>(true,2),trace.get(4).result());
        assertThrows(UnsupportedOperationException.class,trace::clear);
        assertThrows(IllegalArgumentException.class,()->MappingLookup.trace(Collections.nCopies(49,commands.get(0))));
        assertThrows(NullPointerException.class,()->MappingLookup.trace(Arrays.asList(commands.get(0),null)));
    }
}
