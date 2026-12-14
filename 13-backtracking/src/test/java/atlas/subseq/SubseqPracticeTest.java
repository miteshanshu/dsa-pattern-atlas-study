package atlas.subseq;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SubseqPracticeTest {
    @Test
    void officialExamplesOf521() {
        assertEquals(3, UncommonSubsequence.findLUSlength("aba", "cdc"));
        assertEquals(3, UncommonSubsequence.findLUSlength("aaa", "bbb"));
        assertEquals(-1, UncommonSubsequence.findLUSlength("aaa", "aaa"));
    }

    @Test
    void randomPairsAgainstTheBruteForceSearch() {
        Random random = new Random(2061);
        for (int round = 0; round < 200; round++) {
            String a = word(random, 1 + random.nextInt(5), 3);
            String b = word(random, 1 + random.nextInt(5), 3);
            assertEquals(SubseqOracle.longestUncommon(a, b), UncommonSubsequence.findLUSlength(a, b), a + " " + b);
        }
    }

    @Test
    void officialExamplesOf1930() {
        assertEquals(3, PalindromicSubseq.countPalindromicSubsequence("aabca"));
        assertEquals(0, PalindromicSubseq.countPalindromicSubsequence("adc"));
        assertEquals(4, PalindromicSubseq.countPalindromicSubsequence("bbcbaba"));
    }

    @Test
    void randomStringsAgainstTheTripleSearch() {
        Random random = new Random(3061);
        for (int round = 0; round < 200; round++) {
            String text = word(random, 3 + random.nextInt(7), 4);
            assertEquals(SubseqOracle.palindromicThree(text), PalindromicSubseq.countPalindromicSubsequence(text), text);
        }
    }

    @Test
    void officialExamplesOf940() {
        assertEquals(7, DistinctSubseqCount.distinctSubseqII("abc"));
        assertEquals(6, DistinctSubseqCount.distinctSubseqII("aba"));
        assertEquals(3, DistinctSubseqCount.distinctSubseqII("aaa"));
    }

    @Test
    void randomStringsAgainstTheSetCountAndTheFullSize() {
        Random random = new Random(4061);
        for (int round = 0; round < 200; round++) {
            String text = word(random, 1 + random.nextInt(10), 3);
            assertEquals(SubseqOracle.distinctCount(text), DistinctSubseqCount.distinctSubseqII(text), text);
        }
        StringBuilder longText = new StringBuilder();
        for (int i = 0; i < 2000; i++) {
            longText.append((char) ('a' + random.nextInt(26)));
        }
        int answer = DistinctSubseqCount.distinctSubseqII(longText.toString());
        assertTrue(answer >= 0 && answer < 1_000_000_007, "answer in range");
    }

    private static String word(Random random, int length, int alphabet) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append((char) ('a' + random.nextInt(alphabet)));
        }
        return text.toString();
    }
}
