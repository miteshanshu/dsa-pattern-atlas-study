package atlas.atcount;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class CountTest {

    static CountNode six() {
        return CountTree.fromSlots(new Integer[] {1, 2, 3, 4, 5, 6});
    }

    @Test
    void theSixNodeTreeIsCounted() {
        CountTree counter = new CountTree();
        assertEquals(6, counter.countComplete(six()));
        assertEquals(3, counter.visits());
        assertEquals(3, counter.perfects());
        assertEquals(6, counter.countAll(six()));
    }

    @Test
    void aPerfectTreeIsCountedWithFewVisits() {
        CountTree counter = new CountTree();
        assertEquals(7, counter.countComplete(CountTree.complete(7)));
        assertEquals(3, counter.visits());
        assertEquals(3, counter.perfects());
    }

    @Test
    void theEmptyTreeIsZero() {
        CountTree counter = new CountTree();
        assertEquals(0, counter.countComplete(null));
        assertEquals(0, counter.visits());
    }

    @Test
    void aSingleNodeIsOne() {
        CountTree counter = new CountTree();
        assertEquals(1, counter.countComplete(new CountNode(1)));
        assertEquals(1, counter.visits());
        assertEquals(1, counter.perfects());
    }

    @Test
    void theTwelveNodeTreeIsCounted() {
        CountTree counter = new CountTree();
        assertEquals(12, counter.countComplete(CountTree.complete(12)));
        assertEquals(4, counter.visits());
        assertEquals(4, counter.perfects());
        assertEquals(12, counter.countAll(CountTree.complete(12)));
    }

    @Test
    void theCompleteVerdictTellsAGapFromAFullRow() {
        CountTree counter = new CountTree();
        assertTrue(counter.isComplete(six()));
        assertTrue(counter.isComplete(CountTree.complete(1)));
        assertFalse(counter.isComplete(CountTree.fromSlots(new Integer[] {1, 2, 3, null, null, 4})));
        assertFalse(counter.isComplete(CountTree.fromSlots(new Integer[] {1, null, 2})));
    }

    @Test
    void theCountersResetBetweenCounts() {
        CountTree counter = new CountTree();
        counter.countComplete(CountTree.complete(12));
        counter.countComplete(new CountNode(1));
        assertEquals(1, counter.visits());
        assertEquals(1, counter.perfects());
    }

    @Test
    void theCountMatchesAPlainWalkOnRandomCompleteTrees() {
        Random random = new Random(1826);
        for (int round = 0; round < 150; round++) {
            int size = 1 + random.nextInt(60);
            CountTree counter = new CountTree();
            CountNode tree = CountTree.complete(size);
            assertEquals(size, counter.countComplete(tree));
            assertEquals(size, counter.countAll(tree));
            assertTrue(counter.isComplete(tree));
        }
    }

    @Test
    void theHeightFollowsTheLeftSpine() {
        CountTree counter = new CountTree();
        assertEquals(0, counter.height(null));
        assertEquals(1, counter.height(new CountNode(1)));
        assertEquals(4, counter.height(CountTree.complete(15)));
        assertEquals(5, counter.height(CountTree.complete(16)));
    }
}
