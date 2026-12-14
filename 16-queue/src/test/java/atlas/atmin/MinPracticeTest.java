package atlas.atmin;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MinPracticeTest {

    @Test
    void scoresFirstExample() {
        assertEquals(0, new Q1984().minimumDifference(new int[] {90}, 1));
    }

    @Test
    void scoresSecondExample() {
        assertEquals(2, new Q1984().minimumDifference(new int[] {9, 4, 1, 7}, 2));
    }

    @Test
    void scoresWholeArrayAndDuplicates() {
        Q1984 scores = new Q1984();
        assertEquals(3, scores.minimumDifference(new int[] {1, 2, 3, 4}, 4));
        assertEquals(0, scores.minimumDifference(new int[] {5, 5, 5}, 2));
        assertEquals(3, scores.minimumDifference(new int[] {4, 1}, 2));
    }

    @Test
    void recolorsFirstExample() {
        assertEquals(3, new Q2379().minimumRecolors("WBBWWBBWBW", 7));
    }

    @Test
    void recolorsSecondExample() {
        assertEquals(0, new Q2379().minimumRecolors("WBWBBBW", 2));
    }

    @Test
    void recolorsShortAndAllWhite() {
        Q2379 blocks = new Q2379();
        assertEquals(1, blocks.minimumRecolors("WWW", 1));
        assertEquals(0, blocks.minimumRecolors("BBB", 2));
        assertEquals(3, blocks.minimumRecolors("WWW", 3));
        assertEquals(1, blocks.minimumRecolors("WBWBW", 3));
    }
}
