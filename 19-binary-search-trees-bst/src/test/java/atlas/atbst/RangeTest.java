package atlas.atbst;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The lesson range, the prunes it saves, and the agreement with the full walk. */
class RangeTest {

    private static BstNode lesson() {
        return BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
    }

    @Test
    void theLessonRangePrunesTwoSubtrees() {
        BstRange pruned = BstRange.of().sumInRange(lesson(), 30, 60);
        assertEquals(180L, pruned.sum());
        assertEquals(6, pruned.visits());
        assertEquals(2, pruned.prunes());
    }

    @Test
    void theFullWalkFindsTheSameSumWithoutPruning() {
        BstRange full = BstRange.of().sumFull(lesson(), 30, 60);
        assertEquals(180L, full.sum());
        assertEquals(7, full.visits());
        assertEquals(0, full.prunes());
    }

    @Test
    void aRangeThatCoversEverythingVisitsEverything() {
        BstRange all = BstRange.of().sumInRange(lesson(), 10, 90);
        assertEquals(350L, all.sum());
        assertEquals(7, all.visits());
        assertEquals(0, all.prunes());
    }

    @Test
    void aRangeAboveEveryValuePrunesEveryLeftSubtree() {
        BstRange none = BstRange.of().sumInRange(lesson(), 100, 200);
        assertEquals(0L, none.sum());
        assertEquals(3, none.visits());
        assertEquals(3, none.prunes());
    }

    @Test
    void oneValueAndAnEmptyTree() {
        BstRange single = BstRange.of().sumInRange(new BstNode(7), 7, 7);
        assertEquals(7L, single.sum());
        assertEquals(1, single.visits());
        assertEquals(0, single.prunes());
        BstRange empty = BstRange.of().sumInRange(null, 1, 10);
        assertEquals(0L, empty.sum());
        assertEquals(0, empty.visits());
        assertEquals(0, empty.prunes());
    }

    @Test
    void everyRandomRangeAgreesWithTheFullWalk() {
        Random random = new Random(1920L);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(20);
            int[] stream = new int[size];
            for (int i = 0; i < size; i++) {
                stream[i] = 1 + random.nextInt(60);
            }
            BstNode root = BstEngine.of(stream).root();
            int low = random.nextInt(60);
            int high = low + random.nextInt(30);
            BstRange pruned = BstRange.of().sumInRange(root, low, high);
            BstRange full = BstRange.of().sumFull(root, low, high);
            assertEquals(full.sum(), pruned.sum(), "round " + round);
            assertTrue(pruned.visits() <= full.visits(), "round " + round);
            assertTrue(pruned.prunes() <= pruned.visits(), "round " + round);
        }
    }

    @Test
    void thePruningWalkNeverVisitsMoreThanTheFullOne() {
        Random random = new Random(2020L);
        for (int round = 0; round < 100; round++) {
            int size = 1 + random.nextInt(30);
            int[] stream = new int[size];
            for (int i = 0; i < size; i++) {
                stream[i] = random.nextInt(100);
            }
            BstNode root = BstEngine.of(stream).root();
            int low = random.nextInt(50);
            int high = low + random.nextInt(50);
            assertTrue(BstRange.of().sumInRange(root, low, high).visits()
                    <= BstRange.of().sumFull(root, low, high).visits(), "round " + round);
        }
    }

    @Test
    void aNarrowRangeOnAChainStillWalksThePath() {
        BstNode chain = BstEngine.of(1, 2, 3, 4, 5, 6, 7).root();
        BstRange narrow = BstRange.of().sumInRange(chain, 6, 7);
        assertEquals(13L, narrow.sum());
        assertEquals(5, narrow.prunes());
        assertEquals(7, narrow.visits());
    }

    @Test
    void theCountsResetBetweenWalks() {
        BstRange walk = BstRange.of();
        walk.sumInRange(lesson(), 30, 60);
        assertEquals(2, walk.prunes());
        walk.sumInRange(lesson(), 10, 90);
        assertEquals(0, walk.prunes());
        assertEquals(7, walk.visits());
        assertEquals(350L, walk.sum());
    }
}
