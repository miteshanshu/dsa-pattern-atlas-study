package atlas.sllist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SinglyListTest {
    private static final int[] A = {3, 1, 4, 1, 5};
    private static final int[] B = {2, 7};

    @Test
    void theSizeWalkReadsEveryNodeOnce() {
        SinglyList list = new SinglyList();
        assertEquals(5, list.size(SinglyList.build(A)));
        assertEquals(5, list.steps());
        assertEquals(2, list.size(SinglyList.build(B)));
        assertEquals(2, list.steps());
    }

    @Test
    void theSumWalkReadsEveryNodeOnce() {
        SinglyList list = new SinglyList();
        assertEquals(14, list.sum(SinglyList.build(A)));
        assertEquals(5, list.steps());
        assertEquals(9, list.sum(SinglyList.build(B)));
        assertEquals(2, list.steps());
    }

    @Test
    void theHeadInsertWritesOneLink() {
        SinglyList list = new SinglyList();
        assertArrayEquals(new int[]{9, 3, 1, 4, 1, 5}, SinglyList.toArray(list.prepend(SinglyList.build(A), 9)));
        assertEquals(1, list.writes());
        assertEquals(0, list.steps());
    }

    @Test
    void theTailInsertWalksFirst() {
        SinglyList list = new SinglyList();
        assertArrayEquals(new int[]{3, 1, 4, 1, 5, 6}, SinglyList.toArray(list.append(SinglyList.build(A), 6)));
        assertEquals(5, list.steps());
        assertEquals(1, list.writes());
        assertArrayEquals(new int[]{6}, SinglyList.toArray(list.append(null, 6)));
        assertEquals(0, list.steps());
        assertEquals(0, list.writes());
    }

    @Test
    void theMiddleInsertSavesOneLinkAndWritesTwo() {
        SinglyList list = new SinglyList();
        ListNode head = SinglyList.build(A);
        list.insertAfter(head, 8);
        assertArrayEquals(new int[]{3, 8, 1, 4, 1, 5}, SinglyList.toArray(head));
        assertEquals(1, list.saves());
        assertEquals(2, list.writes());
        assertEquals(0, list.steps());
        assertNull(list.insertAfter(null, 8));
        assertEquals(0, list.saves());
        assertEquals(0, list.writes());
    }

    @Test
    void theRemoveWalksAndWritesOncePerRemovedNode() {
        SinglyList list = new SinglyList();
        assertArrayEquals(new int[]{3, 4, 5}, SinglyList.toArray(list.removeValue(SinglyList.build(A), 1)));
        assertEquals(4, list.steps());
        assertEquals(2, list.writes());
        assertArrayEquals(new int[]{2, 7}, SinglyList.toArray(list.removeValue(SinglyList.build(B), 1)));
        assertEquals(1, list.steps());
        assertEquals(0, list.writes());
    }

    @Test
    void theReverseSavesAndWritesOncePerNode() {
        SinglyList list = new SinglyList();
        assertArrayEquals(new int[]{5, 1, 4, 1, 3}, SinglyList.toArray(list.reverse(SinglyList.build(A))));
        assertEquals(5, list.steps());
        assertEquals(5, list.saves());
        assertEquals(5, list.writes());
        ListNode twice = list.reverse(list.reverse(SinglyList.build(A)));
        assertArrayEquals(A, SinglyList.toArray(twice));
    }

    @Test
    void theEmptyListCostsNothing() {
        SinglyList list = new SinglyList();
        assertEquals(0, list.size(null));
        assertEquals(0, list.steps());
        assertEquals(0, list.sum(null));
        assertArrayEquals(new int[0], SinglyList.toArray(list.reverse(null)));
        assertEquals(0, list.writes());
        assertEquals(0, list.saves());
    }

    @Test
    void everyCallAgreesWithTheArrayOracle() {
        Random random = new Random(4102);
        for (int round = 0; round < 200; round++) {
            int n = random.nextInt(9);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                values[i] = 1 + random.nextInt(9);
            }
            int[] copy = values.clone();
            SinglyList list = new SinglyList();
            assertEquals(n, list.size(SinglyList.build(values)));
            assertEquals(ListOracle.sum(values), list.sum(SinglyList.build(values)));
            assertArrayEquals(ListOracle.prepend(values, 9), SinglyList.toArray(list.prepend(SinglyList.build(values), 9)));
            assertArrayEquals(ListOracle.append(values, 6), SinglyList.toArray(list.append(SinglyList.build(values), 6)));
            assertArrayEquals(ListOracle.removeValue(values, 1), SinglyList.toArray(list.removeValue(SinglyList.build(values), 1)));
            assertArrayEquals(ListOracle.reverse(values), SinglyList.toArray(list.reverse(SinglyList.build(values))));
            if (n > 0) {
                ListNode head = SinglyList.build(values);
                list.insertAfter(head, 8);
                assertArrayEquals(ListOracle.insertAfter(values, 0, 8), SinglyList.toArray(head));
            }
            assertArrayEquals(copy, values);
        }
    }
}
