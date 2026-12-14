package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class JumpGamePracticeTest {

    @Test
    void theFirstJumpGameExampleReachesTheEnd() {
        assertTrue(Q55.canJump(new int[] {2, 3, 1, 1, 4}));
    }

    @Test
    void theSecondJumpGameExampleIsStuckOnAZero() {
        assertFalse(Q55.canJump(new int[] {3, 2, 1, 0, 4}));
    }

    @Test
    void theWindowExamples() {
        assertTrue(Q1871.canReach("011010", 2, 3));
        assertFalse(Q1871.canReach("01101110", 2, 3));
    }

    @Test
    void aJumpThatMustLandExactly() {
        assertTrue(Q1871.canReach("0000", 1, 1));
        assertFalse(Q1871.canReach("0110", 2, 2));
    }

    @Test
    void theWindowMatchesASearch() {
        Random random = new Random(2108);
        for (int trial = 0; trial < 200; trial++) {
            int size = 2 + random.nextInt(9);
            StringBuilder row = new StringBuilder("0");
            for (int i = 1; i < size; i++) {
                row.append(random.nextInt(3) == 0 ? '1' : '0');
            }
            int minJump = 1 + random.nextInt(3);
            int maxJump = minJump + random.nextInt(3);
            String s = row.toString();
            assertTrue(Q1871.canReach(s, minJump, maxJump) == Q1871.brute(s, minJump, maxJump), "window " + s);
        }
    }

    @Test
    void theJumpGameMatchesASearch() {
        Random random = new Random(2109);
        for (int trial = 0; trial < 200; trial++) {
            int[] jumps = new int[1 + random.nextInt(9)];
            for (int i = 0; i < jumps.length; i++) {
                jumps[i] = random.nextInt(4);
            }
            assertTrue(Q55.canJump(jumps) == JumpGame.brute(jumps), "jump game");
        }
    }
}
