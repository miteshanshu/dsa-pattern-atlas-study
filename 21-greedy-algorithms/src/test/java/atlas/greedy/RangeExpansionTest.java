package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RangeExpansionTest {

    private static final int[] LESSON = {2, 3, 1, 1, 4};

    @Test
    void theLessonTakesTwoJumps() {
        RangeExpansion.Run run = RangeExpansion.minJumps(LESSON);
        assertTrue(run.reached());
        assertEquals(2, run.jumps());
        assertEquals(3, run.steps());
        assertEquals(2, RangeExpansion.brute(LESSON));
    }

    @Test
    void theLessonLevelsAreThreeRanges() {
        List<int[]> levels = RangeExpansion.levels(LESSON);
        assertEquals(3, levels.size());
        assertEquals(0, levels.get(0)[0]);
        assertEquals(0, levels.get(0)[1]);
        assertEquals(1, levels.get(1)[0]);
        assertEquals(2, levels.get(1)[1]);
        assertEquals(3, levels.get(2)[0]);
        assertEquals(4, levels.get(2)[1]);
    }

    @Test
    void aZeroInTheMiddleStillTakesTwo() {
        assertEquals(2, RangeExpansion.minJumps(new int[] {2, 3, 0, 1, 4}).jumps());
    }

    @Test
    void oneIndexTakesNoJump() {
        assertEquals(0, RangeExpansion.minJumps(new int[] {0}).jumps());
        assertEquals(0, RangeExpansion.minJumps(new int[] {}).jumps());
    }

    @Test
    void aDeadEndIsMinusOne() {
        RangeExpansion.Run run = RangeExpansion.minJumps(new int[] {1, 0, 0});
        assertFalse(run.reached());
        assertEquals(-1, run.jumps());
        assertEquals(2, run.steps());
        assertEquals(-1, RangeExpansion.brute(new int[] {1, 0, 0}));
    }

    @Test
    void theWalkMatchesTheSearch() {
        Random random = new Random(2108);
        for (int trial = 0; trial < 300; trial++) {
            int[] jumps = new int[1 + random.nextInt(9)];
            for (int i = 0; i < jumps.length; i++) {
                jumps[i] = random.nextInt(4);
            }
            assertEquals(RangeExpansion.brute(jumps), RangeExpansion.minJumps(jumps).jumps(), "search");
        }
    }

    @Test
    void aThousandIndexesTakeFourHundredAndSeventySevenJumps() {
        Random random = new Random(2108);
        int[] many = new int[1000];
        for (int i = 0; i < many.length; i++) {
            many[i] = 1 + random.nextInt(3);
        }
        RangeExpansion.Run run = RangeExpansion.minJumps(many);
        assertTrue(run.reached());
        assertEquals(477, run.jumps());
        assertEquals(999, run.steps());
        assertEquals(477, RangeExpansion.brute(many));
        assertEquals(478, RangeExpansion.levels(many).size());
    }
}
