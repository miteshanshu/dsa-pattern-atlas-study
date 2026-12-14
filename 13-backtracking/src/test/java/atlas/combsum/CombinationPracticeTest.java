package atlas.combsum;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class CombinationPracticeTest {
    private static String sortedText(List<List<Integer>> lists) {
        List<String> parts = new ArrayList<>();
        for (List<Integer> one : lists) {
            parts.add(one.toString());
        }
        java.util.Collections.sort(parts);
        return parts.toString();
    }

    @Test
    void officialExamplesOf1518() {
        assertEquals(13, WaterBottles.numWaterBottles(9, 3));
        assertEquals(19, WaterBottles.numWaterBottles(15, 4));
    }

    @Test
    void randomBottlesAgainstTheOneAtATimeSimulation() {
        Random random = new Random(2062);
        for (int round = 0; round < 200; round++) {
            int bottles = 1 + random.nextInt(60);
            int exchange = 2 + random.nextInt(8);
            assertEquals(ComboOracle.waterBottlesLiteral(bottles, exchange), WaterBottles.numWaterBottles(bottles, exchange));
        }
    }

    @Test
    void officialExamplesOf77() {
        assertEquals(List.of(List.of(1, 2), List.of(1, 3), List.of(1, 4), List.of(2, 3), List.of(2, 4), List.of(3, 4)), Combinations.combine(4, 2));
        assertEquals(List.of(List.of(1)), Combinations.combine(1, 1));
    }

    @Test
    void randomCombinationsAgainstTheMask() {
        Random random = new Random(3062);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(10);
            int k = 1 + random.nextInt(n);
            assertEquals(sortedText(ComboOracle.combinationsByMask(n, k)), sortedText(Combinations.combine(n, k)), n + " " + k);
        }
    }

    @Test
    void officialExamplesOf902() {
        assertEquals(20, DigitSetNumbers.atMostNGivenDigitSet(new String[] {"1", "3", "5", "7"}, 100));
        assertEquals(29523, DigitSetNumbers.atMostNGivenDigitSet(new String[] {"1", "4", "9"}, 1000000000));
        assertEquals(1, DigitSetNumbers.atMostNGivenDigitSet(new String[] {"7"}, 8));
    }

    @Test
    void randomDigitSetsAgainstTheLoop() {
        Random random = new Random(4062);
        for (int round = 0; round < 200; round++) {
            List<String> digits = new ArrayList<>();
            for (int d = 1; d <= 9; d++) {
                if (random.nextBoolean()) {
                    digits.add(Integer.toString(d));
                }
            }
            if (digits.isEmpty()) {
                digits.add("1");
            }
            int n = 1 + random.nextInt(5000);
            String[] set = digits.toArray(new String[0]);
            assertEquals(ComboOracle.digitSetByLoop(set, n), DigitSetNumbers.atMostNGivenDigitSet(set, n), String.join("", digits) + " " + n);
        }
    }
}
