package atlas.atlrv;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LrvTest {

    static LrvNode lesson() {
        return new LrvNode(1,
                new LrvNode(2, new LrvNode(4), new LrvNode(5)),
                new LrvNode(3, null, new LrvNode(6)));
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

    static Integer[] randomSmall(Random random, int size) {
        Integer[] slots = new Integer[size];
        slots[0] = random.nextInt(12) + 1;
        for (int i = 1; i < size; i++) {
            int parent = (i - 1) / 2;
            if (slots[parent] == null || random.nextInt(3) == 0) {
                slots[i] = null;
            } else {
                slots[i] = random.nextInt(12) + 1;
            }
        }
        return slots;
    }

    @Test
    void theLessonLeftViewByLevelIsThreeWide() {
        LrvViews walk = new LrvViews();
        assertEquals(List.of(1, 2, 4), walk.leftByLevel(lesson()));
        assertEquals(3, walk.levels());
        assertEquals(6, walk.visits());
    }

    @Test
    void theLessonRightViewByLevelTakesTheLastOfEachLevel() {
        LrvViews walk = new LrvViews();
        assertEquals(List.of(1, 3, 6), walk.rightByLevel(lesson()));
        assertEquals(3, walk.levels());
        assertEquals(6, walk.visits());
    }

    @Test
    void theLessonLeftViewByDepthAgreesWithTheLevelWalk() {
        LrvViews walk = new LrvViews();
        assertEquals(List.of(1, 2, 4), walk.leftByDepth(lesson()));
        assertEquals(3, walk.levels());
        assertEquals(6, walk.visits());
    }

    @Test
    void theLessonRightViewByDepthTakesTheFirstVisitOnTheRight() {
        LrvViews walk = new LrvViews();
        assertEquals(List.of(1, 3, 6), walk.rightByDepth(lesson()));
        assertEquals(3, walk.levels());
        assertEquals(6, walk.visits());
    }

    @Test
    void anEmptyTreeHasNoView() {
        LrvViews walk = new LrvViews();
        assertTrue(walk.leftByLevel(null).isEmpty());
        assertTrue(walk.rightByLevel(null).isEmpty());
        assertTrue(walk.leftByDepth(null).isEmpty());
        assertTrue(walk.rightByDepth(null).isEmpty());
        assertEquals(0, walk.visits());
    }

    @Test
    void aSingleNodeIsBothViews() {
        LrvViews walk = new LrvViews();
        assertEquals(List.of(7), walk.leftByLevel(new LrvNode(7)));
        assertEquals(List.of(7), walk.rightByDepth(new LrvNode(7)));
        assertEquals(1, walk.levels());
    }

    @Test
    void aChainShowsTheSameValuesInBothViews() {
        LrvViews walk = new LrvViews();
        LrvNode chain = new LrvNode(1, new LrvNode(2, new LrvNode(3), null), null);
        assertEquals(List.of(1, 2, 3), walk.leftByLevel(chain));
        assertEquals(List.of(1, 2, 3), walk.leftByDepth(chain));
        assertEquals(List.of(1, 2, 3), walk.rightByLevel(chain));
        assertEquals(List.of(1, 2, 3), walk.rightByDepth(chain));
    }

    @Test
    void theViewsDifferWhenALevelHasTwoNodes() {
        LrvViews walk = new LrvViews();
        LrvNode wide = new LrvNode(1, new LrvNode(2, new LrvNode(3), null), new LrvNode(4));
        assertEquals(List.of(1, 2, 3), walk.leftByLevel(wide));
        assertEquals(List.of(1, 4, 3), walk.rightByLevel(wide));
        assertEquals(List.of(1, 2, 3), walk.leftByDepth(wide));
        assertEquals(List.of(1, 4, 3), walk.rightByDepth(wide));
    }

    @Test
    void theCountersResetBetweenWalks() {
        LrvViews walk = new LrvViews();
        walk.leftByDepth(lesson());
        walk.rightByLevel(lesson());
        assertEquals(6, walk.visits());
        assertEquals(3, walk.levels());
    }

    @Test
    void bothWalksAgreeWithTheArrayFormOnRandomTrees() {
        Random random = new Random(1820);
        for (int round = 0; round < 150; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(14));
            LrvNode root = LrvOracle.fromSlots(slots);
            LrvViews walk = new LrvViews();
            assertEquals(LrvOracle.leftView(slots), walk.leftByLevel(root));
            assertEquals(LrvOracle.rightView(slots), walk.rightByLevel(root));
            assertEquals(LrvOracle.leftView(slots), walk.leftByDepth(root));
            assertEquals(LrvOracle.rightView(slots), walk.rightByDepth(root));
        }
    }
}
