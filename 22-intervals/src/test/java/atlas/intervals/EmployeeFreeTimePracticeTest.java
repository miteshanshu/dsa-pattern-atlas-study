package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

/** Checks the two practice solutions the row carries. */
class EmployeeFreeTimePracticeTest {

    @Test
    void q23MergesThreeLists() {
        assertArrayEquals(new int[] {1, 1, 2, 3, 4, 4, 5, 6}, Q23.toArray(Q23.mergeKLists(
                new Q23.ListNode[] {Q23.of(1, 4, 5), Q23.of(1, 3, 4), Q23.of(2, 6)})));
    }

    @Test
    void q23HandlesNoListsAndEmptyLists() {
        assertNull(Q23.mergeKLists(new Q23.ListNode[] {}));
        assertArrayEquals(new int[] {}, Q23.toArray(Q23.mergeKLists(new Q23.ListNode[] {null, null})));
        assertArrayEquals(new int[] {1, 2}, Q23.toArray(Q23.mergeKLists(new Q23.ListNode[] {null, Q23.of(1, 2)})));
    }

    @Test
    void q23KeepsDuplicatesAcrossLists() {
        assertArrayEquals(new int[] {1, 1, 2}, Q23.toArray(Q23.mergeKLists(
                new Q23.ListNode[] {Q23.of(1), Q23.of(1), Q23.of(2)})));
    }

    @Test
    void q352JoinsNeighboursAsTheyArrive() {
        Q352 ranges = new Q352();
        ranges.addNum(1);
        assertArrayEquals(new int[][] {{1, 1}}, ranges.getIntervals());
        ranges.addNum(3);
        assertArrayEquals(new int[][] {{1, 1}, {3, 3}}, ranges.getIntervals());
        ranges.addNum(7);
        assertArrayEquals(new int[][] {{1, 1}, {3, 3}, {7, 7}}, ranges.getIntervals());
        ranges.addNum(2);
        assertArrayEquals(new int[][] {{1, 3}, {7, 7}}, ranges.getIntervals());
        ranges.addNum(6);
        assertArrayEquals(new int[][] {{1, 3}, {6, 7}}, ranges.getIntervals());
    }

    @Test
    void q352IgnoresRepeatsAndBridgesTwoRuns() {
        Q352 ranges = new Q352();
        ranges.addNum(1);
        ranges.addNum(2);
        ranges.addNum(2);
        ranges.addNum(4);
        ranges.addNum(3);
        assertArrayEquals(new int[][] {{1, 4}}, ranges.getIntervals());
    }
}
