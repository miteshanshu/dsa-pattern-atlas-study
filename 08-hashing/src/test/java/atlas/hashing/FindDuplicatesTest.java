package atlas.hashing;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class FindDuplicatesTest {
    @Test void outputOrdersAreDifferent() {
        int[] a = {8, 3, 3, 8, 3, -1, -1};
        assertEquals(new FindDuplicates.Repeat(3, 1, 2), FindDuplicates.firstByMap(a).orElseThrow());
        assertEquals(List.of(3, 8, -1), FindDuplicates.distinctRepeatedBySets(a));
        assertEquals(List.of(new FindDuplicates.Count(8, 2), new FindDuplicates.Count(3, 3),
                new FindDuplicates.Count(-1, 2)), FindDuplicates.repeatedCounts(a));
    }
    @Test void emptySingletonAndExtremes() {
        for (int[] a : new int[][] {{}, {0}, {Integer.MIN_VALUE, Integer.MAX_VALUE}}) {
            assertFalse(FindDuplicates.anyBySet(a));
            assertTrue(FindDuplicates.firstByMap(a).isEmpty());
            assertEquals(List.of(), FindDuplicates.repeatedCounts(a));
        }
        int[] a = {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE};
        assertEquals(List.of(Integer.MIN_VALUE), FindDuplicates.distinctRepeatedByCounts(a));
        assertEquals(List.of(5), FindDuplicates.distinctRepeatedBySets(new int[] {5,5,5,5}));
    }
    @Test void nullAndDetachedImmutableResults() {
        assertThrows(NullPointerException.class, () -> FindDuplicates.anyBySet(null));
        assertThrows(NullPointerException.class, () -> FindDuplicates.firstByScan(null));
        assertThrows(NullPointerException.class, () -> FindDuplicates.firstByMap(null));
        assertThrows(NullPointerException.class, () -> FindDuplicates.distinctRepeatedBySets(null));
        assertThrows(NullPointerException.class, () -> FindDuplicates.distinctRepeatedByCounts(null));
        assertThrows(NullPointerException.class, () -> FindDuplicates.repeatedCounts(null));
        int[] a = {3,3};
        var answer = FindDuplicates.distinctRepeatedBySets(a); a[0] = 9;
        assertEquals(List.of(3), answer);
        assertThrows(UnsupportedOperationException.class, () -> answer.add(7));
        var counts = FindDuplicates.repeatedCounts(new int[]{2,2});
        assertThrows(UnsupportedOperationException.class, counts::clear);
    }
    @Test void independentEarlierPositionOracle() {
        Random random = new Random(804);
        for (int test = 0; test < 5000; test++) {
            int[] a = new int[random.nextInt(35)];
            for (int i=0;i<a.length;i++) a[i]=random.nextInt(19)-9;
            int[] before = a.clone();
            List<Integer> repeated = new ArrayList<>();
            List<FindDuplicates.Count> counts = new ArrayList<>();
            for (int i=0;i<a.length;i++) {
                int earlier = 0;
                for (int j=0;j<i;j++) if(a[j]==a[i]) earlier++;
                if (earlier == 1) repeated.add(a[i]);
                if (earlier == 0) {
                    int total=0;
                    for (int x:a) if(x==a[i]) total++;
                    if(total>1) counts.add(new FindDuplicates.Count(a[i],total));
                }
            }
            assertEquals(FindDuplicates.firstByScan(a),FindDuplicates.firstByMap(a));
            assertEquals(!repeated.isEmpty(),FindDuplicates.anyBySet(a));
            assertEquals(repeated,FindDuplicates.distinctRepeatedBySets(a));
            assertEquals(repeated,FindDuplicates.distinctRepeatedByCounts(a));
            assertEquals(counts,FindDuplicates.repeatedCounts(a));
            assertArrayEquals(before,a);
        }
    }
}
