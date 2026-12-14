package atlas.atheap;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class HeapOpsTest {

    @Test
    void lessonTrace() {
        int[] script = {5, 3, 8, 1, 9, 2};
        MinHeap min = new MinHeap(4);
        MaxHeap max = new MaxHeap(4);
        for (int value : script) {
            min.offer(value);
            max.offer(value);
        }
        assertEquals(8, min.capacity(), "the block doubled once");
        assertEquals(1, min.peek(), "the smallest value is at the root");
        assertEquals(9, max.peek(), "the largest value is at the root");
        List<Integer> minOrder = new ArrayList<>();
        List<Integer> maxOrder = new ArrayList<>();
        while (!min.isEmpty()) {
            minOrder.add(min.poll());
            maxOrder.add(max.poll());
        }
        assertEquals(List.of(1, 2, 3, 5, 8, 9), minOrder);
        assertEquals(List.of(9, 8, 5, 3, 2, 1), maxOrder);
        assertEquals("offers 6 polls 6 siftsUp 4 siftsDown 4 comparisons 15 growths 1 peak 6", min.stats().toString());
        assertEquals("offers 6 polls 6 siftsUp 3 siftsDown 4 comparisons 15 growths 1 peak 6", max.stats().toString());
    }

    @Test
    void growthDoublesAndKeepsTheHeap() {
        MinHeap heap = new MinHeap(1);
        for (int value : new int[] {4, 2, 9, 7}) {
            heap.offer(value);
        }
        assertEquals(4, heap.capacity(), "one cell doubled twice");
        assertEquals(2, heap.stats().growths(), "one cell doubled twice, so two growths");
        assertEquals(2, heap.peek());
        assertEquals(4, heap.size());
    }

    @Test
    void siftUpCarriesTheSmallestToTheRoot() {
        MinHeap heap = new MinHeap(8);
        heap.offer(9);
        heap.offer(7);
        heap.offer(5);
        heap.offer(1);
        assertEquals(1, heap.peek());
        assertEquals(4, heap.stats().siftsUp(), "seven and five swapped once each, and one walked two cells");
    }

    @Test
    void pollRestoresTheRootWithASiftDown() {
        MinHeap heap = new MinHeap(8);
        for (int value : new int[] {3, 1, 4, 1, 5}) {
            heap.offer(value);
        }
        assertEquals(1, heap.poll());
        assertEquals(1, heap.poll());
        assertEquals(3, heap.poll());
        assertEquals(4, heap.peek());
        assertEquals(3, heap.stats().siftsDown(), "three polls each sifted the last value down");
    }

    @Test
    void emptyPollsRefuse() {
        MinHeap min = new MinHeap(2);
        MaxHeap max = new MaxHeap(2);
        assertTrue(min.isEmpty());
        assertTrue(max.isEmpty());
        assertThrows(IllegalStateException.class, min::poll);
        assertThrows(IllegalStateException.class, max::poll);
        assertThrows(IllegalStateException.class, min::peek);
        assertThrows(IllegalStateException.class, max::peek);
    }

    @Test
    void capacityBelowOneIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new MinHeap(0));
        assertThrows(IllegalArgumentException.class, () -> new MaxHeap(0));
    }

    @Test
    void bothHeapsAnswerTheLibrary() {
        Random random = new Random(1605);
        for (int round = 0; round < 120; round++) {
            MinHeap min = new MinHeap(1 + random.nextInt(4));
            MaxHeap max = new MaxHeap(1 + random.nextInt(4));
            HeapOracle oracle = new HeapOracle();
            for (int step = 0; step < 40; step++) {
                int value = random.nextInt(500);
                assertTrue(min.offer(value));
                assertTrue(max.offer(value));
                oracle.offerMin(value);
                oracle.offerMax(value);
                assertEquals(oracle.peekMin(), min.peek(), "min root " + round);
                assertEquals(oracle.peekMax(), max.peek(), "max root " + round);
                assertEquals(oracle.sizeMin(), min.size());
                assertEquals(oracle.sizeMax(), max.size());
            }
            while (!min.isEmpty()) {
                assertEquals(oracle.pollMin(), min.poll(), "min order " + round);
                assertEquals(oracle.pollMax(), max.poll(), "max order " + round);
            }
        }
    }

    @Test
    void blockIsAHeapAndTheArrayHoldsEveryValue() {
        Random random = new Random(16051);
        MinHeap heap = new MinHeap(2);
        List<Integer> offered = new ArrayList<>();
        for (int step = 0; step < 200; step++) {
            int value = random.nextInt(1000);
            heap.offer(value);
            offered.add(value);
            int[] block = heap.toArray();
            assertEquals(offered.size(), block.length);
            for (int i = 1; i < block.length; i++) {
                assertTrue(block[(i - 1) / 2] <= block[i], "parent at " + i + " is no larger than its child");
            }
        }
        Collections.sort(offered);
        List<Integer> drained = new ArrayList<>();
        while (!heap.isEmpty()) {
            drained.add(heap.poll());
        }
        assertEquals(offered, drained);
        assertFalse(heap.stats().growths() < 1);
    }
}
