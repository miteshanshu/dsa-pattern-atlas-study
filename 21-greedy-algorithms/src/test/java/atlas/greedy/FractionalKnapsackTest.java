package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class FractionalKnapsackTest {

    private static final int[][] LESSON = {{10, 60}, {20, 100}, {30, 120}};

    @Test
    void theLessonItemsFillFiftyWithTwoHundredAndForty() {
        assertEquals(240.0, FractionalKnapsack.byRatio(LESSON, 50).value(), 1e-9);
        assertEquals(3, FractionalKnapsack.byRatio(LESSON, 50).steps());
    }

    @Test
    void takingTheItemsWholeLeavesCapacityUnused() {
        assertEquals(160.0, FractionalKnapsack.wholeOnly(LESSON, 50).value(), 1e-9);
    }

    @Test
    void theOrderOfTheListDoesNotChangeTheValue() {
        int[][] shuffled = {{30, 120}, {10, 60}, {20, 100}};
        assertEquals(FractionalKnapsack.byRatio(LESSON, 50).value(),
                FractionalKnapsack.byRatio(shuffled, 50).value(), 1e-9);
    }

    @Test
    void aPartOfOneItemIsTakenWhenItDoesNotFit() {
        assertEquals(5.0, FractionalKnapsack.byRatio(new int[][] {{4, 10}}, 2).value(), 1e-9);
        assertEquals(2.5, FractionalKnapsack.byRatio(new int[][] {{4, 10}}, 1).value(), 1e-9);
    }

    @Test
    void nothingFitsIntoNothing() {
        assertEquals(0.0, FractionalKnapsack.byRatio(LESSON, 0).value(), 1e-9);
        assertEquals(0.0, FractionalKnapsack.byRatio(new int[][] {}, 10).value(), 1e-9);
        assertEquals(0.0, FractionalKnapsack.wholeOnly(LESSON, 0).value(), 1e-9);
    }

    @Test
    void theRatioOrderIsNotTheValueOrderOrTheWeightOrder() {
        int[][] items = {{1, 5}, {10, 30}, {4, 16}};
        assertEquals(21.0, FractionalKnapsack.byRatio(items, 5).value(), 1e-9);
        assertEquals(36.0, FractionalKnapsack.byRatio(items, 10).value(), 1e-9);
        assertEquals(21.0, FractionalKnapsack.wholeOnly(items, 10).value(), 1e-9);
    }

    @Test
    void theReadingMatchesTheSearchOnRandomItems() {
        Random random = new Random(2104);
        for (int trial = 0; trial < 200; trial++) {
            int[][] items = randomItems(random, 1 + random.nextInt(7), 12, 40);
            int capacity = random.nextInt(25);
            assertEquals(FractionalKnapsack.bruteFractional(items, capacity),
                    FractionalKnapsack.byRatio(items, capacity).value(), 1e-6);
            assertEquals(true, FractionalKnapsack.wholeOnly(items, capacity).value()
                    <= FractionalKnapsack.bruteWholeOnly(items, capacity) + 1e-9);
        }
    }


    @Test
    void wholeItemsCanLeaveTheBestAnswerBehind() {
        assertEquals(160.0, FractionalKnapsack.wholeOnly(LESSON, 50).value(), 1e-9);
        assertEquals(220.0, FractionalKnapsack.bruteWholeOnly(LESSON, 50), 1e-9);
    }

    @Test
    void theReadingStopsWhenTheCapacityRunsOut() {
        Random random = new Random(2105);
        int[][] many = randomItems(random, 400, 50, 500);
        int steps = FractionalKnapsack.byRatio(many, 500).steps();
        assertEquals(true, steps <= 400);
    }

    private static int[][] randomItems(Random random, int n, int weight, int value) {
        int[][] items = new int[n][2];
        for (int i = 0; i < n; i++) {
            items[i][0] = 1 + random.nextInt(weight);
            items[i][1] = 1 + random.nextInt(value);
        }
        return items;
    }
}
