package atlas.kgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class KGroupTest {
    private static final int[] EIGHT = {1, 2, 3, 4, 5, 6, 7, 8};

    @Test
    @DisplayName("the reversal route reverses two groups of three and leaves the tail")
    void reversalOrder() {
        assertEquals("[3, 2, 1, 6, 5, 4, 7, 8]", KNodeList.text(new KGroupReverser().byReversal(KNodeList.of(EIGHT), 3)));
    }

    @Test
    @DisplayName("the reversal route costs fifteen moves, eight writes and two groups")
    void reversalCost() {
        KGroupReverser reverser = new KGroupReverser();
        reverser.byReversal(KNodeList.of(EIGHT), 3);
        assertEquals(15, reverser.moves());
        assertEquals(8, reverser.writes());
        assertEquals(2, reverser.groups());
    }

    @Test
    @DisplayName("the stack route answers the same order in eight moves, seven writes and two groups")
    void stackRoute() {
        KGroupReverser reverser = new KGroupReverser();
        assertEquals("[3, 2, 1, 6, 5, 4, 7, 8]", KNodeList.text(reverser.byStack(KNodeList.of(EIGHT), 3)));
        assertEquals(8, reverser.moves());
        assertEquals(7, reverser.writes());
        assertEquals(2, reverser.groups());
    }

    @Test
    @DisplayName("the recursion route answers the same order in fourteen moves and eight writes")
    void recursionRoute() {
        KGroupReverser reverser = new KGroupReverser();
        assertEquals("[3, 2, 1, 6, 5, 4, 7, 8]", KNodeList.text(reverser.byRecursion(KNodeList.of(EIGHT), 3)));
        assertEquals(14, reverser.moves());
        assertEquals(8, reverser.writes());
    }

    @Test
    @DisplayName("groups of two cost seventeen moves and twelve writes")
    void groupsOfTwo() {
        KGroupReverser reverser = new KGroupReverser();
        assertEquals("[2, 1, 4, 3, 6, 5, 8, 7]", KNodeList.text(reverser.byReversal(KNodeList.of(EIGHT), 2)));
        assertEquals(17, reverser.moves());
        assertEquals(12, reverser.writes());
        assertEquals(4, reverser.groups());
    }

    @Test
    @DisplayName("a group as long as the chain reverses all of it")
    void oneGroup() {
        KGroupReverser reverser = new KGroupReverser();
        assertEquals("[8, 7, 6, 5, 4, 3, 2, 1]", KNodeList.text(reverser.byReversal(KNodeList.of(EIGHT), 8)));
        assertEquals(1, reverser.groups());
    }

    @Test
    @DisplayName("a tail shorter than k is left in its own order")
    void shortTail() {
        KGroupReverser reverser = new KGroupReverser();
        assertEquals("[3, 2, 1, 4, 5]", KNodeList.text(reverser.byReversal(KNodeList.of(1, 2, 3, 4, 5), 3)));
        assertEquals(1, reverser.groups());
    }

    @Test
    @DisplayName("k of one changes nothing and writes nothing")
    void kOfOne() {
        KGroupReverser reverser = new KGroupReverser();
        assertEquals("[1, 2, 3, 4, 5, 6, 7, 8]", KNodeList.text(reverser.byReversal(KNodeList.of(EIGHT), 1)));
        assertEquals(0, reverser.moves());
        assertEquals(0, reverser.writes());
        assertEquals(0, reverser.groups());
    }

    @Test
    @DisplayName("a single node shorter than k is checked once and left alone")
    void singleNode() {
        KGroupReverser reverser = new KGroupReverser();
        assertEquals("[9]", KNodeList.text(reverser.byReversal(KNodeList.of(9), 3)));
        assertEquals(2, reverser.moves());
        assertEquals(0, reverser.writes());
    }

    @Test
    @DisplayName("all three routes agree with the value reference on two hundred random chains")
    void agreement() {
        Random random = new Random(1419);
        for (int round = 0; round < 200; round++) {
            int length = random.nextInt(13);
            int k = 1 + random.nextInt(5);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = random.nextInt(9);
            }
            int[] want = KGroupOracle.reversed(values, k);
            assertTrue(KGroupOracle.same(want, KNodeList.values(new KGroupReverser().byReversal(KNodeList.of(values), k))));
            assertTrue(KGroupOracle.same(want, KNodeList.values(new KGroupReverser().byStack(KNodeList.of(values), k))));
            assertTrue(KGroupOracle.same(want, KNodeList.values(new KGroupReverser().byRecursion(KNodeList.of(values), k))));
            assertEquals(length, KNodeList.size(new KGroupReverser().byReversal(KNodeList.of(values), k)));
        }
    }
}
