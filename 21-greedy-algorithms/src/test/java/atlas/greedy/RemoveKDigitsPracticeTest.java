package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RemoveKDigitsPracticeTest {

    @Test
    void removeKdigitsOfficialFirst() {
        assertEquals("1219", Q402.removeKdigits("1432219", 3));
    }

    @Test
    void removeKdigitsOfficialSecond() {
        assertEquals("200", Q402.removeKdigits("10200", 1));
    }

    @Test
    void removeKdigitsOfficialThird() {
        assertEquals("0", Q402.removeKdigits("10", 2));
    }

    @Test
    void removeKdigitsAgreesWithTheSearch() {
        Random random = new Random(2122);
        for (int trial = 0; trial < 200; trial++) {
            StringBuilder text = new StringBuilder();
            int length = random.nextInt(6) + 2;
            for (int i = 0; i < length; i++) {
                text.append((char) ('0' + random.nextInt(5)));
            }
            String num = text.toString();
            int k = random.nextInt(length);
            assertEquals(Q402.brute(num, k), Q402.removeKdigits(num, k));
        }
    }

    @Test
    void smallestSubsequenceOfficialFirst() {
        assertEquals("abc", Q1081.smallestSubsequence("bcabc"));
    }

    @Test
    void smallestSubsequenceOfficialSecond() {
        assertEquals("acdb", Q1081.smallestSubsequence("cbacdcbc"));
    }

    @Test
    void smallestSubsequenceSingleLetter() {
        assertEquals("a", Q1081.smallestSubsequence("a"));
    }

    @Test
    void smallestSubsequenceAgreesWithTheSearch() {
        Random random = new Random(2123);
        for (int trial = 0; trial < 150; trial++) {
            StringBuilder text = new StringBuilder();
            int length = random.nextInt(6) + 1;
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(3)));
            }
            String word = text.toString();
            assertEquals(Q1081.brute(word), Q1081.smallestSubsequence(word));
        }
    }

    @Test
    void duplicatesOfficialFirst() {
        assertEquals("ca", Q1047.removeDuplicates("abbaca"));
    }

    @Test
    void duplicatesOfficialSecond() {
        assertEquals("ay", Q1047.removeDuplicates("azxxzy"));
    }

    @Test
    void duplicatesNothingToRemove() {
        assertEquals("abc", Q1047.removeDuplicates("abc"));
    }

    @Test
    void duplicatesAgreesWithTheRewrite() {
        Random random = new Random(2124);
        for (int trial = 0; trial < 200; trial++) {
            StringBuilder text = new StringBuilder();
            int length = random.nextInt(8) + 1;
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(3)));
            }
            String word = text.toString();
            assertEquals(Q1047.brute(word), Q1047.removeDuplicates(word));
        }
    }
}
