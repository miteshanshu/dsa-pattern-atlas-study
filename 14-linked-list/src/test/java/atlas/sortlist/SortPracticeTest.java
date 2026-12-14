package atlas.sortlist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SortPracticeTest {
    private static int[] bitsReference(int[] arr) {
        Integer[] boxed = Arrays.stream(arr).boxed().toArray(Integer[]::new);
        Arrays.sort(boxed, Comparator.comparingInt(Integer::bitCount).thenComparingInt(a -> a));
        return Arrays.stream(boxed).mapToInt(Integer::intValue).toArray();
    }

    private static int movesReference(int[] seats, int[] students) {
        int[] s = seats.clone();
        int[] t = students.clone();
        Arrays.sort(s);
        Arrays.sort(t);
        int total = 0;
        for (int i = 0; i < s.length; i++) {
            total += Math.abs(s[i] - t[i]);
        }
        return total;
    }

    @Test
    void sortByBitsOfficialExamples() {
        SortByBits1356 byBits = new SortByBits1356();
        assertArrayEquals(new int[] {0, 1, 2, 4, 8, 3, 5, 6, 7}, byBits.sortByBits(new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8}));
        assertArrayEquals(new int[] {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024},
                byBits.sortByBits(new int[] {1024, 512, 256, 128, 64, 32, 16, 8, 4, 2, 1}));
    }

    @Test
    void sortByBitsAgreesWithAReferenceOnTwoHundredArrays() {
        SortByBits1356 byBits = new SortByBits1356();
        Random random = new Random(1356);
        for (int round = 0; round < 200; round++) {
            int width = 1 + random.nextInt(20);
            int[] arr = new int[width];
            for (int i = 0; i < width; i++) {
                arr[i] = random.nextInt(10000);
            }
            assertArrayEquals(bitsReference(arr), byBits.sortByBits(arr.clone()), "round " + round);
        }
    }

    @Test
    void sortByBitsHandlesOneValueAndDuplicates() {
        SortByBits1356 byBits = new SortByBits1356();
        assertArrayEquals(new int[] {7}, byBits.sortByBits(new int[] {7}));
        assertArrayEquals(new int[] {3, 3, 5, 5}, byBits.sortByBits(new int[] {5, 3, 5, 3}));
        assertArrayEquals(new int[] {0, 0, 0}, byBits.sortByBits(new int[] {0, 0, 0}));
    }

    @Test
    void seatMovesOfficialExamples() {
        SeatMoves2037 seats = new SeatMoves2037();
        assertEquals(4, seats.minMovesToSeat(new int[] {3, 1, 5}, new int[] {2, 7, 4}));
        assertEquals(7, seats.minMovesToSeat(new int[] {4, 1, 5, 9}, new int[] {1, 3, 2, 6}));
        assertEquals(4, seats.minMovesToSeat(new int[] {2, 2, 6, 6}, new int[] {1, 3, 2, 6}));
    }

    @Test
    void seatMovesAgreesWithAReferenceOnTwoHundredPairs() {
        SeatMoves2037 seats = new SeatMoves2037();
        Random random = new Random(2037);
        for (int round = 0; round < 200; round++) {
            int width = 1 + random.nextInt(15);
            int[] left = new int[width];
            int[] right = new int[width];
            for (int i = 0; i < width; i++) {
                left[i] = random.nextInt(100);
                right[i] = random.nextInt(100);
            }
            assertEquals(movesReference(left, right), seats.minMovesToSeat(left.clone(), right.clone()), "round " + round);
        }
    }

    @Test
    void seatMovesOnOneSeatAndOneStudent() {
        SeatMoves2037 seats = new SeatMoves2037();
        assertEquals(0, seats.minMovesToSeat(new int[] {4}, new int[] {4}));
        assertEquals(3, seats.minMovesToSeat(new int[] {1}, new int[] {4}));
    }
}
