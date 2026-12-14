package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** The eleventh row's practice: the third maximum, and the first later price not above. */
class PredecessorPracticeTest {

    @Test
    void theOfficialExamplesOfThirdMax() {
        assertEquals(1, Q414.thirdMax(new int[] {3, 2, 1}));
        assertEquals(2, Q414.thirdMax(new int[] {1, 2}));
        assertEquals(1, Q414.thirdMax(new int[] {2, 2, 3, 1}));
    }

    @Test
    void fewerThanThreeDistinctValuesGivesTheLargest() {
        assertEquals(1, Q414.thirdMax(new int[] {1}));
        assertEquals(2, Q414.thirdMax(new int[] {2, 2}));
        assertEquals(3, Q414.thirdMax(new int[] {3, 3, 3, 2, 2}));
        assertEquals(Integer.MIN_VALUE, Q414.thirdMax(new int[] {Integer.MIN_VALUE, 1, 2}));
    }

    @Test
    void theThirdMaximumAgreesWithASortedDistinctList() {
        Random random = new Random(414);
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(12);
            int[] nums = new int[size];
            for (int i = 0; i < size; i++) {
                nums[i] = random.nextInt(9) - 3;
            }
            List<Integer> distinct = new ArrayList<>();
            for (int value : nums) {
                if (!distinct.contains(value)) {
                    distinct.add(value);
                }
            }
            Collections.sort(distinct);
            int expected = distinct.size() >= 3 ? distinct.get(distinct.size() - 3) : distinct.get(distinct.size() - 1);
            assertEquals(expected, Q414.thirdMax(nums), Arrays.toString(nums));
        }
    }

    @Test
    void theOfficialExamplesOfFinalPrices() {
        assertArrayEquals(new int[] {4, 2, 4, 2, 3}, Q1475.finalPrices(new int[] {8, 4, 6, 2, 3}));
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, Q1475.finalPrices(new int[] {1, 2, 3, 4, 5}));
        assertArrayEquals(new int[] {9, 0, 1, 6}, Q1475.finalPrices(new int[] {10, 1, 1, 6}));
    }

    @Test
    void theDiscountIsTheFirstLaterPriceNotAbove() {
        Random random = new Random(1475);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(8);
            int[] prices = new int[size];
            for (int i = 0; i < size; i++) {
                prices[i] = 1 + random.nextInt(10);
            }
            int[] expected = prices.clone();
            for (int i = 0; i < prices.length; i++) {
                for (int j = i + 1; j < prices.length; j++) {
                    if (prices[j] <= prices[i]) {
                        expected[i] = prices[i] - prices[j];
                        break;
                    }
                }
            }
            assertArrayEquals(expected, Q1475.finalPrices(prices), Arrays.toString(prices));
        }
    }

    @Test
    void aSinglePriceAndAnEmptyShop() {
        assertArrayEquals(new int[] {5}, Q1475.finalPrices(new int[] {5}));
        assertArrayEquals(new int[] {}, Q1475.finalPrices(new int[] {}));
        assertArrayEquals(new int[] {0, 1}, Q1475.finalPrices(new int[] {1, 1}));
    }

    @Test
    void aPriceEqualToOneBelowIsItsOwnDiscount() {
        assertArrayEquals(new int[] {2, 2, 1}, Q1475.finalPrices(new int[] {5, 3, 1}));
        assertArrayEquals(new int[] {1, 2, 3}, Q1475.finalPrices(new int[] {3, 2, 3}));
    }
}
