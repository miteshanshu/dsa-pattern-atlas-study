package atlas.palpart;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PalindromePartTest {
    @Test
    void lessonTextAndCounters() {
        PalindromePart.Result aab = PalindromePart.walk("aab");
        assertEquals(2, aab.count());
        assertEquals(6, aab.calls());
        assertEquals(3, aab.depth());
        assertEquals(7, aab.work());
        assertEquals(1, aab.minCuts());
        assertEquals(List.of(List.of("a", "a", "b"), List.of("aa", "b")), aab.partitions());
        PalindromePart.Result longer = PalindromePart.walk("aabbaa");
        assertEquals(10, longer.count());
        assertEquals(25, longer.calls());
        assertEquals(6, longer.depth());
        assertEquals(38, longer.work());
        assertEquals(0, longer.minCuts());
    }

    @Test
    void singleLetterAndPalindromeReads() {
        assertEquals(1, PalindromePart.count("a"));
        assertEquals(0, PalindromePart.minCuts("a"));
        assertTrue(PalindromePart.isPalindrome("abba"));
        assertTrue(PalindromePart.isPalindrome("x"));
        assertFalse(PalindromePart.isPalindrome("abca"));
    }

    @Test
    void walkAgreesWithTheMaskOracle() {
        Random random = new Random(4090);
        for (int round = 0; round < 200; round++) {
            int length = 1 + random.nextInt(7);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(2)));
            }
            String target = text.toString();
            assertEquals(PalindromeOracle.count(target), PalindromePart.count(target), target);
            assertEquals(PalindromeOracle.minCuts(target), PalindromePart.minCuts(target), target);
            assertEquals(PalindromeOracle.partitions(target).size(), PalindromePart.partitions(target).size(), target);
        }
    }

    @Test
    void limits() {
        assertThrows(IllegalArgumentException.class, () -> PalindromePart.walk(null));
        assertThrows(IllegalArgumentException.class, () -> PalindromePart.walk(""));
        assertThrows(IllegalArgumentException.class, () -> PalindromePart.isPalindrome(null));
        assertThrows(IllegalArgumentException.class, () -> PalindromeOracle.partitions("abcdefghijklmnop"));
    }
}
