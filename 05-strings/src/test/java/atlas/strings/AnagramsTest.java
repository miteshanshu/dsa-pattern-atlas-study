package atlas.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AnagramsTest {
    private static boolean matchingOracle(int[] a, int[] b) {
        if (a.length != b.length) return false;
        boolean[] used = new boolean[b.length];
        for (int value : a) {
            int j = 0;
            while (j < b.length && (used[j] || b[j] != value)) j++;
            if (j == b.length) return false;
            used[j] = true;
        }
        return true;
    }

    private static int[] units(String text) {
        int[] values = new int[text.length()];
        for (int i = 0; i < values.length; i++) values[i] = text.charAt(i);
        return values;
    }

    private static void check(String a, String b) {
        boolean unitExpected = matchingOracle(units(a), units(b));
        boolean pointExpected = matchingOracle(a.codePoints().toArray(), b.codePoints().toArray());
        assertEquals(unitExpected, Anagrams.unitMap(a, b));
        assertEquals(unitExpected, Anagrams.unitSorting(a, b));
        assertEquals(pointExpected, Anagrams.codePointMap(a, b));
        assertEquals(pointExpected, Anagrams.codePointSorting(a, b));
    }

    private static List<String> words(char[] alphabet, int maxLength) {
        List<String> all = new ArrayList<>();
        all.add("");
        List<String> level = List.of("");
        for (int length = 1; length <= maxLength; length++) {
            List<String> next = new ArrayList<>();
            for (String prefix : level) for (char c : alphabet) next.add(prefix + c);
            all.addAll(next);
            level = next;
        }
        return all;
    }

    @Test void officialExamples() {
        AnagramJudge judge = new AnagramJudge();
        assertTrue(judge.isAnagram("anagram", "nagaram"));
        assertFalse(judge.isAnagram("rat", "car"));
    }

    @Test void exhaustiveLowercasePairs() {
        List<String> all = words(new char[]{'a', 'b', 'c'}, 4);
        assertEquals(121, all.size());
        for (String a : all) for (String b : all) {
            boolean expected = matchingOracle(units(a), units(b));
            assertEquals(expected, Anagrams.lowercaseFrequency(a, b));
            check(a, b);
        }
    }

    @Test void exhaustiveSurrogateAndUnitPairs() {
        List<String> all = words(new char[]{'x', 0xD83D, 0xDE00}, 4);
        for (String a : all) for (String b : all) check(a, b);
    }

    @Test void seededFullRangeUnits() {
        Random random = new Random(5052026);
        for (int trial = 0; trial < 2000; trial++) {
            char[] a = new char[random.nextInt(31)];
            char[] b = new char[random.nextInt(31)];
            for (int i = 0; i < a.length; i++) a[i] = (char) random.nextInt(65536);
            for (int i = 0; i < b.length; i++) b[i] = (char) random.nextInt(65536);
            check(new String(a), new String(b));
            b = a.clone();
            for (int i = b.length - 1; i > 0; i--) {
                int j = random.nextInt(i + 1);
                char temp = b[i]; b[i] = b[j]; b[j] = temp;
            }
            check(new String(a), new String(b));
            assertTrue(Anagrams.unitMap(new String(a), new String(b)));
        }
    }

    @Test void pairBoundaryChangesMeaning() {
        String pair = new String(new char[]{0xD83D, 0xDE00});
        String reversed = new String(new char[]{0xDE00, 0xD83D});
        assertTrue(Anagrams.unitMap(pair, reversed));
        assertFalse(Anagrams.codePointMap(pair, reversed));
        check(pair, reversed);
    }

    @Test void exactEqualityDoesNotNormalizeOrFold() {
        assertFalse(Anagrams.codePointMap("\u00e9", "e\u0301"));
        assertFalse(Anagrams.unitMap("A", "a"));
        assertFalse(Anagrams.unitMap("ab", "a b"));
        assertFalse(Anagrams.unitMap("aab", "abb"));
        assertTrue(Anagrams.unitMap("\u0000! !", "!\u0000 !"));
        check("\uffff\u0000", "\u0000\uffff");
    }

    @Test void invalidAlphabetIsNotHiddenByUnequalLengths() {
        assertThrows(IllegalArgumentException.class, () -> Anagrams.lowercaseFrequency("a", "ab!"));
        assertThrows(IllegalArgumentException.class, () -> Anagrams.lowercaseFrequency("A", ""));
        assertThrows(IllegalArgumentException.class, () -> Anagrams.lowercaseFrequency("", "\u00e9"));
        assertThrows(IllegalArgumentException.class, () -> Anagrams.lowercaseFrequency("a\u0000", "a"));
    }

    @Test void nullAndEmptyContracts() {
        assertThrows(NullPointerException.class, () -> Anagrams.lowercaseFrequency(null, "a"));
        assertThrows(NullPointerException.class, () -> Anagrams.lowercaseFrequency("a", null));
        assertThrows(NullPointerException.class, () -> Anagrams.unitMap(null, "a"));
        assertThrows(NullPointerException.class, () -> Anagrams.unitSorting("a", null));
        assertThrows(NullPointerException.class, () -> Anagrams.codePointMap(null, "a"));
        assertThrows(NullPointerException.class, () -> Anagrams.codePointSorting("a", null));
        assertTrue(Anagrams.lowercaseFrequency("", ""));
        check("", "");
        check("a", "");
    }

    @Test void longCountsAndImmutableInputs() {
        String a = "a".repeat(100000) + "b";
        String b = "b" + "a".repeat(100000);
        assertTrue(Anagrams.lowercaseFrequency(a, b));
        assertTrue(Anagrams.unitMap(a, b));
        assertTrue(Anagrams.unitSorting(a, b));
        assertTrue(Anagrams.codePointMap(a, b));
        assertTrue(Anagrams.codePointSorting(a, b));
        assertFalse(Anagrams.lowercaseFrequency(a, "a".repeat(100001)));
        assertEquals('b', a.charAt(a.length() - 1));
        assertEquals('b', b.charAt(0));
    }

    @Test void codePointPermutationsPreserveCounts() {
        int[] values = {0, 'a', 0x1F600, 0x1F642, 0x10FFFF, 0x1F600};
        String first = new String(values, 0, values.length);
        int[] reversed = values.clone();
        for (int i = 0; i < reversed.length / 2; i++) {
            int j = reversed.length - 1 - i;
            int temp = reversed[i]; reversed[i] = reversed[j]; reversed[j] = temp;
        }
        String second = new String(reversed, 0, reversed.length);
        check(first, second);
        assertTrue(Anagrams.codePointMap(first, second));
        assertTrue(Arrays.equals(values, first.codePoints().toArray()));
    }
}
