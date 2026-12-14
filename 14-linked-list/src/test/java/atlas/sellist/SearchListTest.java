package atlas.sellist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SearchListTest {

    private static SearchList five() {
        return SearchList.of(3, 1, 4, 1, 5);
    }

    @Test
    void buildsFiveNodesInOrder() {
        SearchList list = five();
        assertEquals(5, list.size());
        assertArrayEquals(new int[] {3, 1, 4, 1, 5}, list.toArray());
        assertEquals(5, list.tail().value);
        assertNull(list.tail().next);
    }

    @Test
    void indexOfReturnsTheFirstMatch() {
        SearchList list = five();
        list.resetCounters();
        assertEquals(1, list.indexOf(1));
        assertEquals(2, list.steps());
        assertEquals(2, list.compares());
    }

    @Test
    void indexOfStopsOnTheMatch() {
        SearchList list = five();
        list.resetCounters();
        assertEquals(2, list.indexOf(4));
        assertEquals(3, list.steps());
        assertEquals(3, list.compares());
    }

    @Test
    void indexOfMissingValueWalksEveryNode() {
        SearchList list = five();
        list.resetCounters();
        assertEquals(-1, list.indexOf(9));
        assertEquals(5, list.steps());
        assertEquals(5, list.compares());
    }

    @Test
    void containsAnswersThroughTheSameWalk() {
        SearchList list = five();
        list.resetCounters();
        assertTrue(list.contains(1));
        assertEquals(2, list.steps());
        list.resetCounters();
        assertFalse(list.contains(9));
        assertEquals(5, list.steps());
    }

    @Test
    void countAndLastIndexOfWalkTheWholeList() {
        SearchList list = five();
        list.resetCounters();
        assertEquals(2, list.count(1));
        assertEquals(5, list.steps());
        assertEquals(5, list.compares());
        list.resetCounters();
        assertEquals(3, list.lastIndexOf(1));
        assertEquals(5, list.steps());
        assertEquals(5, list.compares());
    }

    @Test
    void indexOfFromCountsSkippedNodesAsSteps() {
        SearchList list = five();
        list.resetCounters();
        assertEquals(3, list.indexOfFrom(2, 1));
        assertEquals(4, list.steps());
        assertEquals(2, list.compares());
    }

    @Test
    void indexOfFromRefusesAStartOutsideTheList() {
        SearchList list = five();
        list.resetCounters();
        assertThrows(IllegalArgumentException.class, () -> list.indexOfFrom(-1, 1));
        assertThrows(IllegalArgumentException.class, () -> list.indexOfFrom(6, 1));
        assertEquals(0, list.steps());
        assertEquals(0, list.compares());
    }

    @Test
    void sortedSearchStopsWhenTheValuesPassTheTarget() {
        SearchList sorted = SearchList.of(1, 2, 4, 7, 9);
        sorted.resetCounters();
        assertEquals(-1, sorted.indexOfSorted(5));
        assertEquals(4, sorted.steps());
        assertEquals(4, sorted.compares());
        sorted.resetCounters();
        assertEquals(3, sorted.indexOfSorted(7));
        assertEquals(4, sorted.steps());
        sorted.resetCounters();
        assertEquals(4, sorted.indexOfSorted(9));
        assertEquals(5, sorted.steps());
    }

    @Test
    void minimumAndMaximumUseOneWalkEach() {
        SearchList list = five();
        list.resetCounters();
        assertEquals(1, list.minIndex());
        assertEquals(5, list.steps());
        assertEquals(4, list.compares());
        list.resetCounters();
        assertEquals(4, list.maxIndex());
        assertEquals(5, list.steps());
        assertEquals(4, list.compares());
    }

    @Test
    void theSentinelCostsOneMoreVisitOnlyWhenNothingMatches() {
        SearchList list = five();
        list.resetCounters();
        assertEquals(2, list.indexOfWithSentinel(4));
        assertEquals(3, list.steps());
        assertEquals(3, list.compares());
        list.resetCounters();
        assertEquals(-1, list.indexOfWithSentinel(9));
        assertEquals(6, list.steps());
        assertEquals(6, list.compares());
    }

    @Test
    void theSentinelLeavesTheListAsItWas() {
        SearchList list = five();
        list.indexOfWithSentinel(9);
        assertArrayEquals(new int[] {3, 1, 4, 1, 5}, list.toArray());
        assertEquals(5, list.size());
        assertEquals(5, list.tail().value);
        assertNull(list.tail().next);
        assertNull(list.head().next.next.next.next.next);
    }

    @Test
    void theEmptyListAnswersWithoutAWalk() {
        SearchList empty = new SearchList();
        empty.resetCounters();
        assertEquals(-1, empty.indexOf(1));
        assertEquals(0, empty.steps());
        assertEquals(0, empty.compares());
        empty.resetCounters();
        assertEquals(-1, empty.minIndex());
        assertEquals(0, empty.steps());
        empty.resetCounters();
        assertEquals(-1, empty.indexOfWithSentinel(1));
        assertEquals(1, empty.steps());
    }

    @Test
    void everyCallAgreesWithAnArrayReference() {
        Random random = new Random(1406);
        for (int family = 0; family < 5; family++) {
            SearchList list = new SearchList();
            SearchOracle oracle = new SearchOracle();
            for (int step = 0; step < 200; step++) {
                int value = random.nextInt(20);
                if (random.nextInt(3) > 0) {
                    list.addLast(value);
                    oracle.addLast(value);
                } else {
                    int pick = random.nextInt(6);
                    if (pick == 0) assertEquals(oracle.indexOf(value), list.indexOf(value));
                    if (pick == 1) assertEquals(oracle.count(value), list.count(value));
                    if (pick == 2) assertEquals(oracle.lastIndexOf(value), list.lastIndexOf(value));
                    if (pick == 3) {
                        int start = list.size() == 0 ? 0 : random.nextInt(list.size() + 1);
                        assertEquals(oracle.indexOfFrom(start, value), list.indexOfFrom(start, value));
                    }
                    if (pick == 4) {
                        assertEquals(oracle.minIndex(), list.minIndex());
                        assertEquals(oracle.maxIndex(), list.maxIndex());
                    }
                    if (pick == 5) assertEquals(oracle.indexOf(value), list.indexOfWithSentinel(value));
                }
                assertArrayEquals(oracle.toArray(), list.toArray());
                if (list.size() > 0) assertNull(list.tail().next);
            }
        }
    }

    @Test
    void aWalkNeverVisitsMoreNodesThanTheListHolds() {
        Random random = new Random(99);
        for (int round = 0; round < 100; round++) {
            int[] values = new int[random.nextInt(8)];
            for (int i = 0; i < values.length; i++) values[i] = random.nextInt(10);
            SearchList list = SearchList.of(values);
            int target = random.nextInt(10);
            list.resetCounters();
            list.indexOf(target);
            assertTrue(list.steps() <= values.length, Arrays.toString(values));
            list.resetCounters();
            list.count(target);
            assertEquals(values.length, list.steps());
        }
    }
}
