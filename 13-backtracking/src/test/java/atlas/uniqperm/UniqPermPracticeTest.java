package atlas.uniqperm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the three practice problems of the row against their official cases and slow searches. */
class UniqPermPracticeTest {
    @Test
    void permutationDifferenceOfficialCases() {
        assertEquals(2, PermutationDifference.permutationDifference("abc", "bac"));
        assertEquals(0, PermutationDifference.permutationDifference("abc", "abc"));
        assertEquals(4, PermutationDifference.permutationDifference("abcd", "badc"));
        assertEquals(0, PermutationDifference.permutationDifference("a", "a"));
        assertThrows(IllegalArgumentException.class, () -> PermutationDifference.permutationDifference(null, "a"));
        assertThrows(IllegalArgumentException.class, () -> PermutationDifference.permutationDifference("ab", "abc"));
    }

    @Test
    void permutationDifferenceAgreesWithASearch() {
        Random random = new Random(7066);
        String alphabet = "abcdefg";
        for (int round = 0; round < 200; round++) {
            int size = 1 + random.nextInt(alphabet.length());
            List<Character> letters = new ArrayList<>();
            for (int index = 0; index < size; index++) {
                letters.add(alphabet.charAt(index));
            }
            String s = join(letters);
            Collections.shuffle(letters, random);
            String t = join(letters);
            int want = 0;
            for (int index = 0; index < s.length(); index++) {
                want += Math.abs(index - t.indexOf(s.charAt(index)));
            }
            assertEquals(want, PermutationDifference.permutationDifference(s, t), s + " " + t);
        }
    }

    @Test
    void maximumSwapOfficialCases() {
        assertEquals(7236, MaximumSwap.maximumSwap(2736));
        assertEquals(9973, MaximumSwap.maximumSwap(9973));
        assertEquals(0, MaximumSwap.maximumSwap(0));
        assertEquals(9, MaximumSwap.maximumSwap(9));
        assertEquals(98863, MaximumSwap.maximumSwap(98368));
        assertThrows(IllegalArgumentException.class, () -> MaximumSwap.maximumSwap(-1));
    }

    @Test
    void maximumSwapAgreesWithEveryPair() {
        for (int num = 0; num <= 2000; num++) {
            assertEquals(MaximumSwap.maximumSwapByPairs(num), MaximumSwap.maximumSwap(num), "num " + num);
        }
        Random random = new Random(8066);
        for (int round = 0; round < 2000; round++) {
            int num = random.nextInt(100_000_000);
            assertEquals(MaximumSwap.maximumSwapByPairs(num), MaximumSwap.maximumSwap(num), "num " + num);
        }
    }

    @Test
    void kSimilarOfficialCases() {
        assertEquals(1, KSimilar.kSimilarity("ab", "ba"));
        assertEquals(2, KSimilar.kSimilarity("abc", "bca"));
        assertEquals(2, KSimilar.kSimilarity("aabc", "abca"));
        assertEquals(0, KSimilar.kSimilarity("abc", "abc"));
        assertThrows(IllegalArgumentException.class, () -> KSimilar.kSimilarity("ab", "abc"));
        assertThrows(IllegalArgumentException.class, () -> KSimilar.kSimilarity("ab", "cd"));
    }

    @Test
    void kSimilarAgreesWithEverySwapForShortWords() {
        Random random = new Random(9066);
        for (int round = 0; round < 150; round++) {
            int size = 2 + random.nextInt(5);
            List<Character> letters = new ArrayList<>();
            for (int index = 0; index < size; index++) {
                letters.add((char) ('a' + random.nextInt(3)));
            }
            String s1 = join(letters);
            Collections.shuffle(letters, random);
            String s2 = join(letters);
            assertEquals(KSimilar.kSimilarityByBrute(s1, s2), KSimilar.kSimilarity(s1, s2), s1 + " " + s2);
        }
    }

    @Test
    void kSimilarStaysInsideItsBoundsOnALongWord() {
        StringBuilder one = new StringBuilder();
        StringBuilder other = new StringBuilder();
        for (int index = 0; index < 12; index++) {
            one.append((char) ('a' + index % 4));
            other.append((char) ('a' + (index + 1) % 4));
        }
        int swaps = KSimilar.kSimilarity(one.toString(), other.toString());
        assertTrue(swaps >= 0 && swaps < 12, "swaps " + swaps);
    }

    private static String join(List<Character> letters) {
        StringBuilder text = new StringBuilder();
        for (char letter : letters) {
            text.append(letter);
        }
        return text.toString();
    }
}
