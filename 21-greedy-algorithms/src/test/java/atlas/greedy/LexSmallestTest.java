package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class LexSmallestTest {

    @Test
    void theLessonBuildsAay() {
        assertEquals("aay", LexSmallest.numericValue(3, 27));
        assertEquals("aay", LexSmallest.numericValueByFeasibility(3, 27));
        assertEquals("aay", LexSmallest.brute(3, 27));
    }

    @Test
    void theSmallestPossibleSumIsAllOnes() {
        assertEquals("aaaaa", LexSmallest.numericValue(5, 5));
        assertEquals("aaaaa", LexSmallest.numericValueByFeasibility(5, 5));
    }

    @Test
    void theLargestPossibleSumIsAllZeds() {
        assertEquals("zz", LexSmallest.numericValue(2, 52));
        assertEquals("zz", LexSmallest.numericValueByFeasibility(2, 52));
    }

    @Test
    void oneLetterTakesItsOwnValue() {
        assertEquals("z", LexSmallest.numericValue(1, 26));
        assertEquals("a", LexSmallest.numericValue(1, 1));
    }

    @Test
    void theTwoReadingsAgreeOnRandomCases() {
        Random random = new Random(2122);
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(6);
            int k = n + random.nextInt(n * 25 + 1);
            assertEquals(LexSmallest.numericValue(n, k), LexSmallest.numericValueByFeasibility(n, k), n + "/" + k);
        }
    }

    @Test
    void theSearchAgreesOnEveryShortCase() {
        for (int n = 1; n <= 3; n++) {
            for (int k = n; k <= n * 26; k++) {
                assertEquals(LexSmallest.brute(n, k), LexSmallest.numericValue(n, k), n + "/" + k);
            }
        }
    }

    @Test
    void everyBuiltStringHasTheRightLengthAndSum() {
        Random random = new Random(2122);
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(9);
            int k = n + random.nextInt(n * 25 + 1);
            String made = LexSmallest.numericValue(n, k);
            assertEquals(n, made.length());
            int sum = 0;
            for (int i = 0; i < made.length(); i++) {
                sum += made.charAt(i) - 'a' + 1;
            }
            assertEquals(k, sum);
        }
    }

    @Test
    void aLongStringIsBuiltOneLetterAtATime() {
        String made = LexSmallest.numericValue(100, 1300);
        assertEquals(100, made.length());
        assertEquals('a', made.charAt(0));
        assertEquals('z', made.charAt(99));
    }

    @Test
    void theSmallestStringIsNeverLargerThanAnyOtherFeasibleOne() {
        Random random = new Random(2122);
        for (int trial = 0; trial < 50; trial++) {
            int n = 1 + random.nextInt(4);
            int k = n + random.nextInt(n * 10 + 1);
            String built = LexSmallest.numericValue(n, k);
            for (int other = 0; other < 200; other++) {
                String candidate = randomFeasible(n, k, random);
                if (candidate != null) {
                    assertTrue(built.compareTo(candidate) <= 0, built + " vs " + candidate);
                }
            }
        }
    }

    @Test
    void aStringWithTheSmallestSumCannotBeImproved() {
        assertEquals("aaa", LexSmallest.numericValue(3, 3));
        assertEquals("aaa", LexSmallest.numericValueByFeasibility(3, 3));
    }

    @Test
    void theFirstLetterIsNeverAboveTheRest() {
        String made = LexSmallest.numericValue(4, 40);
        assertEquals('a', made.charAt(0));
        assertEquals("aalz", made);
        assertEquals(made, LexSmallest.numericValueByFeasibility(4, 40));
    }

    private static String randomFeasible(int n, int k, Random random) {
        StringBuilder out = new StringBuilder();
        int rest = k;
        for (int i = 0; i < n; i++) {
            int remaining = n - i - 1;
            int low = Math.max(1, rest - remaining * 26);
            int high = Math.min(26, rest - remaining);
            if (low > high) {
                return null;
            }
            int value = low + random.nextInt(high - low + 1);
            out.append((char) ('a' + value - 1));
            rest -= value;
        }
        return rest == 0 ? out.toString() : null;
    }
}
