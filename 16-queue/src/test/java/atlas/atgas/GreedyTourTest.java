package atlas.atgas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GreedyTourTest {

    private static Tour lesson() {
        return new Tour(new int[] {4, 6, 7, 4}, new int[] {6, 5, 3, 5});
    }

    /** Walks the whole ring from one start and says whether the tank never runs dry. */
    private static boolean completes(Tour tour, int start) {
        int stops = tour.stops();
        int tank = 0;
        for (int step = 0; step < stops; step++) {
            int stop = (start + step) % stops;
            tank += tour.net(stop);
            if (tank < 0) {
                return false;
            }
        }
        return true;
    }

    @Test
    @DisplayName("both forms find the same start on the lesson")
    void lessonAgrees() {
        Tour tour = lesson();
        TourResult greedy = GreedyTour.from(tour, new TourStats());
        TourResult simulated = SimulatedTour.from(tour, new TourStats());
        assertEquals(1, greedy.start());
        assertEquals(1, simulated.start());
        assertTrue(completes(tour, 1));
        assertFalse(completes(tour, 0));
    }

    @Test
    @DisplayName("the greedy pass reads two starts, four steps and one reset")
    void greedyCounters() {
        TourStats stats = new TourStats();
        GreedyTour.from(lesson(), stats);
        assertEquals("starts 2 steps 4 resets 1 offers 0 polls 0 peak 0", stats.toString());
    }

    @Test
    @DisplayName("the queue form offers five stops, drops one and peaks at the whole ring")
    void simulatedCounters() {
        TourStats stats = new TourStats();
        SimulatedTour.from(lesson(), stats);
        assertEquals("starts 1 steps 1 resets 1 offers 5 polls 1 peak 4", stats.toString());
    }

    @Test
    @DisplayName("a single stop answers itself when its petrol pays for its own leg")
    void singleStop() {
        assertEquals(0, GreedyTour.from(new Tour(new int[] {1}, new int[] {1}), new TourStats()).start());
        assertEquals(0, SimulatedTour.from(new Tour(new int[] {1}, new int[] {1}), new TourStats()).start());
        assertEquals(-1, GreedyTour.from(new Tour(new int[] {0}, new int[] {1}), new TourStats()).start());
        assertEquals(-1, SimulatedTour.from(new Tour(new int[] {0}, new int[] {1}), new TourStats()).start());
    }

    @Test
    @DisplayName("a ring that cannot pay for itself has no start in either form")
    void blockedRing() {
        Tour blocked = new Tour(new int[] {2, 3, 4}, new int[] {3, 4, 3});
        TourResult greedy = GreedyTour.from(blocked, new TourStats());
        TourResult simulated = SimulatedTour.from(blocked, new TourStats());
        assertFalse(greedy.found());
        assertFalse(simulated.found());
        assertEquals(-1, greedy.start());
        assertEquals(-1, simulated.start());
    }

    @Test
    @DisplayName("a ring where every stop breaks even starts at the first stop")
    void flatRing() {
        Tour flat = new Tour(new int[] {1, 1, 1}, new int[] {1, 1, 1});
        assertEquals(0, GreedyTour.from(flat, new TourStats()).start());
        assertEquals(0, SimulatedTour.from(flat, new TourStats()).start());
    }

    @Test
    @DisplayName("two stops that pay for each other start at the second one")
    void twoStops() {
        Tour two = new Tour(new int[] {2, 3}, new int[] {3, 2});
        assertEquals(1, GreedyTour.from(two, new TourStats()).start());
        assertEquals(1, SimulatedTour.from(two, new TourStats()).start());
    }

    @Test
    @DisplayName("both forms agree on a thousand random rings, and a found start always completes")
    void randomRings() {
        Random random = new Random(1619);
        for (int trial = 0; trial < 1000; trial++) {
            int stops = 1 + random.nextInt(8);
            int[] petrol = new int[stops];
            int[] cost = new int[stops];
            for (int stop = 0; stop < stops; stop++) {
                petrol[stop] = random.nextInt(7);
                cost[stop] = random.nextInt(7);
            }
            Tour tour = new Tour(petrol, cost);
            TourResult greedy = GreedyTour.from(tour, new TourStats());
            TourResult simulated = SimulatedTour.from(tour, new TourStats());
            assertEquals(greedy.start(), simulated.start(), "trial " + trial);
            if (greedy.found()) {
                assertTrue(completes(tour, greedy.start()), "trial " + trial);
            } else {
                for (int start = 0; start < stops; start++) {
                    assertFalse(completes(tour, start), "trial " + trial + " start " + start);
                }
            }
        }
    }

    @Test
    @DisplayName("a ring of no stops, a mismatched ring and a negative number are refused")
    void tourRefusals() {
        assertThrows(IllegalArgumentException.class, () -> new Tour(null, new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> new Tour(new int[] {1}, null));
        assertThrows(IllegalArgumentException.class, () -> new Tour(new int[0], new int[0]));
        assertThrows(IllegalArgumentException.class, () -> new Tour(new int[] {1, 2}, new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> new Tour(new int[] {-1}, new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> new Tour(new int[] {1}, new int[] {-1}));
        Tour tour = lesson();
        assertThrows(IllegalArgumentException.class, () -> tour.petrol(4));
        assertThrows(IllegalArgumentException.class, () -> tour.cost(-1));
        assertThrows(IllegalArgumentException.class, () -> tour.net(9));
    }

    @Test
    @DisplayName("a null tour and a null counter are refused by both forms")
    void argumentRefusals() {
        assertThrows(IllegalArgumentException.class, () -> GreedyTour.from(null, new TourStats()));
        assertThrows(IllegalArgumentException.class, () -> GreedyTour.from(lesson(), null));
        assertThrows(IllegalArgumentException.class, () -> SimulatedTour.from(null, new TourStats()));
        assertThrows(IllegalArgumentException.class, () -> SimulatedTour.from(lesson(), null));
    }

    @Test
    @DisplayName("the queue grows past its first size and refuses a poll when empty")
    void queueBehaviour() {
        TourQueue queue = new TourQueue();
        assertTrue(queue.isEmpty());
        assertThrows(IllegalStateException.class, queue::poll);
        assertThrows(IllegalStateException.class, queue::peek);
        for (int stop = 0; stop < 20; stop++) {
            queue.offer(stop);
        }
        assertEquals(20, queue.size());
        assertEquals(20, queue.peak());
        assertEquals(0, queue.peek());
        assertEquals(0, queue.poll());
        assertEquals(1, queue.peek());
        assertEquals(19, queue.size());
        assertEquals(20, queue.offers());
        assertEquals(1, queue.polls());
    }
}
