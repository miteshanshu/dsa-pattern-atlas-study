package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class GasStationPracticeTest {

    @Test
    void theFirstGasStationExampleStartsAtThree() {
        assertEquals(3, Q134.canCompleteCircuit(new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 1, 2}));
    }

    @Test
    void theSecondGasStationExampleHasNoCircuit() {
        assertEquals(-1, Q134.canCompleteCircuit(new int[] {2, 3, 4}, new int[] {3, 4, 3}));
    }

    @Test
    void theFirstRefuelExampleNeedsNoStop() {
        assertEquals(0, Q871.minRefuelStops(1, 1, new int[][] {}));
    }

    @Test
    void theSecondRefuelExampleCannotStart() {
        assertEquals(-1, Q871.minRefuelStops(100, 1, new int[][] {{10, 100}}));
    }

    @Test
    void theThirdRefuelExampleTakesTwoStops() {
        assertEquals(2, Q871.minRefuelStops(100, 10,
                new int[][] {{10, 60}, {20, 30}, {30, 30}, {60, 40}}));
    }

    @Test
    void theRefuelMatchesASearch() {
        Random random = new Random(2111);
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(6);
            int[][] stations = new int[size][2];
            int position = 0;
            for (int i = 0; i < size; i++) {
                position += 1 + random.nextInt(10);
                stations[i][0] = position;
                stations[i][1] = 1 + random.nextInt(20);
            }
            int target = 1 + random.nextInt(60);
            int startFuel = 1 + random.nextInt(20);
            assertEquals(Q871.brute(target, startFuel, stations), Q871.minRefuelStops(target, startFuel, stations),
                    "refuel");
        }
    }
}
