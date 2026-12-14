package atlas.searching;

import org.junit.jupiter.api.Test;
import java.util.*;
import java.util.function.BiFunction;
import java.util.stream.IntStream;
import static org.junit.jupiter.api.Assertions.*;

class LinearSearchTest {
    @Test void exhaustiveOriginalIndexContracts() {
        for (int n = 0, power = 1; n <= 8; n++, power *= 3) for (int code = 0; code < power; code++) {
            int[] a = new int[n]; int x = code;
            for (int i = 0; i < n; i++, x /= 3) a[i] = x % 3 - 1;
            for (int target = -2; target <= 2; target++) {
                final int t = target;
                List<Integer> expected = IntStream.range(0, n).filter(i -> a[i] == t).boxed().toList();
                int first = expected.isEmpty() ? -1 : expected.get(0);
                int last = expected.isEmpty() ? -1 : expected.get(expected.size()-1);
                int[] before = a.clone();
                assertEquals(first, LinearSearch.firstIndex(a,t));
                assertEquals(last, LinearSearch.lastIndex(a,t));
                assertEquals(expected, LinearSearch.allIndices(a,t));
                assertEquals(expected.size(), LinearSearch.count(a,t));
                assertEquals(first < 0 ? n : first+1, LinearSearch.inspectFirst(a,t).comparisons());
                assertArrayEquals(before,a);
            }
        }
    }

    @Test void sortedRanksUseIndependentSortedOracle() {
        Random r = new Random(601);
        for (int test = 0; test < 1200; test++) {
            int[] a = new int[r.nextInt(80)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(15)-7;
            int t = r.nextInt(19)-9;
            int[] sorted = a.clone(), before = a.clone(); Arrays.sort(sorted);
            List<Integer> expected = IntStream.range(0, sorted.length).filter(i -> sorted[i]==t).boxed().toList();
            assertEquals(expected,LinearSearch.sortedTargetIndicesByCounting(a,t));
            assertEquals(expected,LinearSearch.sortedTargetIndicesBySorting(a,t));
            assertArrayEquals(before,a);
        }
        int[] values = {Integer.MAX_VALUE, Integer.MIN_VALUE, 0, Integer.MAX_VALUE};
        assertEquals(List.of(2,3),LinearSearch.sortedTargetIndicesByCounting(values,Integer.MAX_VALUE));
        assertEquals(List.of(0,3),LinearSearch.allIndices(values,Integer.MAX_VALUE));
    }

    @Test void nestedMembershipEveryBinaryWordAndCodeUnit() {
        List<String> pool = new ArrayList<>();
        for (int n = 0; n <= 8; n++) for (int mask = 0; mask < (1<<n); mask++) {
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < n; i++) s.append((mask&(1<<i))==0?'a':'b');
            pool.add(s.toString());
        }
        pool.add("\ud83d\ude00"); pool.add("\u0000");
        String[] words = pool.toArray(String[]::new);
        for (char target : new char[]{'a','b','z','\ud83d','\ude00','\u0000'}) {
            List<Integer> expected = IntStream.range(0,words.length).filter(i -> words[i].indexOf(target)>=0).boxed().toList();
            assertEquals(expected,LinearSearch.wordsContaining(words,target));
        }
        assertEquals(List.of(0),LinearSearch.wordsContaining(new String[]{"aaaa"},'a'));
    }

    @Test void outputOwnershipAndLargeScans() {
        int[] values = new int[100000]; Arrays.fill(values,7);
        assertEquals(0,LinearSearch.firstIndex(values,7));
        assertEquals(99999,LinearSearch.lastIndex(values,7));
        assertEquals(100000,LinearSearch.count(values,7));
        assertEquals(new LinearSearch.FirstMatch(-1,100000),LinearSearch.inspectFirst(values,6));
        for (var output : List.of(LinearSearch.allIndices(new int[]{1},1),LinearSearch.sortedTargetIndicesByCounting(new int[]{1},1),LinearSearch.sortedTargetIndicesBySorting(new int[]{1},1),LinearSearch.wordsContaining(new String[]{"a"},'a')))
            assertThrows(UnsupportedOperationException.class,()->output.add(9));
        var saved=LinearSearch.allIndices(new int[]{1,1},1);
        assertEquals(List.of(),LinearSearch.allIndices(new int[0],1));
        assertEquals(List.of(0,1),saved);
    }

    @Test void nullAndRecordShapeValidation() {
        assertThrows(NullPointerException.class,()->LinearSearch.firstIndex(null,0));
        assertThrows(NullPointerException.class,()->LinearSearch.lastIndex(null,0));
        assertThrows(NullPointerException.class,()->LinearSearch.count(null,0));
        for (BiFunction<int[],Integer,List<Integer>> method : List.<BiFunction<int[],Integer,List<Integer>>>of(LinearSearch::allIndices,LinearSearch::sortedTargetIndicesByCounting,LinearSearch::sortedTargetIndicesBySorting))
            assertThrows(NullPointerException.class,()->method.apply(null,0));
        assertThrows(NullPointerException.class,()->LinearSearch.wordsContaining(null,'a'));
        assertThrows(NullPointerException.class,()->LinearSearch.wordsContaining(new String[]{"a",null},'a'));
        assertThrows(IllegalArgumentException.class,()->new LinearSearch.FirstMatch(-2,0));
        assertThrows(IllegalArgumentException.class,()->new LinearSearch.FirstMatch(2,2));
        assertThrows(IllegalArgumentException.class,()->new LinearSearch.FirstMatch(-1,-1));
    }
}
