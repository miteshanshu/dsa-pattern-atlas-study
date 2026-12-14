package atlas.hashing;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.Test;

class FrequencyCountingTest {
    @Test void exhaustiveSmallHistogramsMatchRepeatedScan() {
        for (int length = 0; length <= 8; length++) {
            int limit = 1 << (2 * length);
            for (int mask = 0; mask < limit; mask++) {
                int[] a = new int[length];
                List<Integer> list = new ArrayList<>();
                var dense = new FrequencyCounting.Dense(-2, 4);
                for (int i = 0; i < length; i++) {
                    a[i] = ((mask >>> (2 * i)) & 3) - 2;
                    list.add(a[i]);
                    dense.add(a[i]);
                }
                var expected = FrequencyCounting.repeatedScan(a);
                assertEquals(expected, FrequencyCounting.hashCounts(list));
                assertEquals(length, dense.total());
                assertEquals(expected.size(), dense.distinct());
                for (int key = -2; key <= 1; key++) {
                    assertEquals(expected.getOrDefault(key, 0L).longValue(), dense.count(key));
                }
            }
        }
    }
    @Test void dynamicHistoriesMatchIndependentOccurrenceList() {
        Random random = new Random(8303);
        var sparse = new FrequencyCounting.Sparse<Integer>();
        var dense = new FrequencyCounting.Dense(-8, 17);
        List<Integer> model = new ArrayList<>();
        for (int step = 0; step < 200_000; step++) {
            int key = random.nextInt(17) - 8;
            int copies = random.nextInt(3) + 1;
            long before = model.stream().filter(x -> x == key).count();
            if (random.nextInt(5) < 2) {
                assertEquals(before + copies, sparse.add(key, copies));
                assertEquals(before + copies, dense.add(key, copies));
                for (int j = 0; j < copies; j++) model.add(key);
            } else {
                boolean enough = before >= copies;
                assertEquals(enough, sparse.remove(key, copies));
                assertEquals(enough, dense.remove(key, copies));
                if (enough) for (int j = 0; j < copies; j++) model.remove(Integer.valueOf(key));
            }
            assertEquals(model.size(), sparse.total());
            assertEquals(model.size(), dense.total());
            assertEquals(sparse.count(key), dense.count(key));
            if (step % 997 == 0) {
                assertEquals(model.stream().distinct().count(), sparse.distinct());
                assertEquals(sparse.distinct(), dense.distinct());
                for (int k = -8; k <= 8; k++) {
                    int query = k;
                    assertEquals(model.stream().filter(x -> x == query).count(), sparse.count(k));
                }
            }
        }
    }
    @Test void fullLongCountsAndFailureDoNotChangeAnyState() {
        var sparse = new FrequencyCounting.Sparse<String>();
        sparse.add("large", Long.MAX_VALUE - 1);
        sparse.add("other");
        var frozen = sparse.snapshot();
        assertThrows(ArithmeticException.class, () -> sparse.add("new"));
        assertThrows(ArithmeticException.class, () -> sparse.add("large", 2));
        assertEquals(frozen, sparse.snapshot());
        assertTrue(sparse.remove("large", Long.MAX_VALUE - 1));
        assertEquals(1, sparse.total());
        assertEquals(1, sparse.distinct());
        var dense = new FrequencyCounting.Dense(-1, 2);
        dense.add(-1, Long.MAX_VALUE);
        var saved = dense.snapshot();
        assertThrows(ArithmeticException.class, () -> dense.add(0));
        assertThrows(ArithmeticException.class, () -> dense.add(-1));
        assertEquals(saved, dense.snapshot());
        assertTrue(dense.remove(-1, Long.MAX_VALUE));
        assertEquals(0, dense.total());
        assertEquals(0, dense.distinct());
        assertFalse(dense.remove(0, 1));
    }
    @Test void nullEqualityCollisionsAndSnapshots() {
        var sparse = new FrequencyCounting.Sparse<String>();
        sparse.add(null, 2);
        sparse.add("Aa");
        sparse.add("BB", 3);
        sparse.add(new String("Aa"));
        var saved = sparse.snapshot();
        assertEquals(2, sparse.count("Aa"));
        assertEquals(3, sparse.count("BB"));
        assertEquals(2, sparse.count(null));
        assertFalse(sparse.remove("BB", 4));
        sparse.remove(null, 2);
        assertEquals(0, sparse.count(null));
        assertEquals(2, sparse.distinct());
        assertEquals(2L, saved.get(null));
        assertThrows(UnsupportedOperationException.class, () -> saved.put("x", 1L));
        assertEquals(Map.of("Aa", 2L, "BB", 3L), sparse.snapshot());
        assertEquals(2L, FrequencyCounting.hashCounts(Arrays.asList(null, "x", null)).get(null));
        var dense = new FrequencyCounting.Dense(0, 2);
        dense.add(1);
        var list = dense.snapshot();
        dense.remove(1, 1);
        assertEquals(List.of(new FrequencyCounting.Entry(1, 1)), list);
        assertThrows(UnsupportedOperationException.class, () -> list.clear());
    }
    @Test void domainOffsetsValidationAndSignedExtremes() {
        assertThrows(IllegalArgumentException.class, () -> new FrequencyCounting.Dense(0, 0));
        assertThrows(IllegalArgumentException.class, () -> new FrequencyCounting.Dense(0, -1));
        assertThrows(IllegalArgumentException.class, () -> new FrequencyCounting.Dense(0, 1_000_001));
        assertThrows(IllegalArgumentException.class, () -> new FrequencyCounting.Dense(Integer.MAX_VALUE, 2));
        var low = new FrequencyCounting.Dense(Integer.MIN_VALUE, 2);
        var high = new FrequencyCounting.Dense(Integer.MAX_VALUE - 1, 2);
        low.add(Integer.MIN_VALUE);
        high.add(Integer.MAX_VALUE);
        assertEquals(Integer.MIN_VALUE, low.snapshot().get(0).key());
        assertEquals(Integer.MAX_VALUE, high.snapshot().get(0).key());
        assertThrows(IllegalArgumentException.class, () -> low.count(Integer.MAX_VALUE));
        assertThrows(IllegalArgumentException.class, () -> high.add(Integer.MIN_VALUE));
        assertThrows(IllegalArgumentException.class, () -> low.remove(0, 1));
        var sparse = new FrequencyCounting.Sparse<Integer>();
        for (long copies : new long[]{0, -1, Long.MIN_VALUE}) {
            assertThrows(IllegalArgumentException.class, () -> sparse.add(1, copies));
            assertThrows(IllegalArgumentException.class, () -> sparse.remove(1, copies));
            assertThrows(IllegalArgumentException.class, () -> low.add(Integer.MIN_VALUE, copies));
            assertThrows(IllegalArgumentException.class, () -> low.remove(Integer.MIN_VALUE, copies));
        }
        assertEquals(0, sparse.total());
        assertEquals(1, low.total());
        assertThrows(NullPointerException.class, () -> FrequencyCounting.repeatedScan(null));
        assertThrows(NullPointerException.class, () -> FrequencyCounting.hashCounts(null));
    }
}
