package atlas.hashing;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;
import atlas.hashing.nativeadapters.*;

class MappingPracticeTest {
    @Test void complementsUseEarlierIndicesAndWideArithmetic() {
        var s=new MappingTwoSum1();
        int[][] inputs={{2,7,11,15},{3,2,4},{3,3},{Integer.MIN_VALUE,0,Integer.MAX_VALUE}};
        int[] targets={9,6,6,-1};
        for(int t=0;t<inputs.length;t++) {int[] a=inputs[t],saved=a.clone(),p=s.twoSum(a,targets[t]);assertNotEquals(p[0],p[1]);assertEquals(targets[t],(long)a[p[0]]+a[p[1]]);assertArrayEquals(saved,a);}
        assertThrows(IllegalArgumentException.class,()->s.twoSum(new int[]{Integer.MAX_VALUE,1},Integer.MIN_VALUE));
        assertThrows(IllegalArgumentException.class,()->s.twoSum(new int[]{3},6));
        assertThrows(NullPointerException.class,()->s.twoSum(null,0));
    }
    @Test void versionHistoryChoosesLatestTimeNotLatestWrite() {
        var s=new MappingTime981();s.set("foo","bar",1);
        assertEquals("bar",s.get("foo",1));assertEquals("bar",s.get("foo",3));
        s.set("foo","bar2",4);assertEquals("bar2",s.get("foo",4));assertEquals("bar2",s.get("foo",5));
        assertEquals("bar",s.get("foo",2));assertEquals("",s.get("foo",0));assertEquals("",s.get("missing",100));
        assertThrows(IllegalArgumentException.class,()->s.set("other","bad",4));assertEquals("",s.get("other",999));
        s.set("other","yes",5);assertEquals("yes",s.get("other",Integer.MAX_VALUE));
        assertThrows(NullPointerException.class,()->s.set(null,"bad",6));s.set("foo","last",6);assertEquals("last",s.get("foo",6));
    }
    @Test void countBucketsHandleTiesAndEmptyTransitions() {
        var s=new MappingCount432();assertEquals("",s.getMaxKey());assertEquals("",s.getMinKey());
        s.inc("hello");s.inc("hello");assertEquals("hello",s.getMaxKey());assertEquals("hello",s.getMinKey());
        s.inc("leet");assertEquals("hello",s.getMaxKey());assertEquals("leet",s.getMinKey());
        s.dec("hello");assertTrue(Set.of("hello","leet").contains(s.getMinKey()));s.dec("leet");assertEquals("hello",s.getMinKey());
        s.dec("hello");assertEquals("",s.getMaxKey());assertEquals("",s.getMinKey());
        assertThrows(IllegalArgumentException.class,()->s.dec("missing"));assertThrows(NullPointerException.class,()->s.inc(null));
    }
    @Test void countEndpointsAgreeWithScanningOracle() {
        Random random=new Random(801432);
        for(int trial=0;trial<80;trial++){
            var s=new MappingCount432();Map<String,Integer> oracle=new HashMap<>();
            for(int step=0;step<1000;step++){
                String k="k"+random.nextInt(15);
                if(random.nextBoolean()||!oracle.containsKey(k)){s.inc(k);oracle.merge(k,1,Integer::sum);}
                else{s.dec(k);if(oracle.get(k)==1)oracle.remove(k);else oracle.put(k,oracle.get(k)-1);}
                if(oracle.isEmpty()){assertEquals("",s.getMinKey());assertEquals("",s.getMaxKey());}
                else{assertEquals(Collections.min(oracle.values()),oracle.get(s.getMinKey()));assertEquals(Collections.max(oracle.values()),oracle.get(s.getMaxKey()));}
            }
        }
    }
}
