package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class CandyTest {

    @Test
    void theLessonNeedsFiveSweets() {
        Candy.Run run = Candy.minimum(new int[] {1, 0, 2});
        assertEquals(5, run.total());
        assertArrayEquals(new int[] {2, 1, 2}, run.sweets());
        assertEquals(4, run.steps());
        assertEquals(5, Candy.brute(new int[] {1, 0, 2}));
    }

    @Test
    void aLevelPairNeedsFour() {
        Candy.Run run = Candy.minimum(new int[] {1, 2, 2});
        assertEquals(4, run.total());
        assertArrayEquals(new int[] {1, 2, 1}, run.sweets());
        assertEquals(4, Candy.brute(new int[] {1, 2, 2}));
    }

    @Test
    void aPeakIsPushedFromBothSides() {
        int[] ratings = {1, 3, 4, 5, 2};
        assertArrayEquals(new int[] {1, 2, 3, 4, 1}, Candy.fromTheLeft(ratings));
        assertArrayEquals(new int[] {1, 1, 1, 2, 1}, Candy.fromTheRight(ratings));
        assertEquals(11, Candy.minimum(ratings).total());
        assertEquals(11, Candy.brute(ratings));
    }

    @Test
    void oneChildNeedsOneSweet() {
        assertEquals(1, Candy.minimum(new int[] {7}).total());
        assertEquals(1, Candy.brute(new int[] {7}));
        assertEquals(0, Candy.brute(new int[] {}));
    }

    @Test
    void theTwoPassesMatchASearch() {
        Random random = new Random(2110);
        for (int trial = 0; trial < 200; trial++) {
            int[] ratings = new int[1 + random.nextInt(7)];
            for (int i = 0; i < ratings.length; i++) {
                ratings[i] = random.nextInt(5);
            }
            assertEquals(Candy.brute(ratings), Candy.minimum(ratings).total(), "search");
        }
    }

    @Test
    void eachChildGetsTheLargerOfTheTwoBounds() {
        Random random = new Random(2111);
        for (int trial = 0; trial < 200; trial++) {
            int[] ratings = new int[1 + random.nextInt(8)];
            for (int i = 0; i < ratings.length; i++) {
                ratings[i] = random.nextInt(6);
            }
            int[] left = Candy.fromTheLeft(ratings);
            int[] right = Candy.fromTheRight(ratings);
            int[] sweets = Candy.minimum(ratings).sweets();
            for (int i = 0; i < ratings.length; i++) {
                assertEquals(Math.max(left[i], right[i]), sweets[i], "bound");
            }
        }
    }

    @Test
    void aThousandChildrenTakeTwoThousandAndNineteen() {
        Random random = new Random(2110);
        for (int i = 0; i < 60; i++) {
            random.nextInt(5);
        }
        int[] ratings = new int[1000];
        for (int i = 0; i < ratings.length; i++) {
            ratings[i] = random.nextInt(1000);
        }
        Candy.Run run = Candy.minimum(ratings);
        assertEquals(2019, run.total());
        assertEquals(1998, run.steps());
    }
}
