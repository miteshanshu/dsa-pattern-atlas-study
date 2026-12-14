package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class FractionalPracticeTest {

    @Test
    void thePracticeReadingsMatchTheOfficialExamples() {
        assertEquals(8, Q1710.maximumUnits(new int[][] {{1, 3}, {2, 2}, {3, 1}}, 4));
        assertEquals(91, Q1710.maximumUnits(
                new int[][] {{5, 10}, {2, 5}, {4, 7}, {3, 9}}, 10));
        assertEquals(4, Q1833.maxIceCream(new int[] {1, 3, 2, 4, 1}, 7));
        assertEquals(0, Q1833.maxIceCream(new int[] {10, 6, 8, 7, 7, 8}, 5));
        assertEquals(6, Q1833.maxIceCream(new int[] {1, 6, 3, 1, 2, 5}, 20));
    }

    @Test
    void theTruckMatchesTheSearchOnSmallLoads() {
        Random random = new Random(2106);
        for (int trial = 0; trial < 150; trial++) {
            int types = 1 + random.nextInt(3);
            int[][] boxTypes = new int[types][2];
            for (int i = 0; i < types; i++) {
                boxTypes[i][0] = 1 + random.nextInt(3);
                boxTypes[i][1] = 1 + random.nextInt(9);
            }
            int truckSize = random.nextInt(7);
            assertEquals(bruteUnits(boxTypes, truckSize), Q1710.maximumUnits(boxTypes, truckSize));
        }
    }

    @Test
    void theBarsMatchTheSearchOnSmallPrices() {
        Random random = new Random(2107);
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(8);
            int[] costs = new int[n];
            for (int i = 0; i < n; i++) {
                costs[i] = 1 + random.nextInt(9);
            }
            int coins = random.nextInt(20);
            assertEquals(bruteBars(costs, coins), Q1833.maxIceCream(costs, coins));
        }
    }

    @Test
    void anEmptyLoadAndAnEmptyPurseGiveNothing() {
        assertEquals(0, Q1710.maximumUnits(new int[][] {}, 5));
        assertEquals(0, Q1710.maximumUnits(new int[][] {{1, 3}}, 0));
        assertEquals(0, Q1833.maxIceCream(new int[] {}, 5));
        assertEquals(0, Q1833.maxIceCream(new int[] {5}, 4));
    }

    private static int bruteUnits(int[][] boxTypes, int truckSize) {
        return bestUnits(boxTypes, 0, truckSize);
    }

    private static int bestUnits(int[][] boxTypes, int at, int room) {
        if (at == boxTypes.length || room == 0) {
            return 0;
        }
        int best = 0;
        int most = Math.min(boxTypes[at][0], room);
        for (int take = 0; take <= most; take++) {
            best = Math.max(best, take * boxTypes[at][1] + bestUnits(boxTypes, at + 1, room - take));
        }
        return best;
    }

    private static int bruteBars(int[] costs, int coins) {
        int best = 0;
        for (int mask = 0; mask < (1 << costs.length); mask++) {
            int sum = 0;
            int count = 0;
            for (int i = 0; i < costs.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += costs[i];
                    count++;
                }
            }
            if (sum <= coins) {
                best = Math.max(best, count);
            }
        }
        return best;
    }
}
