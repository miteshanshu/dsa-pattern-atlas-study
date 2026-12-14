package atlas.dlist;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DoublyPracticeTest {

    @Test
    void lruMatchesOfficialExample() {
        assertEquals("1 -1 -1 3 4", LruCache146.demo());
    }

    @Test
    void lruRefreshesOrderOnGet() {
        LruCache146 cache = new LruCache146(2);
        cache.put(1, 10);
        cache.put(2, 20);
        assertEquals(10, cache.get(1));
        cache.put(3, 30);
        assertEquals(-1, cache.get(2));
        assertEquals(10, cache.get(1));
        assertEquals(30, cache.get(3));
    }

    @Test
    void lruUpdatesExistingKeyWithoutGrowing() {
        LruCache146 cache = new LruCache146(1);
        cache.put(1, 10);
        cache.put(1, 11);
        assertEquals(11, cache.get(1));
        cache.put(2, 20);
        assertEquals(-1, cache.get(1));
        assertEquals(20, cache.get(2));
    }

    @Test
    void browserMatchesOfficialExample() {
        assertEquals("facebook.com google.com facebook.com linkedin.com google.com leetcode.com",
                BrowserHistory1472.demo());
    }

    @Test
    void browserVisitClearsForwardHistory() {
        BrowserHistory1472 history = new BrowserHistory1472("a.com");
        history.visit("b.com");
        history.visit("c.com");
        assertEquals("b.com", history.back(1));
        history.visit("d.com");
        assertEquals("d.com", history.forward(5));
        assertEquals("a.com", history.back(9));
    }

    @Test
    void lfuMatchesOfficialExample() {
        assertEquals("1 -1 3 -1 3 4", LfuCache460.demo());
    }

    @Test
    void lfuBreaksTiesByLeastRecent() {
        LfuCache460 cache = new LfuCache460(2);
        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(3, 30);
        assertEquals(-1, cache.get(1));
        assertEquals(20, cache.get(2));
        assertEquals(30, cache.get(3));
    }

    @Test
    void lfuWithZeroCapacityKeepsNothing() {
        LfuCache460 cache = new LfuCache460(0);
        cache.put(1, 10);
        assertEquals(-1, cache.get(1));
    }
}
