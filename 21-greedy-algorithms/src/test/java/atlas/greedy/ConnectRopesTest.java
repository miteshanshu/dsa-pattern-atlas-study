package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class ConnectRopesTest {

    @Test
    void theLessonCostsTwentyNine() {
        ConnectRopes.Run run = ConnectRopes.join(new int[] {4, 3, 2, 6});
        assertEquals(29, run.cost());
        assertEquals(3, run.steps());
        assertEquals(29, ConnectRopes.joinByQueues(new int[] {4, 3, 2, 6}).cost());
        assertEquals(29, ConnectRopes.brute(new int[] {4, 3, 2, 6}));
    }

    @Test
    void threeRopesCostNine() {
        assertEquals(9, ConnectRopes.join(new int[] {1, 2, 3}).cost());
        assertEquals(9, ConnectRopes.joinByQueues(new int[] {1, 2, 3}).cost());
        assertEquals(9, ConnectRopes.brute(new int[] {1, 2, 3}));
    }

    @Test
    void oneRopeCostsNothing() {
        assertEquals(0, ConnectRopes.join(new int[] {5}).cost());
        assertEquals(0, ConnectRopes.join(new int[] {5}).steps());
        assertEquals(0, ConnectRopes.joinByQueues(new int[] {5}).cost());
    }

    @Test
    void noRopesCostNothing() {
        assertEquals(0, ConnectRopes.join(new int[] {}).cost());
        assertEquals(0, ConnectRopes.joinByQueues(new int[] {}).cost());
    }

    @Test
    void equalRopesCostForty() {
        assertEquals(40, ConnectRopes.join(new int[] {5, 5, 5, 5}).cost());
        assertEquals(40, ConnectRopes.joinByQueues(new int[] {5, 5, 5, 5}).cost());
        assertEquals(40, ConnectRopes.brute(new int[] {5, 5, 5, 5}));
    }

    @Test
    void twoRopesCostTheirSum() {
        assertEquals(7, ConnectRopes.join(new int[] {3, 4}).cost());
        assertEquals(1, ConnectRopes.join(new int[] {3, 4}).steps());
    }

    @Test
    void theQueuesAgreeWithTheHeap() {
        Random random = new Random(2114);
        for (int trial = 0; trial < 300; trial++) {
            int size = random.nextInt(9) + 1;
            int[] ropes = new int[size];
            for (int i = 0; i < size; i++) {
                ropes[i] = random.nextInt(50) + 1;
            }
            assertEquals(ConnectRopes.join(ropes).cost(), ConnectRopes.joinByQueues(ropes).cost(), "size " + size);
        }
    }

    @Test
    void theHeapAgreesWithTheSearch() {
        Random random = new Random(2115);
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(6) + 2;
            int[] ropes = new int[size];
            for (int i = 0; i < size; i++) {
                ropes[i] = random.nextInt(30) + 1;
            }
            assertEquals(ConnectRopes.brute(ropes), ConnectRopes.join(ropes).cost(), "size " + size);
        }
    }

    @Test
    void aHundredRopesTakeNinetyNineJoins() {
        Random random = new Random(2114);
        int[] ropes = new int[100];
        for (int i = 0; i < 100; i++) {
            ropes[i] = random.nextInt(40) + 1;
        }
        assertEquals(99, ConnectRopes.join(ropes).steps());
        assertEquals(ConnectRopes.join(ropes).cost(), ConnectRopes.joinByQueues(ropes).cost());
    }

    @Test
    void theRopesAreNotModified() {
        int[] ropes = {6, 2, 4};
        int[] copy = ropes.clone();
        ConnectRopes.join(ropes);
        ConnectRopes.joinByQueues(ropes);
        assertArrayEquals(copy, ropes);
    }

    @Test
    void theStepsAreOneFewerThanTheRopes() {
        assertEquals(2, ConnectRopes.join(new int[] {1, 2, 3}).steps());
        assertEquals(5, ConnectRopes.join(new int[] {1, 2, 3, 4, 5, 6}).steps());
    }

    @Test
    void aLongRopeStaysOutOfTheEarlyJoins() {
        int cost = ConnectRopes.join(new int[] {1, 1, 1, 1, 100}).cost();
        assertEquals(ConnectRopes.brute(new int[] {1, 1, 1, 1, 100}), cost);
        assertEquals(112, cost);
    }

    @Test
    void oneShortRopeAndOneLongRopeCostTheirSum() {
        assertEquals(101, ConnectRopes.join(new int[] {1, 100}).cost());
    }
}
