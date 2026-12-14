package atlas.strings;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class PalindromesTest {
    private static boolean unitOracle(String text) {
        StringBuilder reversed = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) reversed.append(text.charAt(i));
        return text.contentEquals(reversed);
    }

    private static boolean deletionOracle(String text) {
        if (unitOracle(text)) return true;
        for (int i = 0; i < text.length(); i++) {
            if (unitOracle(text.substring(0, i) + text.substring(i + 1))) return true;
        }
        return false;
    }

    private static boolean pointOracle(String text) {
        int[] points = text.codePoints().toArray();
        for (int i = 0; i < points.length / 2; i++) {
            if (points[i] != points[points.length - 1 - i]) return false;
        }
        return true;
    }

    private static boolean filteredOracle(String text) {
        StringBuilder clean = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'A' && c <= 'Z') c = (char) (c + 32);
            if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) clean.append(c);
        }
        return unitOracle(clean.toString());
    }

    @Test void emptySingletonOddEvenAndNoMatch() {
        for (String s : new String[]{"", "a", "aa", "aba", "abba", "ab", "abca", "abc"}) {
            assertEquals(unitOracle(s), Palindromes.exactUnits(s));
            assertEquals(pointOracle(s), Palindromes.exactCodePoints(s));
            assertEquals(deletionOracle(s), Palindromes.atMostOneUnitDeletion(s));
        }
    }

    @Test void allShortTernaryStrings() {
        int visited = 0;
        for (int length = 0, limit = 1; length <= 9; length++, limit *= 3) {
            for (int code = 0; code < limit; code++) {
                char[] chars = new char[length];
                int value = code;
                for (int i = 0; i < length; i++) { chars[i] = (char) ('a' + value % 3); value /= 3; }
                String s = new String(chars);
                assertEquals(unitOracle(s), Palindromes.exactUnits(s));
                assertEquals(deletionOracle(s), Palindromes.atMostOneUnitDeletion(s));
                assertEquals(pointOracle(s), Palindromes.exactCodePoints(s));
                visited++;
            }
        }
        assertEquals(29524, visited);
    }

    @Test void arbitraryUtf16AgainstDecodedOracle() {
        Random random = new Random(5032026L);
        for (int trial = 0; trial < 3000; trial++) {
            char[] chars = new char[random.nextInt(45)];
            for (int i = 0; i < chars.length; i++) chars[i] = (char) random.nextInt(65536);
            String s = new String(chars);
            assertEquals(unitOracle(s), Palindromes.exactUnits(s));
            assertEquals(pointOracle(s), Palindromes.exactCodePoints(s));
            assertEquals(deletionOracle(s), Palindromes.atMostOneUnitDeletion(s));
        }
    }

    @Test void surrogateAlphabetExhaustive() {
        char[] alphabet = {'a', '\uD800', '\uDC00'};
        for (int length = 0, limit = 1; length <= 7; length++, limit *= 3) {
            for (int code = 0; code < limit; code++) {
                char[] chars = new char[length];int value = code;
                for (int i = 0; i < length; i++) { chars[i] = alphabet[value % 3]; value /= 3; }
                String s = new String(chars);
                assertEquals(pointOracle(s), Palindromes.exactCodePoints(s));
            }
        }
    }

    @Test void supplementaryAndMalformedUnitsHaveDifferentContracts() {
        String face = "\uD83D\uDE00";
        assertFalse(Palindromes.exactUnits(face));
        assertTrue(Palindromes.exactCodePoints(face));
        assertTrue(Palindromes.exactCodePoints(face + "a" + face));
        for (String s : new String[]{"\uDC00\uD800", "\uD800a\uD800", "\uD800\uDC00\uD800"}) {
            assertEquals(pointOracle(s), Palindromes.exactCodePoints(s));
        }
    }

    @Test void combiningMarksAndCaseAreNotNormalized() {
        assertFalse(Palindromes.exactCodePoints("a\u0301"));
        assertFalse(Palindromes.exactCodePoints("Aa"));
        assertFalse(Palindromes.exactUnits("Aa"));
        assertTrue(Palindromes.filteredAscii("Aa"));
    }

    @Test void printableAsciiSeededOracle() {
        Random random = new Random(1252026L);
        for (int trial = 0; trial < 3000; trial++) {
            StringBuilder s = new StringBuilder();
            for (int i = random.nextInt(80); i > 0; i--) s.append((char) (32 + random.nextInt(95)));
            assertEquals(filteredOracle(s.toString()), Palindromes.filteredAscii(s.toString()));
        }
    }

    @Test void punctuationDigitsAndCrossingPointers() {
        for (String s : new String[]{"", " ", "!!!", "A,!a", "0P", "a1a", "1a1", "ab!", "!?a"}) {
            assertEquals(filteredOracle(s), Palindromes.filteredAscii(s));
        }
    }

    @Test void fullInputValidationBeforeEarlyResult() {
        for (String s : new String[]{"ab\n", "ab\u00E9", "\u007F", "ab\uD800"}) {
            assertThrows(IllegalArgumentException.class, () -> Palindromes.filteredAscii(s));
        }
        PalindromeJudges judge = new PalindromeJudges();
        assertThrows(IllegalArgumentException.class, () -> judge.validPalindrome("abcD"));
        assertThrows(IllegalArgumentException.class, () -> judge.validPalindrome("ab!"));
    }

    @Test void firstMismatchNeedsEitherBranch() {
        for (String s : new String[]{"abca", "deeee", "eeeed", "abc", "cbbcc", "aguokepatgbnvfqmgmlcuppuculmgmqfvnbgtapekouga"}) {
            assertEquals(deletionOracle(s), Palindromes.atMostOneUnitDeletion(s));
        }
    }

    @Test void officialExamplesAndUnchangedAliases() {
        PalindromeJudges j = new PalindromeJudges();
        assertTrue(j.isPalindrome("A man, a plan, a canal: Panama"));
        assertFalse(j.isPalindrome("race a car"));assertTrue(j.isPalindrome(" "));
        assertTrue(j.validPalindrome("aba"));assertTrue(j.validPalindrome("abca"));assertFalse(j.validPalindrome("abc"));
        String s = "abca";String alias = s;Palindromes.atMostOneUnitDeletion(s);assertSame(alias, s);assertEquals("abca", s);
    }

    @Test void nullRejectionAndLongInputBounds() {
        assertThrows(NullPointerException.class, () -> Palindromes.exactUnits(null));
        assertThrows(NullPointerException.class, () -> Palindromes.exactCodePoints(null));
        assertThrows(NullPointerException.class, () -> Palindromes.filteredAscii(null));
        assertThrows(NullPointerException.class, () -> Palindromes.atMostOneUnitDeletion(null));
        assertThrows(NullPointerException.class, () -> new PalindromeJudges().validPalindrome(null));
        String s = "a".repeat(200000);
        assertTrue(Palindromes.exactUnits(s));assertTrue(Palindromes.exactCodePoints(s));assertTrue(Palindromes.filteredAscii(s));assertTrue(Palindromes.atMostOneUnitDeletion(s + "b"));
    }
}
