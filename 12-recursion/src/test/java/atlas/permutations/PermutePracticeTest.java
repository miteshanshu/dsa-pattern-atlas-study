package atlas.permutations;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PermutePracticeTest {
    @Test
    void paritySwapsExamplesAndTheParityOrderOracle() {
        ParitySwaps p = new ParitySwaps();
        assertEquals(3412, p.largestInteger(1234));
        assertEquals(87655, p.largestInteger(65875));
        assertEquals(1, p.largestInteger(1));
        assertEquals(1_000_000_000, p.largestInteger(1_000_000_000));
        Random r = new Random(2231);
        for (int rep = 0; rep < 2000; rep++) {
            int digits = 1 + r.nextInt(rep % 20 == 0 ? 9 : 6);
            int num = 1;
            for (int i = 1; i < digits; i++) num = num * 10 + r.nextInt(10);
            assertEquals(PermuteOracle.largestByParityOrder(num), p.largestInteger(num), "num=" + num);
        }
        assertEquals(15, p.calls(1234));
    }

    @Test
    void letterTilesExamplesAndTheSetOracle() {
        LetterTiles t = new LetterTiles();
        assertEquals(8, t.numTilePossibilities("AAB"));
        assertEquals(188, t.numTilePossibilities("AAABBC"));
        assertEquals(1, t.numTilePossibilities("V"));
        Random r = new Random(1079);
        for (int rep = 0; rep < 500; rep++) {
            int n = 1 + r.nextInt(rep % 20 == 0 ? 7 : 5);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append((char) ('A' + r.nextInt(rep % 3 == 0 ? 2 : 4)));
            assertEquals(PermuteOracle.tilesBySet(sb.toString()), t.numTilePossibilities(sb.toString()), sb.toString());
        }
        assertEquals(13_699, t.numTilePossibilities("ABCDEFG"));
    }

    @Test
    void squarefulExamplesAndTheTwoOracles() {
        SquarefulArrays s = new SquarefulArrays();
        assertEquals(2, s.numSquarefulPerms(new int[] {1, 17, 8}));
        assertEquals(1, s.numSquarefulPerms(new int[] {2, 2, 2}));
        Random r = new Random(996);
        for (int rep = 0; rep < 500; rep++) {
            int n = 1 + r.nextInt(rep % 20 == 0 ? 8 : 6);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(rep % 2 == 0 ? 20 : 60);
            int want = PermuteOracle.squarefulBySet(a);
            assertEquals(want, s.numSquarefulPerms(a), java.util.Arrays.toString(a));
            assertEquals(want, PermuteOracle.squarefulByTable(a), java.util.Arrays.toString(a));
        }
        int[] twelve = new int[12];
        java.util.Arrays.fill(twelve, 2);
        assertEquals(1, s.numSquarefulPerms(twelve));
        int[] mixed = {0, 1, 3, 6, 10, 15, 21, 28, 36, 45, 55, 66};
        assertEquals((int) PermuteOracle.squarefulByTable(mixed), s.numSquarefulPerms(mixed));
    }
}
