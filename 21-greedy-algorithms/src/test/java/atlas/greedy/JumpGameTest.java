package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class JumpGameTest {

    @Test
    void theLessonJumpsReachTheEnd() {
        JumpGame.Run run = JumpGame.canReach(new int[] {2, 3, 1, 1, 4});
        assertTrue(run.reached());
        assertEquals(4, run.reach());
        assertEquals(2, run.steps());
        assertEquals(8, JumpGame.furthestReach(new int[] {2, 3, 1, 1, 4}));
    }

    @Test
    void aZeroStopsTheWalk() {
        JumpGame.Run run = JumpGame.canReach(new int[] {3, 2, 1, 0, 4});
        assertFalse(run.reached());
        assertEquals(3, run.reach());
        assertEquals(4, run.steps());
    }

    @Test
    void oneIndexIsAlreadyThere() {
        assertTrue(JumpGame.canReach(new int[] {0}).reached());
        assertEquals(0, JumpGame.canReach(new int[] {0}).steps());
    }

    @Test
    void aFirstJumpOfZeroCannotStart() {
        assertFalse(JumpGame.canReach(new int[] {0, 1}).reached());
    }

    @Test
    void allOnesWalkEveryIndex() {
        JumpGame.Run run = JumpGame.canReach(new int[] {1, 1, 1, 1, 1});
        assertTrue(run.reached());
        assertEquals(4, run.steps());
    }

    @Test
    void theWalkMatchesASearch() {
        Random random = new Random(2107);
        for (int trial = 0; trial < 300; trial++) {
            int[] jumps = new int[1 + random.nextInt(10)];
            for (int i = 0; i < jumps.length; i++) {
                jumps[i] = random.nextInt(4);
            }
            assertEquals(JumpGame.brute(jumps), JumpGame.canReach(jumps).reached(), "search");
        }
    }

    @Test
    void aThousandIndexesAreWalkedOnce() {
        Random random = new Random(2107);
        int[] many = new int[1000];
        for (int i = 0; i < many.length; i++) {
            many[i] = 1 + random.nextInt(3);
        }
        JumpGame.Run run = JumpGame.canReach(many);
        assertTrue(run.reached());
        assertEquals(1000, run.reach());
        assertEquals(998, run.steps());
        assertTrue(JumpGame.brute(many));
    }
}
