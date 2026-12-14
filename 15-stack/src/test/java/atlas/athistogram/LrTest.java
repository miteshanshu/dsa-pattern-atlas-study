package atlas.athistogram;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class LrTest {
    private static final int[] LESSON = {2, 4, 4, 3, 5, 1, 6};

    @Test
    void bruteAndStackAgreeOnLesson() {
        assertEquals(12, LargestRectangle.stack(LESSON).largest());
        assertEquals(LargestRectangle.brute(LESSON).largest(), LargestRectangle.stack(LESSON).largest());
    }

    @Test
    void lessonReadsAndWork() {
        assertEquals(25, LargestRectangle.brute(LESSON).reads());
        RectResult stack = LargestRectangle.stack(LESSON);
        assertEquals(8, stack.reads());
        assertEquals(7, stack.pushes());
        assertEquals(7, stack.pops());
        assertEquals(0, stack.waiting());
    }

    @Test
    void risingBarsCloseEveryBar() {
        RectResult stack = LargestRectangle.stack(new int[] {1, 2, 3, 4});
        assertEquals(6, stack.largest());
        assertEquals(4, stack.pops());
    }

    @Test
    void fallingBarsCloseEachAtTheNext() {
        RectResult stack = LargestRectangle.stack(new int[] {4, 3, 2, 1});
        assertEquals(6, stack.largest());
        assertEquals(4, stack.pops());
    }

    @Test
    void equalBarsCloseEachOther() {
        RectResult stack = LargestRectangle.stack(new int[] {3, 3, 3});
        assertEquals(9, stack.largest());
        assertEquals(3, stack.pops());
    }

    @Test
    void largestMatchesTheDefinition() {
        Random random = new Random(111);
        for (int t = 0; t < 200; t++) {
            int n = 1 + random.nextInt(12);
            int[] heights = new int[n];
            for (int i = 0; i < n; i++) {
                heights[i] = random.nextInt(8);
            }
            long expected = RectOracle.largest(heights);
            assertEquals(expected, LargestRectangle.stack(heights).largest());
            assertEquals(expected, LargestRectangle.brute(heights).largest());
        }
    }

    @Test
    void everyBarIsClosedOnce() {
        Random random = new Random(112);
        for (int t = 0; t < 100; t++) {
            int n = 1 + random.nextInt(12);
            int[] heights = new int[n];
            for (int i = 0; i < n; i++) {
                heights[i] = 1 + random.nextInt(7);
            }
            RectResult stack = LargestRectangle.stack(heights);
            assertEquals(n, stack.pushes());
            assertEquals(n, stack.pops());
            assertEquals(n + 1, stack.reads());
        }
    }

    @Test
    void singleBarIsItsOwnRectangle() {
        assertEquals(7, LargestRectangle.stack(new int[] {7}).largest());
        assertEquals(0, LargestRectangle.stack(new int[] {0}).largest());
    }
}
