package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** The thirteenth reading: two heaps facing each other, and the sorted array beside them. */
class MedianStreamTest {

    @Test
    void ascendingValuesMoveTheMedianByAHalfEachTime() {
        MedianStream stream = new MedianStream();
        double[] wanted = {1.0, 1.5, 2.0, 2.5, 3.0};
        for (int i = 0; i < wanted.length; i++) {
            stream.add(i + 1);
            assertEquals(wanted[i], stream.median(), 1e-9);
        }
    }

    @Test
    void descendingValuesMirrorTheAscendingRun() {
        MedianStream stream = new MedianStream();
        double[] wanted = {5.0, 4.5, 4.0, 3.5, 3.0};
        int[] values = {5, 4, 3, 2, 1};
        for (int i = 0; i < values.length; i++) {
            stream.add(values[i]);
            assertEquals(wanted[i], stream.median(), 1e-9);
        }
    }

    @Test
    void aSingleValueIsItsOwnMedian() {
        MedianStream stream = new MedianStream();
        stream.add(7);
        assertEquals(7.0, stream.median(), 1e-9);
        assertEquals(1, stream.adds());
        assertEquals(1, stream.pushes());
        assertEquals(0, stream.moves());
    }

    @Test
    void repeatedValuesKeepTheSameMedian() {
        MedianStream stream = new MedianStream();
        for (int i = 0; i < 3; i++) {
            stream.add(2);
            assertEquals(2.0, stream.median(), 1e-9);
        }
    }

    @Test
    void anEvenCountTakesTheMeanOfTheTwoFronts() {
        MedianStream stream = new MedianStream();
        stream.add(4);
        stream.add(1);
        assertEquals(2.5, stream.median(), 1e-9);
        stream.add(9);
        assertEquals(4.0, stream.median(), 1e-9);
        stream.add(10);
        assertEquals(6.5, stream.median(), 1e-9);
    }

    @Test
    void noValuesIsRefused() {
        MedianStream stream = new MedianStream();
        assertThrows(IllegalStateException.class, stream::median);
        MedianStream.Sorted sorted = new MedianStream.Sorted();
        assertThrows(IllegalStateException.class, sorted::median);
    }

    @Test
    void theTwoHeapsAgreeWithTheSortedReadingOnAThousandValues() {
        Random random = new Random(2013);
        MedianStream heaps = new MedianStream();
        MedianStream.Sorted sorted = new MedianStream.Sorted();
        for (int i = 0; i < 1000; i++) {
            int value = random.nextInt(10000);
            heaps.add(value);
            sorted.add(value);
            assertEquals(sorted.median(), heaps.median(), 1e-9, "at add " + i);
        }
        assertEquals(2002, heaps.pushes());
        assertEquals(1002, heaps.moves());
        assertEquals(247703, sorted.shifts());
    }

    @Test
    void theCountsStayWithinOne() {
        Random random = new Random(13);
        MedianStream stream = new MedianStream();
        for (int i = 0; i < 500; i++) {
            stream.add(random.nextInt(100));
            assertTrue(stream.median() >= 0);
        }
        assertEquals(500, stream.adds());
        assertTrue(stream.pushes() >= stream.adds());
    }

    @Test
    void theSortedReadingShiftsNothingOnAscendingValues() {
        MedianStream.Sorted sorted = new MedianStream.Sorted();
        for (int value = 1; value <= 5; value++) {
            sorted.add(value);
        }
        assertEquals(0, sorted.shifts());
        MedianStream.Sorted descending = new MedianStream.Sorted();
        for (int value = 5; value >= 1; value--) {
            descending.add(value);
        }
        assertEquals(10, descending.shifts());
    }
}
