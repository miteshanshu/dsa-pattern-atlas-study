package atlas.nextgreater;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class NextGreaterTest {
    private static final int[] LESSON = {3, 1, 4, 1, 5, 9, 2, 6};

    @Test
    void theLessonAnswersItsPositions() {
        int[] expected = {2, 2, 4, 4, 5, -1, 7, -1};
        assertArrayEquals(expected, NextGreater.brute(LESSON).answers());
        assertArrayEquals(expected, NextGreater.stack(LESSON).answers());
    }

    @Test
    void theStackReadsEveryPositionOnceAndPushesEveryPositionOnce() {
        NgResult result = NextGreater.stack(LESSON);
        assertEquals(LESSON.length, result.reads());
        assertEquals(LESSON.length, result.pushes());
        assertEquals(6, result.pops());
        assertEquals(2, result.waiting());
    }

    @Test
    void aFallingArrayLeavesEverythingWaiting() {
        int[] falling = {9, 7, 5, 3, 1};
        NgResult result = NextGreater.stack(falling);
        assertEquals(0, result.pops());
        assertEquals(5, result.waiting());
        for (int answer : result.answers()) {
            assertEquals(-1, answer);
        }
    }

    @Test
    void aRisingArrayPopsEverythingBeforeTheLast() {
        int[] rising = {1, 3, 5, 7, 9};
        NgResult result = NextGreater.stack(rising);
        assertEquals(4, result.pops());
        assertEquals(1, result.waiting());
        assertArrayEquals(new int[] {1, 2, 3, 4, -1}, result.answers());
    }

    @Test
    void bothRoutesAgreeWithTheReferenceOnRandomArrays() {
        Random random = new Random(1505);
        for (int round = 0; round < 300; round++) {
            int[] a = randomArray(random, 1 + random.nextInt(12));
            int[] expected = NgOracle.nextGreater(a);
            assertArrayEquals(expected, NextGreater.brute(a).answers());
            assertArrayEquals(expected, NextGreater.stack(a).answers());
        }
    }

    @Test
    void anAnswerPointsAtTheNearestGreaterValue() {
        Random random = new Random(1506);
        for (int round = 0; round < 200; round++) {
            int[] a = randomArray(random, 1 + random.nextInt(10));
            int[] answers = NextGreater.stack(a).answers();
            for (int i = 0; i < a.length; i++) {
                if (answers[i] == -1) {
                    for (int j = i + 1; j < a.length; j++) {
                        assertTrue(a[j] <= a[i], "missed a greater value");
                    }
                } else {
                    assertTrue(answers[i] > i);
                    assertTrue(a[answers[i]] > a[i]);
                    for (int j = i + 1; j < answers[i]; j++) {
                        assertTrue(a[j] <= a[i], "the answer is not the nearest");
                    }
                }
            }
        }
    }

    @Test
    void theStackWorkStaysWithinOnePerPosition() {
        Random random = new Random(1507);
        for (int round = 0; round < 200; round++) {
            int[] a = randomArray(random, 1 + random.nextInt(15));
            NgResult result = NextGreater.stack(a);
            assertEquals(a.length, result.reads());
            assertEquals(a.length, result.pushes());
            assertTrue(result.pops() <= a.length);
            assertEquals(a.length - result.pops(), result.waiting());
        }
    }

    @Test
    void equalValuesDoNotAnswerEachOther() {
        int[] equal = {4, 4, 4, 4};
        assertArrayEquals(new int[] {-1, -1, -1, -1}, NextGreater.stack(equal).answers());
        assertEquals(0, NextGreater.stack(equal).pops());
    }

    private static int[] randomArray(Random random, int length) {
        int[] a = new int[length];
        for (int i = 0; i < length; i++) {
            a[i] = random.nextInt(10);
        }
        return a;
    }
}
