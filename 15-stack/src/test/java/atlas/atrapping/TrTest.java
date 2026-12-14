package atlas.atrapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class TrTest {
    private static final int[] LESSON = {4, 2, 0, 3, 2, 5};

    @Test
    void threeRoutesAgreeOnLesson() {
        assertEquals(9, TrappingRainWater.stack(LESSON).water());
        assertEquals(9, TrappingRainWater.brute(LESSON).water());
        assertEquals(9, TrappingRainWater.twoPointers(LESSON).water());
    }

    @Test
    void lessonReadsAndWork() {
        assertEquals(42, TrappingRainWater.brute(LESSON).reads());
        TrapResult stack = TrappingRainWater.stack(LESSON);
        assertEquals(6, stack.reads());
        assertEquals(6, stack.pushes());
        assertEquals(5, stack.pops());
        assertEquals(1, stack.waiting());
        assertEquals(5, TrappingRainWater.twoPointers(LESSON).reads());
    }

    @Test
    void risingAndFallingHoldNothing() {
        assertEquals(0, TrappingRainWater.stack(new int[] {1, 2, 3}).water());
        assertEquals(0, TrappingRainWater.stack(new int[] {3, 2, 1}).water());
        assertEquals(2, TrappingRainWater.stack(new int[] {1, 2, 3}).pops());
        assertEquals(0, TrappingRainWater.stack(new int[] {3, 2, 1}).pops());
    }

    @Test
    void valleyHoldsTheGap() {
        assertEquals(3, TrappingRainWater.stack(new int[] {3, 0, 3}).water());
        assertEquals(1, TrappingRainWater.stack(new int[] {3, 0, 3}).pops());
    }

    @Test
    void waterMatchesTheLevelSweep() {
        Random random = new Random(1513);
        for (int t = 0; t < 200; t++) {
            int n = 1 + random.nextInt(12);
            int[] heights = new int[n];
            for (int i = 0; i < n; i++) {
                heights[i] = random.nextInt(7);
            }
            long expected = TrapOracle.water(heights);
            assertEquals(expected, TrappingRainWater.stack(heights).water());
            assertEquals(expected, TrappingRainWater.brute(heights).water());
            assertEquals(expected, TrappingRainWater.twoPointers(heights).water());
        }
    }

    @Test
    void stackWorkIsBounded() {
        Random random = new Random(1514);
        for (int t = 0; t < 100; t++) {
            int n = 1 + random.nextInt(12);
            int[] heights = new int[n];
            for (int i = 0; i < n; i++) {
                heights[i] = 1 + random.nextInt(6);
            }
            TrapResult stack = TrappingRainWater.stack(heights);
            assertEquals(n, stack.pushes());
            assertEquals(n, stack.reads());
            assertEquals(heights.length - 1, TrappingRainWater.twoPointers(heights).reads());
        }
    }

    @Test
    void singleAndShortBars() {
        assertEquals(0, TrappingRainWater.stack(new int[] {5}).water());
        assertEquals(0, TrappingRainWater.stack(new int[] {5, 2}).water());
        assertEquals(0, TrappingRainWater.stack(new int[] {2, 5}).water());
        assertEquals(0, TrappingRainWater.stack(new int[] {0, 0, 0}).water());
    }
}
