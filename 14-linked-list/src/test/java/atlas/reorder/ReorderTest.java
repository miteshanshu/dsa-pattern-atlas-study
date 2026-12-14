package atlas.reorder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ReorderTest {
    private static final int[] ODD = {1, 2, 3, 4, 5};
    private static final int[] EVEN = {1, 2, 3, 4};

    @Test
    @DisplayName("the split route answers the odd chain in the reordered order")
    void splitOrder() {
        assertEquals("[1, 5, 2, 4, 3]", RNodeList.text(new Reorderer().bySplitting(RNodeList.of(ODD))));
    }

    @Test
    @DisplayName("the split route costs ten moves and seven writes on the odd chain")
    void splitCost() {
        Reorderer reorderer = new Reorderer();
        reorderer.bySplitting(RNodeList.of(ODD));
        assertEquals(10, reorderer.moves());
        assertEquals(7, reorderer.writes());
    }

    @Test
    @DisplayName("the array route answers the same order in ten moves and five writes")
    void arrayRoute() {
        Reorderer reorderer = new Reorderer();
        assertEquals("[1, 5, 2, 4, 3]", RNodeList.text(reorderer.byArray(RNodeList.of(ODD))));
        assertEquals(10, reorderer.moves());
        assertEquals(5, reorderer.writes());
    }

    @Test
    @DisplayName("the stack route answers the same order in twelve moves and five writes")
    void stackRoute() {
        Reorderer reorderer = new Reorderer();
        assertEquals("[1, 5, 2, 4, 3]", RNodeList.text(reorderer.byStack(RNodeList.of(ODD))));
        assertEquals(12, reorderer.moves());
        assertEquals(5, reorderer.writes());
    }

    @Test
    @DisplayName("the even chain costs eight moves and seven writes by splitting")
    void evenSplit() {
        Reorderer reorderer = new Reorderer();
        assertEquals("[1, 4, 2, 3]", RNodeList.text(reorderer.bySplitting(RNodeList.of(EVEN))));
        assertEquals(8, reorderer.moves());
        assertEquals(7, reorderer.writes());
    }

    @Test
    @DisplayName("the even chain costs ten moves and five writes by stack")
    void evenStack() {
        Reorderer reorderer = new Reorderer();
        assertEquals("[1, 4, 2, 3]", RNodeList.text(reorderer.byStack(RNodeList.of(EVEN))));
        assertEquals(10, reorderer.moves());
        assertEquals(5, reorderer.writes());
    }

    @Test
    @DisplayName("a single node and an empty chain are handed back untouched")
    void shortChains() {
        Reorderer single = new Reorderer();
        assertEquals("[7]", RNodeList.text(single.bySplitting(RNodeList.of(7))));
        assertEquals(0, single.moves());
        assertEquals(0, single.writes());
        Reorderer empty = new Reorderer();
        assertEquals("[]", RNodeList.text(empty.bySplitting(null)));
        assertEquals(0, empty.writes());
    }

    @Test
    @DisplayName("two nodes cost three moves and four writes")
    void twoNodes() {
        Reorderer reorderer = new Reorderer();
        assertEquals("[1, 2]", RNodeList.text(reorderer.bySplitting(RNodeList.of(1, 2))));
        assertEquals(3, reorderer.moves());
        assertEquals(4, reorderer.writes());
    }

    @Test
    @DisplayName("all three routes agree with the value reference on two hundred random chains")
    void agreement() {
        Random random = new Random(1418);
        for (int round = 0; round < 200; round++) {
            int length = random.nextInt(12);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = random.nextInt(9);
            }
            int[] want = ReorderOracle.reorder(values);
            assertTrue(ReorderOracle.same(want, RNodeList.values(new Reorderer().bySplitting(RNodeList.of(values)))));
            assertTrue(ReorderOracle.same(want, RNodeList.values(new Reorderer().byArray(RNodeList.of(values)))));
            assertTrue(ReorderOracle.same(want, RNodeList.values(new Reorderer().byStack(RNodeList.of(values)))));
        }
    }

    @Test
    @DisplayName("the merged chain ends after as many nodes as it started with, so no node points back")
    void noCycle() {
        Random random = new Random(1818);
        for (int round = 0; round < 100; round++) {
            int length = 1 + random.nextInt(10);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = random.nextInt(5);
            }
            assertEquals(length, RNodeList.size(new Reorderer().bySplitting(RNodeList.of(values))));
            assertEquals(length, RNodeList.size(new Reorderer().byStack(RNodeList.of(values))));
        }
    }
}
