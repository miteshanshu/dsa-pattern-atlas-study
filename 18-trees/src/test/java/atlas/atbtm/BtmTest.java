package atlas.atbtm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BtmTest {

    static BtmNode lesson() {
        return new BtmNode(1,
                new BtmNode(2, new BtmNode(4), new BtmNode(5)),
                new BtmNode(3, null, new BtmNode(6)));
    }

    static Integer[] randomSlots(Random random, int size) {
        Integer[] slots = new Integer[size];
        int next = 1;
        slots[0] = next++;
        for (int i = 1; i < size; i++) {
            int parent = (i - 1) / 2;
            if (slots[parent] == null || random.nextInt(3) == 0) {
                slots[i] = null;
            } else {
                slots[i] = next++;
            }
        }
        return slots;
    }

    @Test
    void theLessonBottomViewReplacesTheSharedDistance() {
        BtmViews walk = new BtmViews();
        assertEquals(List.of(4, 2, 5, 3, 6), walk.bottom(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(5, walk.distances());
        assertEquals(-2, walk.lowest());
        assertEquals(2, walk.highest());
    }

    @Test
    void theLessonTopViewIsFiveWide() {
        BtmViews walk = new BtmViews();
        assertEquals(List.of(4, 2, 1, 3, 6), walk.top(lesson()));
        assertEquals(6, walk.visits());
        assertEquals(5, walk.distances());
    }

    @Test
    void anEmptyTreeHasNoView() {
        BtmViews walk = new BtmViews();
        assertTrue(walk.bottom(null).isEmpty());
        assertTrue(walk.top(null).isEmpty());
        assertEquals(0, walk.visits());
        assertEquals(0, walk.distances());
    }

    @Test
    void aSingleNodeIsBothViews() {
        BtmViews walk = new BtmViews();
        assertEquals(List.of(7), walk.bottom(new BtmNode(7)));
        assertEquals(List.of(7), walk.top(new BtmNode(7)));
        assertEquals(1, walk.distances());
    }

    @Test
    void aChainGivesEveryDistanceOnce() {
        BtmViews walk = new BtmViews();
        BtmNode chain = new BtmNode(1, new BtmNode(2, new BtmNode(3), null), null);
        assertEquals(List.of(3, 2, 1), walk.bottom(chain));
        assertEquals(List.of(3, 2, 1), walk.top(chain));
        assertEquals(3, walk.distances());
        assertEquals(-2, walk.lowest());
    }

    @Test
    void theCountersResetBetweenWalks() {
        BtmViews walk = new BtmViews();
        walk.bottom(lesson());
        walk.top(lesson());
        assertEquals(6, walk.visits());
        assertEquals(5, walk.distances());
    }

    @Test
    void theQueueFormBuildsTheOfficialShape() {
        BtmNode built = BtmOracle.fromQueue(new Integer[] {1, 2, 3, 4, 5, null, 6, 7, null, null, null, null, 8});
        assertEquals(15, Q1302.deepestLeavesSum(built));
        assertEquals(List.of(7, 4, 2, 5, 3, 6, 8), new BtmViews().bottom(built));
    }

    @Test
    void theBottomViewAgreesWithTheArrayFormOnRandomTrees() {
        Random random = new Random(1819);
        for (int round = 0; round < 150; round++) {
            Integer[] slots = randomSlots(random, 2 + random.nextInt(14));
            BtmViews walk = new BtmViews();
            assertEquals(BtmOracle.bottom(slots), walk.bottom(BtmOracle.fromSlots(slots)), Arrays.toString(slots));
            assertEquals(BtmOracle.top(slots), walk.top(BtmOracle.fromSlots(slots)), Arrays.toString(slots));
        }
    }

    @Test
    void theDeepestSumAgreesWithTheArrayFormOnRandomTrees() {
        Random random = new Random(8191);
        for (int round = 0; round < 150; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(15));
            assertEquals(BtmOracle.deepestSum(slots), Q1302.deepestLeavesSum(BtmOracle.fromSlots(slots)));
        }
    }
}
