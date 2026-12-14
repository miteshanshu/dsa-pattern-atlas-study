package atlas.revlist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ReverseListTest {

    private static ReverseList five() {
        return ReverseList.of(3, 1, 4, 1, 5);
    }

    @Test
    void buildsFiveNodesInOrder() {
        ReverseList list = five();
        assertEquals(5, list.size());
        assertArrayEquals(new int[] {3, 1, 4, 1, 5}, list.toArray());
    }

    @Test
    void reverseOfFiveNodes() {
        ReverseList list = five();
        assertArrayEquals(new int[] {5, 1, 4, 1, 3}, RevNodeArray.toArray(list.reverse()));
        assertEquals(5, list.size());
    }

    @Test
    void reverseCostsOneStepAndOneWritePerNode() {
        ReverseList list = five();
        list.resetCounters();
        list.reverse();
        assertEquals(5, list.steps());
        assertEquals(5, list.writes());
    }

    @Test
    void reverseOfSingleNodeChangesNothing() {
        ReverseList list = ReverseList.of(7);
        list.resetCounters();
        assertArrayEquals(new int[] {7}, RevNodeArray.toArray(list.reverse()));
        assertEquals(1, list.steps());
        assertEquals(1, list.writes());
        assertNull(list.head().next);
    }

    @Test
    void reverseOfEmptyListVisitsNoNode() {
        ReverseList list = new ReverseList();
        list.resetCounters();
        assertNull(list.reverse());
        assertEquals(0, list.steps());
        assertEquals(0, list.writes());
    }

    @Test
    void reverseTwiceRestoresTheChain() {
        ReverseList list = five();
        list.reverse();
        assertArrayEquals(new int[] {3, 1, 4, 1, 5}, RevNodeArray.toArray(list.reverse()));
    }

    @Test
    void reverseFromTheMiddleSegment() {
        ReverseList list = five();
        list.resetCounters();
        assertArrayEquals(new int[] {3, 5, 1, 4, 1}, RevNodeArray.toArray(list.reverseFrom(2, 5)));
        assertEquals(5, list.steps());
        assertEquals(6, list.writes());
    }

    @Test
    void reverseFromTheWholeChain() {
        ReverseList list = five();
        list.resetCounters();
        assertArrayEquals(new int[] {5, 1, 4, 1, 3}, RevNodeArray.toArray(list.reverseFrom(1, 5)));
        assertEquals(5, list.steps());
        assertEquals(6, list.writes());
    }

    @Test
    void reverseFromASinglePositionChangesNoValue() {
        ReverseList list = five();
        list.resetCounters();
        assertArrayEquals(new int[] {3, 1, 4, 1, 5}, RevNodeArray.toArray(list.reverseFrom(3, 3)));
        assertEquals(3, list.steps());
        assertEquals(3, list.writes());
    }

    @Test
    void reverseFromRefusesBadRanges() {
        assertThrows(IllegalArgumentException.class, () -> five().reverseFrom(0, 3));
        assertThrows(IllegalArgumentException.class, () -> five().reverseFrom(2, 6));
        assertThrows(IllegalArgumentException.class, () -> five().reverseFrom(4, 2));
    }

    @Test
    void reverseInGroupsOfTwo() {
        ReverseList list = five();
        list.resetCounters();
        assertArrayEquals(new int[] {1, 3, 1, 4, 5}, RevNodeArray.toArray(list.reverseInGroups(2)));
        assertEquals(9, list.steps());
        assertEquals(7, list.writes());
    }

    @Test
    void reverseInGroupsKeepsTheShortLeftoverInOrder() {
        ReverseList list = ReverseList.of(1, 2, 3, 4, 5, 6, 7);
        assertArrayEquals(new int[] {2, 1, 4, 3, 6, 5, 7}, RevNodeArray.toArray(list.reverseInGroups(2)));
    }

    @Test
    void reverseInGroupsOfOneRewiresNothingUseful() {
        ReverseList list = five();
        list.resetCounters();
        assertArrayEquals(new int[] {3, 1, 4, 1, 5}, RevNodeArray.toArray(list.reverseInGroups(1)));
        assertEquals(10, list.steps());
        assertEquals(14, list.writes());
    }

    @Test
    void reverseInGroupsRefusesZero() {
        assertThrows(IllegalArgumentException.class, () -> five().reverseInGroups(0));
    }

    @Test
    void reverseByValuesMatchesTheRewireWithoutWritingAnyLink() {
        ReverseList list = five();
        list.resetCounters();
        assertArrayEquals(new int[] {5, 1, 4, 1, 3}, RevNodeArray.toArray(list.reverseByValues()));
        assertEquals(0, list.writes());
        assertEquals(4, list.valueWrites());
        assertEquals(5, list.size());
    }

    @Test
    void everyFormAgreesWithAnArrayOnRandomChains() {
        Random random = new Random(1407);
        for (int round = 0; round < 300; round++) {
            int length = random.nextInt(9);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) values[i] = random.nextInt(20);
            assertArrayEquals(ReverseOracle.reversed(values), RevNodeArray.toArray(ReverseList.of(values).reverse()));
            int k = 1 + random.nextInt(4);
            assertArrayEquals(ReverseOracle.reversedInGroups(values, k), RevNodeArray.toArray(ReverseList.of(values).reverseInGroups(k)));
            if (length > 0) {
                int left = 1 + random.nextInt(length);
                int right = left + random.nextInt(length - left + 1);
                assertArrayEquals(ReverseOracle.reversedFrom(values, left, right), RevNodeArray.toArray(ReverseList.of(values).reverseFrom(left, right)));
            }
            assertArrayEquals(ReverseOracle.reversed(values), RevNodeArray.toArray(ReverseList.of(values).reverseByValues()));
        }
    }

    @Test
    void reversedChainsEndOnNothing() {
        ReverseList list = five();
        RevNode head = list.reverse();
        RevNode node = head;
        int count = 0;
        while (node.next != null) {
            node = node.next;
            count++;
        }
        assertEquals(4, count);
        assertEquals(Arrays.toString(new int[] {3}), Arrays.toString(new int[] {node.value}));
    }
}
