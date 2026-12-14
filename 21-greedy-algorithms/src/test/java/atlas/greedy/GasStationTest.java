package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class GasStationTest {

    private static final int[] LESSON_GAS = {1, 2, 3, 4, 5};
    private static final int[] LESSON_COST = {3, 4, 5, 1, 2};

    @Test
    void theLessonStartsAtStationThree() {
        GasStation.Run run = GasStation.start(LESSON_GAS, LESSON_COST);
        assertEquals(3, run.start());
        assertEquals(3, run.restarts());
        assertEquals(5, run.steps());
        assertEquals(3, GasStation.brute(LESSON_GAS, LESSON_COST));
    }

    @Test
    void noCircuitIsMinusOne() {
        GasStation.Run run = GasStation.start(new int[] {2, 3, 4}, new int[] {3, 4, 3});
        assertEquals(-1, run.start());
        assertEquals(2, run.restarts());
        assertEquals(3, run.steps());
        assertEquals(-1, GasStation.brute(new int[] {2, 3, 4}, new int[] {3, 4, 3}));
    }

    @Test
    void oneStation() {
        assertEquals(0, GasStation.start(new int[] {5}, new int[] {4}).start());
        assertEquals(-1, GasStation.start(new int[] {3}, new int[] {4}).start());
    }

    @Test
    void theBalancesWalkTheCircuitFromTheStart() {
        int[] balances = GasStation.balances(LESSON_GAS, LESSON_COST, 3);
        assertEquals(5, balances.length);
        assertEquals(3, balances[0]);
        assertEquals(6, balances[1]);
        assertEquals(4, balances[2]);
        assertEquals(2, balances[3]);
        assertEquals(0, balances[4]);
    }

    @Test
    void theAnswerNeverGoesNegativeOnItsOwnCircuit() {
        Random random = new Random(2109);
        for (int trial = 0; trial < 200; trial++) {
            int size = 1 + random.nextInt(8);
            int[] gas = new int[size];
            int[] cost = new int[size];
            for (int i = 0; i < size; i++) {
                gas[i] = random.nextInt(8);
                cost[i] = random.nextInt(8);
            }
            int start = GasStation.start(gas, cost).start();
            if (start >= 0) {
                for (int balance : GasStation.balances(gas, cost, start)) {
                    assertTrue(balance >= 0, "balance");
                }
            }
        }
    }

    @Test
    void theRestartMatchesASearchOnRandomCircuits() {
        Random random = new Random(2110);
        for (int trial = 0; trial < 300; trial++) {
            int size = 1 + random.nextInt(9);
            int[] gas = new int[size];
            int[] cost = new int[size];
            for (int i = 0; i < size; i++) {
                gas[i] = random.nextInt(10);
                cost[i] = random.nextInt(10);
            }
            assertEquals(GasStation.brute(gas, cost), GasStation.start(gas, cost).start(), "search");
        }
    }

    @Test
    void aThousandStationsStartAtFiveHundred() {
        Random random = new Random(2109);
        int[] gas = new int[1000];
        int[] cost = new int[1000];
        for (int i = 0; i < gas.length; i++) {
            gas[i] = random.nextInt(20);
            cost[i] = random.nextInt(20);
        }
        gas[500] += 2000;
        GasStation.Run run = GasStation.start(gas, cost);
        assertEquals(500, run.start());
        assertEquals(49, run.restarts());
        assertEquals(1000, run.steps());
        assertEquals(500, GasStation.brute(gas, cost));
    }
}
