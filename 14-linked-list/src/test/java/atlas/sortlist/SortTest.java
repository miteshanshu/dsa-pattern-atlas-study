package atlas.sortlist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SortTest {
    private final ChainSorter sorter = new ChainSorter();

    private static int[] valuesOf(SortNode head) {
        return SortChain.toArray(head);
    }

    private static int[] randomValues(Random random, int width) {
        int[] values = new int[width];
        for (int i = 0; i < width; i++) {
            values[i] = random.nextInt(50) - 25;
        }
        return values;
    }

    @Test
    void mergeSortSortsTheLessonChain() {
        SortNode answer = sorter.byMergeSort(SortChain.of(4, 2, 7, 1, 9, 3, 8));
        assertEquals("1 2 3 4 7 8 9", SortChain.toText(answer));
        assertEquals(23, sorter.moves());
        assertEquals(25, sorter.writes());
        assertEquals(6, sorter.splits());
        assertEquals(6, sorter.merges());
    }

    @Test
    void bottomUpSortsTheSameChainForMoreMoves() {
        SortNode answer = sorter.byBottomUp(SortChain.of(4, 2, 7, 1, 9, 3, 8));
        assertEquals("1 2 3 4 7 8 9", SortChain.toText(answer));
        assertEquals(44, sorter.moves());
        assertEquals(38, sorter.writes());
        assertEquals(10, sorter.splits());
        assertEquals(7, sorter.merges());
    }

    @Test
    void valueArrayRouteKeepsEveryNode() {
        SortNode head = SortChain.of(4, 2, 7, 1, 9, 3, 8);
        SortNode answer = sorter.byValueArray(head);
        assertSame(head, answer);
        assertEquals("1 2 3 4 7 8 9", SortChain.toText(answer));
        assertEquals(14, sorter.moves());
        assertEquals(7, sorter.writes());
        assertEquals(0, sorter.splits());
        assertEquals(0, sorter.merges());
    }

    @Test
    void alreadySortedChainStillSplitsAndMerges() {
        SortNode answer = sorter.byMergeSort(SortChain.of(1, 2, 3, 4));
        assertEquals("1 2 3 4", SortChain.toText(answer));
        assertEquals(6, sorter.moves());
        assertEquals(10, sorter.writes());
    }

    @Test
    void reverseOrderChainIsSorted() {
        SortNode answer = sorter.byMergeSort(SortChain.of(5, 4, 3, 2, 1));
        assertEquals("1 2 3 4 5", SortChain.toText(answer));
        assertEquals(11, sorter.moves());
        assertEquals(13, sorter.writes());
    }

    @Test
    void singleNodeAndEmptyChainCostNothing() {
        assertEquals("7", SortChain.toText(sorter.byMergeSort(SortChain.of(7))));
        assertEquals(0, sorter.moves());
        assertEquals(0, sorter.writes());
        assertNull(sorter.byMergeSort(null));
        assertEquals(0, sorter.moves());
        assertNull(sorter.byBottomUp(null));
    }

    @Test
    void everyRouteAgreesWithTheLibrarySort() {
        Random random = new Random(1422);
        for (int round = 0; round < 200; round++) {
            int[] values = randomValues(random, 1 + random.nextInt(12));
            int[] expected = SortOracle.sorted(values);
            assertArrayEquals(expected, valuesOf(sorter.byMergeSort(SortChain.of(values))), "merge sort " + round);
            assertArrayEquals(expected, valuesOf(sorter.byBottomUp(SortChain.of(values))), "bottom up " + round);
            assertArrayEquals(expected, valuesOf(sorter.byValueArray(SortChain.of(values))), "value array " + round);
        }
    }

    @Test
    void theNodeCountNeverChanges() {
        Random random = new Random(21422);
        for (int round = 0; round < 100; round++) {
            int[] values = randomValues(random, 1 + random.nextInt(10));
            int before = values.length;
            assertEquals(before, SortChain.length(sorter.byMergeSort(SortChain.of(values))));
            assertEquals(before, SortChain.length(sorter.byBottomUp(SortChain.of(values))));
        }
    }

    @Test
    void duplicatesAreKeptInTheChain() {
        SortNode answer = sorter.byMergeSort(SortChain.of(3, 1, 3, 2, 1, 2));
        assertEquals("1 1 2 2 3 3", SortChain.toText(answer));
        assertTrue(SortChain.isSorted(answer));
    }

    @Test
    void bothRoutesSortTheSameRandomChains() {
        Random random = new Random(31422);
        for (int round = 0; round < 100; round++) {
            int[] values = randomValues(random, 1 + random.nextInt(15));
            SortNode top = sorter.byMergeSort(SortChain.of(values));
            SortNode bottom = sorter.byBottomUp(SortChain.of(values));
            assertEquals(SortChain.toText(top), SortChain.toText(bottom), "round " + round);
            assertTrue(SortChain.isSorted(top));
        }
    }

    @Test
    void sortByBitsPutsFewerBitsFirst() {
        SortByBits1356 byBits = new SortByBits1356();
        assertArrayEquals(new int[] {0, 1, 2, 4, 8, 3, 5, 6, 7}, byBits.sortByBits(new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8}));
        assertArrayEquals(new int[] {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024},
                byBits.sortByBits(new int[] {1024, 512, 256, 128, 64, 32, 16, 8, 4, 2, 1}));
    }

    @Test
    void seatMovesPairsSortedSeatsWithSortedStudents() {
        SeatMoves2037 seats = new SeatMoves2037();
        assertEquals(4, seats.minMovesToSeat(new int[] {3, 1, 5}, new int[] {2, 7, 4}));
        assertEquals(7, seats.minMovesToSeat(new int[] {4, 1, 5, 9}, new int[] {1, 3, 2, 6}));
        assertEquals(4, seats.minMovesToSeat(new int[] {2, 2, 6, 6}, new int[] {1, 3, 2, 6}));
    }
}
