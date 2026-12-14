package atlas.hashing;

import atlas.hashing.CollisionTables;
import java.util.*;
import atlas.hashing.adapters.collisions.*;
import org.junit.jupiter.api.Test;
public class CollisionTablesTest {
 @Test void checksCore(){CollisionCoreChecks.run();}
 @Test void checksPractice(){CollisionPracticeChecks.run();}
}
final class CollisionCoreChecks {
    static void check(boolean b) { if (!b) throw new AssertionError(); }
    static void same(CollisionTables.Lookup got, Integer expected) {
        check(got.present() == (expected != null));
        if (expected != null) check(got.value() == expected);
    }
    static void boundaries(){
        CollisionTables.LinearProbing p=new CollisionTables.LinearProbing(8);
        for(int i=0;i<4;i++)p.put(i,i);
        for(int i=0;i<4;i++)p.remove(i);
        p.put(4,4);p.put(5,5);check(p.capacity()==8&&p.tombstones()==4);
        p.put(6,6);check(p.capacity()==8&&p.tombstones()==0&&p.size()==3);
        for(int i=4;i<=6;i++)check(p.get(i).present()&&p.get(i).value()==i);
        CollisionTables.Chained c=new CollisionTables.Chained(8);
        for(int k:new int[]{7,15,23})c.put(k,k);
        check(c.chainLengths()[7]==3);check(c.remove(15).value()==15);check(c.remove(23).value()==23);check(c.remove(7).value()==7);check(c.size()==0);
        int[] lengths=c.chainLengths();lengths[0]=999;check(c.chainLengths()[0]==0);
        p=new CollisionTables.LinearProbing(CollisionTables.MAX_CAPACITY);
        int half=CollisionTables.MAX_CAPACITY/2;
        for(int i=0;i<half;i++)p.put(i,i^17);
        check(p.size()==half);check(p.put(0,0).present());
        try{p.put(-1,7);throw new AssertionError();}catch(IllegalStateException expected){}
        check(p.size()==half&&!p.get(-1).present());for(int i=1;i<half;i++)check(p.get(i).value()==(i^17));
        p.remove(0);p.put(-1,Integer.MIN_VALUE);check(p.size()==half&&p.get(-1).value()==Integer.MIN_VALUE);
        System.out.println("same-capacity cleanup;head/middle/tail unlink;detached chain snapshot;524288limit inserts;update-at-limit;rejection unchanged;remove/refill passed");
    }
    static void run() {
        boundaries();
        Random random = new Random(816705380432L);
        long operations = 0;
        for (int round=0; round<300; round++) {
            CollisionTables.IntMap[] maps={new CollisionTables.Chained(2),new CollisionTables.LinearProbing(2)};
            Map<Integer,Integer> oracle=new TreeMap<>();
            for(int step=0;step<5000;step++) {
                int key=switch(step%7) {case 0 -> Integer.MIN_VALUE;case 1 -> Integer.MAX_VALUE;case 2 -> 0;case 3 -> random.nextInt(100)*1024-51200;default -> random.nextInt(500)-250;};
                int value=random.nextInt();int action=random.nextInt(3);Integer expected;
                if(action==0) {expected=oracle.put(key,value);for(var map:maps)same(map.put(key,value),expected);}
                else if(action==1) {expected=oracle.remove(key);for(var map:maps)same(map.remove(key),expected);}
                else {expected=oracle.get(key);for(var map:maps)same(map.get(key),expected);}
                for(var map:maps)check(map.size()==oracle.size());
                if(step%100==0)for(var e:oracle.entrySet())for(var map:maps)same(map.get(e.getKey()),e.getValue());
                operations++;
            }
        }
        CollisionTables.LinearProbing table=new CollisionTables.LinearProbing(8);
        table.put(7,10);table.put(15,20);table.put(23,30);table.remove(7);
        same(table.get(23),30);same(table.put(23,31),30);check(table.size()==2);check(table.tombstones()==1);
        String[] before=table.slots();before[7]="broken";check(!table.slots()[7].equals("broken"));
        table.put(31,40);check(table.tombstones()==0);same(table.get(15),20);same(table.get(31),40);
        for(var map:List.<CollisionTables.IntMap>of(new CollisionTables.Chained(),new CollisionTables.LinearProbing())) {
            for(int i=0;i<20000;i++)same(map.put(i,i^123),null);
            for(int i=0;i<20000;i++)same(map.remove(i),i^123);
            check(map.size()==0);
            for(int i=-10000;i<10000;i++)same(map.put(i,Integer.MIN_VALUE),null);
            for(int i=-10000;i<10000;i++)same(map.get(i),Integer.MIN_VALUE);
        }
        for(int bad:new int[]{Integer.MIN_VALUE,-1,0,1,CollisionTables.MAX_CAPACITY+1,Integer.MAX_VALUE}) {
            try {new CollisionTables.Chained(bad);throw new AssertionError();}catch(IllegalArgumentException ok){}
            try {new CollisionTables.LinearProbing(bad);throw new AssertionError();}catch(IllegalArgumentException ok){}
        }
        System.out.println(operations+" differential operations;300 streams;collision/wrap/delete/update/tombstone reuse;extreme keys/values;20000 grow/delete/reinsert;capacity rejection passed");
    }
}
final class CollisionPracticeChecks {
    static void check(boolean b){if(!b)throw new AssertionError();}
    static String key(int n){return "k"+(char)('a'+n/26)+(char)('a'+n%26);}
    static void run(){
        Random random=new Random(705380432L);long checks=0;
        for(int run=0;run<100;run++){
            CollisionSet705 set=new CollisionSet705();Set<Integer> oracle=new TreeSet<>();
            for(int step=0;step<10000;step++){
                int key=step%2==0?random.nextInt(977)*1024:random.nextInt(1000001);int op=random.nextInt(3);
                if(op==0){set.add(key);oracle.add(key);}else if(op==1){set.remove(key);oracle.remove(key);}else check(set.contains(key)==oracle.contains(key));
                if(step%100==0)for(int x:oracle)check(set.contains(x));checks++;
            }
        }
        for(int run=0;run<200;run++){
            CollisionRandom380 set=new CollisionRandom380();Set<Integer> oracle=new TreeSet<>();
            for(int step=0;step<5000;step++){
                int val=switch(step%5){case 0->Integer.MIN_VALUE;case 1->Integer.MAX_VALUE;default->random.nextInt(500)-250;};
                if(random.nextBoolean())check(set.insert(val)==oracle.add(val));else check(set.remove(val)==oracle.remove(val));
                if(!oracle.isEmpty())check(oracle.contains(set.getRandom()));checks++;
            }
            for(int val:new ArrayList<>(oracle))check(set.remove(val));check(set.insert(73));for(int i=0;i<100;i++)check(set.getRandom()==73);
        }
        for(int run=0;run<200;run++){
            CollisionCount432 data=new CollisionCount432();Map<String,Integer> oracle=new TreeMap<>();
            check(data.getMaxKey().equals("")&&data.getMinKey().equals(""));
            for(int step=0;step<5000;step++){
                String k=key(random.nextInt(100));
                if(!oracle.containsKey(k)||random.nextBoolean()){data.inc(k);oracle.merge(k,1,Integer::sum);}else{data.dec(k);int left=oracle.get(k)-1;if(left==0)oracle.remove(k);else oracle.put(k,left);}
                if(oracle.isEmpty())check(data.getMinKey().equals("")&&data.getMaxKey().equals(""));
                else{check(oracle.containsKey(data.getMinKey()));check(oracle.containsKey(data.getMaxKey()));check(oracle.get(data.getMinKey()).equals(Collections.min(oracle.values())));check(oracle.get(data.getMaxKey()).equals(Collections.max(oracle.values())));}
                checks++;
            }
            for(String k:new ArrayList<>(oracle.keySet()))for(int i=oracle.get(k);i>0;i--)data.dec(k);
            check(data.getMinKey().equals("")&&data.getMaxKey().equals(""));data.inc("again");check(data.getMinKey().equals("again")&&data.getMaxKey().equals("again"));
        }
        // Symmetric sample check is a smoke test, not proof of randomness.
        CollisionRandom380 sampling=new CollisionRandom380();for(int i=0;i<5;i++)sampling.insert(i);int[] counts=new int[5];for(int i=0;i<100000;i++)counts[sampling.getRandom()]++;for(int n:counts)check(n>17000&&n<23000);
        System.out.println(checks+" independent operation checks;100set/200random/200count streams;collision chains;extremes;empty/refill;tie-aware extrema;100000random-sample smoke check passed");
    }
}
