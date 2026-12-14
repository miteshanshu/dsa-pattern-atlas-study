package atlas.hashing;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Function;
import static org.junit.jupiter.api.Assertions.*;

class CanonicalBucketsTest {
    private static List<Function<String[], List<List<Integer>>>> methods() {
        return List.of(CanonicalBuckets::byCounts, CanonicalBuckets::bySortedLetters,
                CanonicalBuckets::byRepresentatives);
    }
    private static List<List<Integer>> reference(String[] words) {
        List<List<Integer>> groups = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            int[] a = new int[26];
            for (char c : words[i].toCharArray()) a[c - 'a']++;
            List<Integer> found = null;
            for (List<Integer> group : groups) {
                int[] b = new int[26];
                for (char c : words[group.get(0)].toCharArray()) b[c - 'a']++;
                if (Arrays.equals(a,b)) { found = group; break; }
            }
            if (found == null) { found = new ArrayList<>(); groups.add(found); }
            found.add(i);
        }
        return groups;
    }
    @Test void stableIndicesKeepEveryOccurrence() {
        String[] words = {"eat","tea","tan","ate","","","bat"};
        var expected = List.of(List.of(0,1,3),List.of(2),List.of(4,5),List.of(6));
        for (var method : methods()) assertEquals(expected, method.apply(words));
        for (var method : methods()) assertEquals(List.of(),method.apply(new String[0]));
    }
    @Test void exhaustiveSmallListsAgainstIndependentCounts() {
        String[] pool = {"","a","b","ab","ba","aa","bb"};
        int cases = 0;
        for (int n = 0, limit = 1; n <= 5; n++, limit *= pool.length) {
            for (int code = 0; code < limit; code++) {
                int digits = code; String[] words = new String[n];
                for (int i=0;i<n;i++,digits/=pool.length) words[i]=pool[digits%pool.length];
                for (var method : methods()) assertEquals(reference(words),method.apply(words));
                cases++;
            }
        }
        assertEquals(19608,cases);
    }
    @Test void seededListsAndSignatureEquivalence() {
        Random random = new Random(8112026L);
        for (int trial=0;trial<1000;trial++) {
            String[] words = new String[random.nextInt(18)];
            for (int i=0;i<words.length;i++) {
                char[] value = new char[random.nextInt(15)];
                for (int j=0;j<value.length;j++) value[j]=(char)('a'+random.nextInt(5));
                words[i]=new String(value);
            }
            for (var method : methods()) assertEquals(reference(words),method.apply(words));
            for (String a : words) for (String b : words) {
                char[] x=a.toCharArray(),y=b.toCharArray(); Arrays.sort(x);Arrays.sort(y);
                var first=CanonicalBuckets.Signature.of(a);var second=CanonicalBuckets.Signature.of(b);
                assertEquals(Arrays.equals(x,y),first.equals(second));
                if (first.equals(second)) assertEquals(first.hashCode(),second.hashCode());
            }
        }
    }
    @Test void realHashCollisionDoesNotMergeUnequalSignatures() {
        String a="a",b="b".repeat(31);
        var first=CanonicalBuckets.Signature.of(a);var second=CanonicalBuckets.Signature.of(b);
        assertEquals(first.hashCode(),second.hashCode());assertNotEquals(first,second);
        Map<CanonicalBuckets.Signature,Integer> map=new HashMap<>();map.put(first,1);map.put(second,2);
        assertEquals(2,map.size());assertEquals(1,map.get(first));assertEquals(2,map.get(second));
        assertEquals(List.of(List.of(0,2),List.of(1)),CanonicalBuckets.byCounts(new String[]{a,b,a}));
        assertFalse(first.equals(null));assertFalse(first.equals("a"));assertEquals(first,first);
    }
    @Test void countKeysRetainMultiplicityAndBoundaries() {
        String x="a"+"b".repeat(11),y="a".repeat(11)+"b";
        var expected=List.of(List.of(0,2),List.of(1),List.of(3),List.of(4));
        for (var method:methods()) assertEquals(expected,method.apply(new String[]{x,y,x,"aab","abb"}));
        int[] count=CanonicalBuckets.Signature.of("aab").counts();assertEquals(2,count[0]);
        count[0]=99;assertEquals(2,CanonicalBuckets.Signature.of("aab").counts()[0]);
        var key=CanonicalBuckets.Signature.of("aab");int hash=key.hashCode();key.counts()[0]=999;
        assertEquals(CanonicalBuckets.Signature.of("baa"),key);assertEquals(hash,key.hashCode());
    }
    @Test void detachedImmutableResultsAndNoInputMutation() {
        String[] words={"ab","ba","x"},before=words.clone();
        for(var method:methods()) {
            var result=method.apply(words);assertThrows(UnsupportedOperationException.class,()->result.add(List.of()));
            assertThrows(UnsupportedOperationException.class,()->result.get(0).add(99));
            assertArrayEquals(before,words);words[0]="z";assertEquals(List.of(List.of(0,1),List.of(2)),result);
            words[0]="ab";assertEquals(result,method.apply(words));
        }
    }
    @Test void nullAlphabetAndLongCountContracts() {
        for(var method:methods()) {
            assertThrows(NullPointerException.class,()->method.apply(null));
            assertThrows(NullPointerException.class,()->method.apply(new String[]{"a",null}));
            for(String s:new String[]{"A","é","a!","\uD83D\uDE00"})
                assertThrows(IllegalArgumentException.class,()->method.apply(new String[]{"a",s}));
        }
        assertThrows(NullPointerException.class,()->CanonicalBuckets.Signature.of(null));
        assertThrows(IllegalArgumentException.class,()->CanonicalBuckets.Signature.of("A"));
        String a="a".repeat(70000)+"b",b="b"+"a".repeat(70000);
        assertEquals(List.of(List.of(0,1)),CanonicalBuckets.byCounts(new String[]{a,b}));
        assertEquals(70000,CanonicalBuckets.Signature.of(a).counts()[0]);
        String[] many=new String[10000];Arrays.fill(many,"ab");
        assertEquals(10000,CanonicalBuckets.byCounts(many).get(0).size());
    }
}
