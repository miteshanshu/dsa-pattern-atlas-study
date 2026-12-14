package atlas.states;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class StatesPracticeTest {
    @Test
    void generatedArrayExamplesAndEveryNUpToTheLimit() {
        GeneratedArrayMax g = new GeneratedArrayMax();
        assertEquals(3, g.getMaximumGenerated(7));
        assertEquals(1, g.getMaximumGenerated(2));
        assertEquals(2, g.getMaximumGenerated(3));
        assertEquals(0, g.getMaximumGenerated(0));
        assertEquals(1, g.getMaximumGenerated(1));
        for (int n = 0; n <= 100; n++) assertEquals(StatesOracle.generatedMaxByLoop(n), g.getMaximumGenerated(n), "n=" + n);
    }

    private static List<List<Integer>> triangle(Random r, int rows, int bound) {
        List<List<Integer>> t = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) row.add(r.nextInt(2 * bound + 1) - bound);
            t.add(row);
        }
        return t;
    }

    @Test
    void triangleExamplesAndEveryPathOracle() {
        TriangleMinPath s = new TriangleMinPath();
        assertEquals(11, s.minimumTotal(List.of(List.of(2), List.of(3, 4), List.of(6, 5, 7), List.of(4, 1, 8, 3))));
        assertEquals(-10, s.minimumTotal(List.of(List.of(-10))));
        Random r = new Random(120);
        for (int rep = 0; rep < 800; rep++) {
            List<List<Integer>> t = triangle(r, 1 + r.nextInt(12), 10_000);
            assertEquals(StatesOracle.triangleByEveryPath(t), s.minimumTotal(t));
        }
    }

    @Test
    void triangleAtTheStatedLimitOfTwoHundredRows() {
        TriangleMinPath s = new TriangleMinPath();
        List<List<Integer>> low = new ArrayList<>();
        List<List<Integer>> edge = new ArrayList<>();
        for (int i = 0; i < 200; i++) {
            List<Integer> a = new ArrayList<>();
            List<Integer> b = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                a.add(-10_000);
                b.add(j == 0 ? 0 : 10_000);
            }
            low.add(a);
            edge.add(b);
        }
        assertEquals(-2_000_000, s.minimumTotal(low));
        assertEquals(0, s.minimumTotal(edge));
    }

    @Test
    void balloonExamplesAndEveryOrderOracle() {
        BurstBalloons s = new BurstBalloons();
        assertEquals(167, s.maxCoins(new int[] {3, 1, 5, 8}));
        assertEquals(10, s.maxCoins(new int[] {1, 5}));
        assertEquals(7, s.maxCoins(new int[] {7}));
        assertEquals(0, s.maxCoins(new int[] {0, 0, 0}));
        Random r = new Random(312);
        for (int rep = 0; rep < 800; rep++) {
            int[] a = new int[1 + r.nextInt(7)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(101);
            assertEquals(StatesOracle.balloonsByEveryOrder(a), s.maxCoins(a));
        }
    }

    @Test
    void balloonsAtTheStatedLimitOfThreeHundred() {
        BurstBalloons s = new BurstBalloons();
        int[] hundreds = new int[300];
        int[] ones = new int[300];
        java.util.Arrays.fill(hundreds, 100);
        java.util.Arrays.fill(ones, 1);
        assertEquals(300, s.maxCoins(ones));
        assertEquals(StatesOracle.balloonsBottomUp(hundreds), s.maxCoins(hundreds));
        Random r = new Random(300);
        int[] mixed = new int[300];
        for (int i = 0; i < 300; i++) mixed[i] = r.nextInt(101);
        assertEquals(StatesOracle.balloonsBottomUp(mixed), s.maxCoins(mixed));
    }
}
