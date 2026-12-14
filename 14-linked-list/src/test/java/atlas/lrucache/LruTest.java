package atlas.lrucache;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LruTest {
    @Test
    void theLessonAnswersAreOneThenMissesThenThreeAndFour() {
        int[] answers = new LruCache(2).answersOf(LruDemo.lesson());
        assertArrayEquals(new int[] {1, -1, -1, 3, 4}, answers);
        assertArrayEquals(LruOracle.answers(2, LruDemo.lesson()), answers);
    }

    @Test
    void theLessonLeavesFourThenThreeAsTheOrder() {
        LruCache cache = new LruCache(2);
        cache.run(LruDemo.lesson());
        assertEquals(Arrays.asList(4, 3), cache.keys());
        assertEquals(LruOracle.keys(2, LruDemo.lesson()), cache.keys());
        assertTrue(cache.isSane());
    }

    @Test
    void allThreeRoutesAgreeWithTheOracleOnTheLesson() {
        LruRoutes routes = new LruRoutes();
        int[] expected = LruOracle.answers(2, LruDemo.lesson());
        assertArrayEquals(expected, routes.twoWay(2, LruDemo.lesson()));
        assertArrayEquals(expected, routes.scanArray(2, LruDemo.lesson()));
        assertArrayEquals(expected, routes.oneWay(2, LruDemo.lesson()));
    }

    @Test
    void twoWayMakesOneHashLookupPerOperationAndNoComparisons() {
        LruRoutes routes = new LruRoutes();
        routes.twoWay(2, LruDemo.lesson());
        assertEquals(15, routes.hashLookups());
        assertEquals(38, routes.pointerWrites());
        assertEquals(0, routes.comparisons());
        assertEquals(0, routes.remembered());
    }

    @Test
    void onlyTheScanningRoutesCompareMoreAsTheCapacityGrows() {
        int[][] script = LruDemo.scaling(200);
        LruRoutes routes = new LruRoutes();
        routes.twoWay(4, script);
        int small = routes.comparisons();
        routes.twoWay(16, script);
        int large = routes.comparisons();
        assertEquals(0, small);
        assertEquals(0, large);
        routes.scanArray(4, script);
        int smallArray = routes.comparisons();
        routes.scanArray(16, script);
        int largeArray = routes.comparisons();
        assertTrue(largeArray > smallArray, "the array route has to scan further when it holds more");
        routes.oneWay(4, script);
        int smallOne = routes.comparisons();
        routes.oneWay(16, script);
        int largeOne = routes.comparisons();
        assertTrue(largeOne > smallOne, "the one way route has to walk further when it holds more");
    }

    @Test
    void writingAnExistingKeyDoesNotEvictAnything() {
        LruCache cache = new LruCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        cache.put(1, 10);
        assertEquals(2, cache.size());
        assertEquals(10, cache.get(1));
        assertEquals(2, cache.get(2));
        assertEquals(Arrays.asList(2, 1), cache.keys());
    }

    @Test
    void aReadRefreshesTheEntrySoTheOtherOneIsEvictedFirst() {
        LruCache cache = new LruCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        assertEquals(1, cache.get(1));
        cache.put(3, 3);
        assertTrue(cache.contains(1));
        assertFalse(cache.contains(2));
        assertEquals(-1, cache.get(2));
    }

    @Test
    void aReadOfAMissingKeyLeavesTheOrderAlone() {
        LruCache cache = new LruCache(3);
        cache.put(1, 1);
        cache.put(2, 2);
        cache.put(3, 3);
        assertEquals(-1, cache.get(9));
        assertEquals(Arrays.asList(3, 2, 1), cache.keys());
    }

    @Test
    void theEvictedEntryIsTheLeastRecentOneNotTheSmallestKey() {
        LruCache cache = new LruCache(2);
        cache.put(9, 90);
        cache.put(1, 10);
        assertEquals(90, cache.get(9));
        cache.put(5, 50);
        assertFalse(cache.contains(1));
        assertEquals(90, cache.get(9));
        assertEquals(50, cache.get(5));
    }

    @Test
    void aCapacityOfOneKeepsOnlyTheNewestEntry() {
        LruCache cache = new LruCache(1);
        cache.put(5, 50);
        cache.put(6, 60);
        assertEquals(-1, cache.get(5));
        assertEquals(60, cache.get(6));
        assertEquals(List.of(6), cache.keys());
        assertTrue(cache.isSane());
    }

    @Test
    void aCapacityBelowOneIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> new LruCache(0));
    }

    @Test
    void twoHundredRandomScriptsAgreeWithTheOracleOnEveryRoute() {
        Random random = new Random(1427);
        for (int round = 0; round < 200; round++) {
            int capacity = 1 + random.nextInt(4);
            int[][] ops = randomScript(random, capacity);
            int[] expected = LruOracle.answers(capacity, ops);
            LruRoutes routes = new LruRoutes();
            assertArrayEquals(expected, routes.twoWay(capacity, ops), "two way round " + round);
            assertArrayEquals(expected, routes.scanArray(capacity, ops), "array round " + round);
            assertArrayEquals(expected, routes.oneWay(capacity, ops), "one way round " + round);
            LruCache cache = new LruCache(capacity);
            cache.run(ops);
            assertEquals(LruOracle.keys(capacity, ops), cache.keys(), "keys round " + round);
            assertTrue(cache.isSane(), "map and list disagree round " + round);
            assertTrue(cache.size() <= capacity, "over capacity round " + round);
        }
    }

    @Test
    void theRecencyListKeepsBothDirectionsConsistent() {
        RecencyList order = new RecencyList();
        CacheNode one = new CacheNode(1, 1);
        CacheNode two = new CacheNode(2, 2);
        CacheNode three = new CacheNode(3, 3);
        order.addFirst(one);
        order.addFirst(two);
        order.addFirst(three);
        assertEquals(List.of(3, 2, 1), order.keys());
        order.moveToFront(one);
        assertEquals(List.of(1, 3, 2), order.keys());
        order.unlink(three);
        assertEquals(List.of(1, 2), order.keys());
        assertEquals(2, order.size());
        assertTrue(order.isSane());
        assertEquals(2, order.removeLast().key);
        assertTrue(order.isSane());
        assertEquals(1, order.size());
        assertEquals(1, order.removeLast().key);
        assertTrue(order.isEmpty());
        assertTrue(order.isSane());
    }

    static int[][] randomScript(Random random, int capacity) {
        int length = 5 + random.nextInt(20);
        int[][] ops = new int[length][];
        for (int i = 0; i < length; i++) {
            if (random.nextBoolean()) {
                ops[i] = new int[] {1, random.nextInt(5), random.nextInt(10)};
            } else {
                ops[i] = new int[] {0, random.nextInt(5)};
            }
        }
        return ops;
    }
}
