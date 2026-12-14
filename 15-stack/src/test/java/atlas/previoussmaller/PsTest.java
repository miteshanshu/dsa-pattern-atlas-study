package atlas.previoussmaller;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PsTest {
    private static final int[] LESSON = {6, 2, 7, 4, 1, 5, 3, 8};

    @Test
    void bruteAndStackAgreeOnLesson() {
        assertArrayEquals(new int[] {-1, -1, 1, 1, -1, 4, 4, 6}, PreviousSmaller.stack(LESSON).answers());
        assertArrayEquals(PreviousSmaller.brute(LESSON).answers(), PreviousSmaller.stack(LESSON).answers());
    }

    @Test
    void lessonReadsAndWork() {
        assertEquals(12, PreviousSmaller.brute(LESSON).reads());
        PsResult stack = PreviousSmaller.stack(LESSON);
        assertEquals(8, stack.pushes());
        assertEquals(5, stack.pops());
        assertEquals(3, stack.waiting());
        assertEquals(8, stack.reads());
    }

    @Test
    void risingArrayPopsNothing() {
        PsResult stack = PreviousSmaller.stack(new int[] {1, 3, 5, 7, 9});
        assertEquals(0, stack.pops());
        assertArrayEquals(new int[] {-1, 0, 1, 2, 3}, stack.answers());
    }

    @Test
    void fallingArrayPopsEveryPosition() {
        PsResult stack = PreviousSmaller.stack(new int[] {9, 7, 5, 3, 1});
        assertEquals(4, stack.pops());
        assertArrayEquals(new int[] {-1, -1, -1, -1, -1}, stack.answers());
    }

    @Test
    void equalValuesDoNotAnswer() {
        PsResult stack = PreviousSmaller.stack(new int[] {4, 4, 4});
        assertArrayEquals(new int[] {-1, -1, -1}, stack.answers());
        assertEquals(2, stack.pops());
    }

    @Test
    void answersPointAtTheNearestSmaller() {
        Random random = new Random(81);
        for (int t = 0; t < 200; t++) {
            int n = 1 + random.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = 1 + random.nextInt(5);
            }
            int[] answers = PreviousSmaller.stack(a).answers();
            assertArrayEquals(PsOracle.previousSmaller(a), answers);
            for (int i = 0; i < n; i++) {
                if (answers[i] < 0) {
                    for (int j = i - 1; j >= 0; j--) {
                        assertTrue(a[j] >= a[i], "no smaller value may exist to the left");
                    }
                } else {
                    assertTrue(answers[i] < i && a[answers[i]] < a[i]);
                    for (int j = answers[i] + 1; j < i; j++) {
                        assertTrue(a[j] >= a[i], "the witness must be the nearest one");
                    }
                }
            }
        }
    }

    @Test
    void shortArraysAndTheEmptyArray() {
        assertArrayEquals(new int[] {-1}, PreviousSmaller.stack(new int[] {7}).answers());
        assertArrayEquals(new int[] {}, PreviousSmaller.stack(new int[] {}).answers());
        assertArrayEquals(new int[] {-1, 0}, PreviousSmaller.stack(new int[] {4, 5}).answers());
        assertArrayEquals(new int[] {-1, -1}, PreviousSmaller.stack(new int[] {5, 4}).answers());
    }

    @Test
    void everyPositionIsPushedOnceAndPoppedAtMostOnce() {
        Random random = new Random(82);
        for (int t = 0; t < 100; t++) {
            int n = 1 + random.nextInt(40);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = random.nextInt(9);
            }
            PsResult stack = PreviousSmaller.stack(a);
            assertEquals(n, stack.pushes());
            assertTrue(stack.pops() <= n);
            assertEquals(stack.pushes() - stack.pops(), stack.waiting());
        }
    }
}
