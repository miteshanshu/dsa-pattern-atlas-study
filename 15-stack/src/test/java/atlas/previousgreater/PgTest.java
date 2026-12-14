package atlas.previousgreater;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PgTest {
    private static final int[] LESSON = {2, 5, 1, 6, 3, 8, 4, 7};

    @Test
    void bruteAndStackAgreeOnLesson() {
        assertArrayEquals(new int[] {-1, -1, 1, -1, 3, -1, 5, 5}, PreviousGreater.stack(LESSON).answers());
        assertArrayEquals(PreviousGreater.brute(LESSON).answers(), PreviousGreater.stack(LESSON).answers());
    }

    @Test
    void lessonReadsAndWork() {
        assertEquals(14, PreviousGreater.brute(LESSON).reads());
        PgResult stack = PreviousGreater.stack(LESSON);
        assertEquals(8, stack.pushes());
        assertEquals(6, stack.pops());
        assertEquals(2, stack.waiting());
        assertEquals(8, stack.reads());
    }

    @Test
    void risingArrayPopsEveryPosition() {
        PgResult stack = PreviousGreater.stack(new int[] {1, 3, 5, 7, 9});
        assertEquals(4, stack.pops());
        assertArrayEquals(new int[] {-1, -1, -1, -1, -1}, stack.answers());
    }

    @Test
    void fallingArrayPopsNothing() {
        PgResult stack = PreviousGreater.stack(new int[] {9, 7, 5, 3, 1});
        assertEquals(0, stack.pops());
        assertArrayEquals(new int[] {-1, 0, 1, 2, 3}, stack.answers());
    }

    @Test
    void equalValuesDoNotAnswer() {
        PgResult stack = PreviousGreater.stack(new int[] {4, 4, 4});
        assertArrayEquals(new int[] {-1, -1, -1}, stack.answers());
        assertEquals(2, stack.pops());
    }

    @Test
    void answersPointAtTheNearestGreater() {
        Random random = new Random(71);
        for (int t = 0; t < 200; t++) {
            int n = 1 + random.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = 1 + random.nextInt(5);
            }
            int[] answers = PreviousGreater.stack(a).answers();
            assertArrayEquals(PgOracle.previousGreater(a), answers);
            for (int i = 0; i < n; i++) {
                if (answers[i] < 0) {
                    for (int j = i - 1; j >= 0; j--) {
                        assertTrue(a[j] <= a[i], "no greater value may exist to the left");
                    }
                } else {
                    assertTrue(answers[i] < i && a[answers[i]] > a[i]);
                    for (int j = answers[i] + 1; j < i; j++) {
                        assertTrue(a[j] <= a[i], "the witness must be the nearest one");
                    }
                }
            }
        }
    }

    @Test
    void shortArraysAndTheEmptyArray() {
        assertArrayEquals(new int[] {-1}, PreviousGreater.stack(new int[] {7}).answers());
        assertArrayEquals(new int[] {}, PreviousGreater.stack(new int[] {}).answers());
        assertArrayEquals(new int[] {-1, 0}, PreviousGreater.stack(new int[] {5, 4}).answers());
        assertArrayEquals(new int[] {-1, -1}, PreviousGreater.stack(new int[] {4, 5}).answers());
    }

    @Test
    void everyPositionIsPushedOnceAndPoppedAtMostOnce() {
        Random random = new Random(72);
        for (int t = 0; t < 100; t++) {
            int n = 1 + random.nextInt(40);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = random.nextInt(9);
            }
            PgResult stack = PreviousGreater.stack(a);
            assertEquals(n, stack.pushes());
            assertTrue(stack.pops() <= n);
            assertEquals(stack.pushes() - stack.pops(), stack.waiting());
        }
    }
}
