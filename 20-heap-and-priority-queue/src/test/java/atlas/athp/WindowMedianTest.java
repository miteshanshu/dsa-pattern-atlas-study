package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The fourteenth reading: two heaps with the removals left behind. */
class WindowMedianTest {

    private static double[] lessonMedians() {
        int[] values = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        WindowMedian window = new WindowMedian();
        double[] got = new double[values.length - k + 1];
        for (int i = 0; i < values.length; i++) {
            window.add(values[i]);
            if (i >= k) {
                window.remove(values[i - k]);
            }
            if (i >= k - 1) {
                got[i - k + 1] = window.median();
            }
        }
        return got;
    }

    @Test
    void theLessonWindowAnswersOneMinusOneMinusOneThreeFiveSix() {
        assertEquals("[1.0, -1.0, -1.0, 3.0, 5.0, 6.0]", Arrays.toString(lessonMedians()));
    }

    @Test
    void theLessonRunCountsItsPushesAndSkips() {
        WindowMedian window = new WindowMedian();
        int[] values = {1, 3, -1, -3, 5, 3, 6, 7};
        for (int i = 0; i < values.length; i++) {
            window.add(values[i]);
            if (i >= 3) {
                window.remove(values[i - 3]);
            }
        }
        assertEquals(8, window.adds());
        assertEquals(5, window.removes());
        assertEquals(12, window.pushes());
        assertEquals(4, window.moves());
        assertEquals(4, window.skipped());
    }

    @Test
    void aSingleWindowNeverRemoves() {
        WindowMedian window = new WindowMedian();
        window.add(1);
        window.add(2);
        assertEquals(1.5, window.median(), 1e-9);
        assertEquals(0, window.removes());
    }

    @Test
    void aWindowOfOneFollowsTheLatestValue() {
        WindowMedian window = new WindowMedian();
        int[] values = {4, 2, 9};
        double[] wanted = {4.0, 2.0, 9.0};
        for (int i = 0; i < values.length; i++) {
            window.add(values[i]);
            if (i > 0) {
                window.remove(values[i - 1]);
            }
            assertEquals(wanted[i], window.median(), 1e-9);
        }
    }

    @Test
    void repeatedValuesKeepTheMedianStill() {
        WindowMedian window = new WindowMedian();
        for (int i = 0; i < 4; i++) {
            window.add(2);
            if (i >= 2) {
                window.remove(2);
            }
        }
        assertEquals(2.0, window.median(), 1e-9);
    }

    @Test
    void anEmptyWindowIsRefused() {
        WindowMedian window = new WindowMedian();
        assertThrows(IllegalStateException.class, window::median);
    }

    @Test
    void aThousandValuesAgreeWithTheSortedSlice() {
        Random random = new Random(2014);
        int[] values = new int[1000];
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(10000);
        }
        int k = 50;
        WindowMedian window = new WindowMedian();
        for (int i = 0; i < values.length; i++) {
            window.add(values[i]);
            if (i >= k) {
                window.remove(values[i - k]);
            }
            if (i >= k - 1) {
                int[] slice = Arrays.copyOfRange(values, i - k + 1, i + 1);
                Arrays.sort(slice);
                double expected = k % 2 == 1
                        ? slice[k / 2]
                        : (slice[k / 2 - 1] + slice[k / 2]) / 2.0;
                assertEquals(expected, window.median(), 1e-9, "at " + i);
            }
        }
        assertEquals(1976, window.pushes());
        assertEquals(976, window.moves());
        assertEquals(279, window.skipped());
    }

    @Test
    void aRemovalThatIsNotAtAFrontIsLeftBehindUntilItReachesOne() {
        WindowMedian window = new WindowMedian();
        window.add(1);
        window.add(5);
        window.add(9);
        window.add(13);
        assertEquals(7.0, window.median(), 1e-9);
        window.remove(1);
        assertEquals(9.0, window.median(), 1e-9);
        window.remove(9);
        assertEquals(9.0, window.median(), 1e-9);
    }

    @Test
    void everyRemovalIsCountedEvenWhenNothingIsThrownAway() {
        WindowMedian window = new WindowMedian();
        window.add(1);
        window.add(2);
        window.add(3);
        window.remove(3);
        assertEquals(1, window.removes());
        assertEquals(1.5, window.median(), 1e-9);
    }
}
