package atlas.atheap;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Random;
import org.junit.jupiter.api.Test;

class HeapPracticeTest {

    @Test
    void giftsOfficialExamples() {
        Q2558 gifts = new Q2558();
        assertEquals(29L, gifts.pickGifts(new int[] {25, 64, 9, 4, 100}, 4));
        assertEquals(4L, gifts.pickGifts(new int[] {1, 1, 1, 1}, 4));
    }

    @Test
    void giftsMatchASlowSimulation() {
        Random random = new Random(2558);
        Q2558 gifts = new Q2558();
        for (int round = 0; round < 150; round++) {
            int n = 1 + random.nextInt(6);
            int[] piles = new int[n];
            for (int i = 0; i < n; i++) {
                piles[i] = 1 + random.nextInt(60);
            }
            int k = random.nextInt(10);
            assertEquals(slowGifts(piles.clone(), k), gifts.pickGifts(piles, k), "round " + round);
        }
    }

    private long slowGifts(int[] piles, int k) {
        for (int second = 0; second < k; second++) {
            int largest = 0;
            for (int i = 1; i < piles.length; i++) {
                if (piles[i] > piles[largest]) {
                    largest = i;
                }
            }
            piles[largest] = (int) Math.sqrt(piles[largest]);
        }
        long total = 0;
        for (int pile : piles) {
            total += pile;
        }
        return total;
    }

    @Test
    void buildingsOfficialExamples() {
        Q1642 climb = new Q1642();
        assertEquals(4, climb.furthestBuilding(new int[] {4, 2, 7, 6, 9, 14, 12}, 5, 1));
        assertEquals(7, climb.furthestBuilding(new int[] {4, 12, 2, 7, 3, 18, 20, 3, 19}, 10, 2));
        assertEquals(3, climb.furthestBuilding(new int[] {14, 3, 19, 3}, 17, 0));
    }

    @Test
    void buildingsMatchTheLadderBudgetCheck() {
        Random random = new Random(1642);
        Q1642 climb = new Q1642();
        for (int round = 0; round < 150; round++) {
            int n = 2 + random.nextInt(7);
            int[] heights = new int[n];
            heights[0] = random.nextInt(20);
            for (int i = 1; i < n; i++) {
                heights[i] = random.nextInt(20);
            }
            int bricks = random.nextInt(25);
            int ladders = random.nextInt(3);
            assertEquals(slowReach(heights, bricks, ladders), climb.furthestBuilding(heights, bricks, ladders), "round " + round);
        }
    }

    private int slowReach(int[] heights, int bricks, int ladders) {
        int reached = 0;
        for (int i = 0; i + 1 < heights.length; i++) {
            int climb = heights[i + 1] - heights[i];
            if (climb > 0) {
                List<Integer> climbs = new ArrayList<>();
                for (int j = 0; j <= i; j++) {
                    int step = heights[j + 1] - heights[j];
                    if (step > 0) {
                        climbs.add(step);
                    }
                }
                climbs.sort(Collections.reverseOrder());
                int paid = 0;
                for (int j = ladders; j < climbs.size(); j++) {
                    paid += climbs.get(j);
                }
                if (paid > bricks) {
                    return i;
                }
            }
            reached = i + 1;
        }
        return heights.length - 1;
    }

    @Test
    void libraryPriorityQueueAgreesOnOneFullDrain() {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        MinHeap heap = new MinHeap(3);
        int[] script = {17, 4, 23, 9, 1, 15, 8};
        for (int value : script) {
            queue.add(value);
            heap.offer(value);
        }
        for (int i = 0; i < script.length; i++) {
            assertEquals(queue.poll(), heap.poll());
        }
    }
}
