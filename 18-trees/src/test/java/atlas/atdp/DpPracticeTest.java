package atlas.atdp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class DpPracticeTest {

    private static DpNode tree(Integer[] slots) {
        return DpOracle.fromSlots(slots);
    }

    @Test
    void official337Examples() {
        assertEquals(7, Q337.rob(tree(new Integer[] {3, 2, 3, null, 3, null, 1})));
        assertEquals(9, Q337.rob(tree(new Integer[] {3, 4, 5, 1, 3, null, 1})));
    }

    @Test
    void official337Edges() {
        assertEquals(0, Q337.rob(null));
        assertEquals(4, Q337.rob(new DpNode(4)));
        assertEquals(4, Q337.rob(tree(new Integer[] {3, 4})), "the child beats the parent");
        assertEquals(4, Q337.rob(tree(new Integer[] {2, 1, 3})), "both children beat the parent");
    }

    @Test
    void official979Examples() {
        assertEquals(2, new Q979().distributeCoins(tree(new Integer[] {3, 0, 0})));
        assertEquals(3, new Q979().distributeCoins(tree(new Integer[] {0, 3, 0})));
    }

    @Test
    void official979Edges() {
        assertEquals(0, new Q979().distributeCoins(null));
        assertEquals(0, new Q979().distributeCoins(new DpNode(1)));
        assertEquals(2, new Q979().distributeCoins(tree(new Integer[] {1, 0, 2})));
    }

    @Test
    void q337AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1837);
        for (int round = 0; round < 200; round++) {
            DpNode root = DpTest.randomTree(random, random.nextInt(12) + 1, 9);
            assertEquals(DpOracle.rob(DpTest.slotsOf(root)), Q337.rob(root), "round " + round);
        }
    }

    @Test
    void q979AgreesWithTheArrayFormOnTwoHundredRandomTrees() {
        Random random = new Random(1838);
        for (int round = 0; round < 200; round++) {
            DpNode root = DpTest.randomTree(random, random.nextInt(12) + 1, 3);
            assertEquals(DpOracle.coins(DpTest.slotsOf(root)), new Q979().distributeCoins(root), "round " + round);
        }
    }

    @Test
    void theTwoProblemsReadDifferentTables() {
        DpNode lesson = DpTest.lesson();
        assertEquals(7, Q337.rob(lesson));
        assertEquals(2, new Q979().distributeCoins(tree(new Integer[] {3, 0, 0})));
    }
}
