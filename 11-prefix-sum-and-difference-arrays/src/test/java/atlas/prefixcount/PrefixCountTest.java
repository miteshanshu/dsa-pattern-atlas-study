package atlas.prefixcount;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefixCountTest {
    private static String randomString(Random rnd, int n, String alphabet) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(alphabet.charAt(rnd.nextInt(alphabet.length())));
        return sb.toString();
    }

    @Test
    void lessonPrefixMatchesTheWorkedExample() {
        assertArrayEquals(new int[] {0, 0, 1, 1, 1, 2, 2, 3}, PrefixCount.lessonPrefix());
        int[] prefix = PrefixCount.categoryPrefix("ab|ab|b", 'b');
        assertEquals(2, PrefixCount.rangeCount(prefix, 1, 4));
        assertEquals(0, PrefixCount.rangeCount(prefix, 0, 0));
    }

    @Test
    void letterCountMatchesScanOnRandomRanges() {
        Random rnd = new Random(3601);
        for (int t = 0; t < 500; t++) {
            String s = randomString(rnd, 1 + rnd.nextInt(30), "abcdz");
            int[][] table = PrefixCount.letterTable(s);
            int l = rnd.nextInt(s.length()), r = l + rnd.nextInt(s.length() - l);
            for (int c = 0; c < 26; c++) {
                assertEquals(PrefixCountOracle.letterCount(s, c, l, r), PrefixCount.letterCount(table, c, l, r));
            }
        }
    }

    @Test
    void oddLettersMatchesScanOnRandomRanges() {
        Random rnd = new Random(3602);
        for (int t = 0; t < 500; t++) {
            String s = randomString(rnd, 1 + rnd.nextInt(30), "abcxyz");
            int[][] table = PrefixCount.letterTable(s);
            int l = rnd.nextInt(s.length()), r = l + rnd.nextInt(s.length() - l);
            assertEquals(PrefixCountOracle.oddLetters(s, l, r), PrefixCount.oddLetters(table, l, r));
        }
    }

    @Test
    void categoryPrefixMatchesScanOnRandomRanges() {
        Random rnd = new Random(3603);
        for (int t = 0; t < 500; t++) {
            String s = randomString(rnd, 1 + rnd.nextInt(30), "*|");
            int[] prefix = PrefixCount.categoryPrefix(s, '*');
            int l = rnd.nextInt(s.length()), r = l + rnd.nextInt(s.length() - l);
            assertEquals(PrefixCountOracle.rangeCount(s, '*', l, r), PrefixCount.rangeCount(prefix, l, r));
        }
    }

    @Test
    void badInputIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> PrefixCount.letterTable("aB"));
        int[][] table = PrefixCount.letterTable("abc");
        assertThrows(IllegalArgumentException.class, () -> PrefixCount.letterCount(table, 0, 2, 3));
        assertThrows(IllegalArgumentException.class, () -> PrefixCount.letterCount(table, 26, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> PrefixCount.rangeCount(new int[] {0, 1}, 1, 0));
    }
}
