package atlas.atsub;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SubWalkTest {

    @Test
    void theLessonMaskHasEightSubmasks() {
        assertEquals(List.of(13, 12, 9, 8, 5, 4, 1, 0), SubWalk.submasks(13));
    }

    @Test
    void theWalkStartsAtTheMaskAndEndsAtZero() {
        List<Integer> found = SubWalk.submasks(13);
        assertEquals(13, found.get(0));
        assertEquals(0, found.get(found.size() - 1));
    }

    @Test
    void everySubmaskSitsInsideTheMask() {
        for (int sub : SubWalk.submasks(13)) {
            assertEquals(sub, sub & 13);
        }
    }

    @Test
    void theZeroMaskHasOneSubmask() {
        assertEquals(List.of(0), SubWalk.submasks(0));
        assertEquals(new SubStats(1, 1, 0), SubWalk.counters(0));
    }

    @Test
    void aSingleBitHasTwoSubmasks() {
        assertEquals(List.of(8, 0), SubWalk.submasks(8));
        assertEquals(new SubStats(2, 2, 1), SubWalk.counters(8));
    }

    @Test
    void theCountersAreTwoToTheBits() {
        assertEquals(new SubStats(8, 8, 3), SubWalk.counters(13));
        assertEquals(new SubStats(16, 16, 4), SubWalk.counters(15));
    }

    @Test
    void theWalkAgreesWithTheOracleOnFiveHundredRandomMasks() {
        Random random = new Random(1713);
        for (int i = 0; i < 500; i++) {
            int mask = random.nextInt(1 << 12);
            List<Integer> walked = new ArrayList<>(SubWalk.submasks(mask));
            List<Integer> built = new ArrayList<>(SubOracle.submasks(mask));
            walked.sort(Integer::compareTo);
            built.sort(Integer::compareTo);
            assertEquals(built, walked, "mask " + mask);
            assertEquals(1 << Integer.bitCount(mask), walked.size(), "mask " + mask);
        }
    }

    @Test
    void noSubmaskAppearsTwice() {
        List<Integer> found = SubWalk.submasks(13);
        assertEquals(found.size(), found.stream().distinct().count());
    }

    @Test
    void aNegativeMaskIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> SubWalk.submasks(-1));
        assertThrows(IllegalArgumentException.class, () -> SubWalk.counters(-1));
        assertThrows(IllegalArgumentException.class, () -> SubOracle.submasks(-1));
        assertTrue(SubWalk.submasks(1).contains(1));
    }
}
