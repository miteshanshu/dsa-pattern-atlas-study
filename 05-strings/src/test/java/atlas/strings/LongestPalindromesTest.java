package atlas.strings;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class LongestPalindromesTest {
    private static LongestPalindromes.Range oracle(int[] values) {
        int bestStart = 0, bestLength = 0;
        for (int start = 0; start < values.length; start++) {
            for (int length = 1; length <= values.length - start; length++) {
                boolean palindrome = true;
                for (int k = 0; k < length / 2; k++) {
                    if (values[start + k] != values[start + length - 1 - k]) { palindrome = false; break; }
                }
                if (palindrome && length > bestLength) { bestStart = start; bestLength = length; }
            }
        }
        return new LongestPalindromes.Range(bestStart, bestStart + bestLength);
    }
    private static LongestPalindromes.Range unitOracle(String text) {
        return oracle(text.chars().toArray());
    }
    private static LongestPalindromes.Range pointOracle(String text) {
        var p = oracle(text.codePoints().toArray());
        int start = text.offsetByCodePoints(0, p.start());
        return new LongestPalindromes.Range(start, text.offsetByCodePoints(start, p.length()));
    }
    private static void allMethods(String s) {
        var expected = unitOracle(s);
        assertEquals(expected, LongestPalindromes.bruteUnits(s), s);
        assertEquals(expected, LongestPalindromes.expandUnits(s), s);
        assertEquals(expected, LongestPalindromes.manacherUnits(s), s);
        assertEquals(pointOracle(s), LongestPalindromes.manacherCodePoints(s), s);
    }
    private static void radiiOracle(String s) {
        var result = LongestPalindromes.radiiUnits(s);
        int[] odd = result.odd(), even = result.even();
        assertEquals(s.length(), odd.length); assertEquals(s.length(), even.length);
        for (int i = 0; i < s.length(); i++) {
            int a = 1, b = 0;
            while (i - a >= 0 && i + a < s.length() && s.charAt(i - a) == s.charAt(i + a)) a++;
            while (i - b - 1 >= 0 && i + b < s.length() && s.charAt(i - b - 1) == s.charAt(i + b)) b++;
            assertEquals(a, odd[i], "odd centre " + i + " in " + s);
            assertEquals(b, even[i], "even centre " + i + " in " + s);
        }
    }
    @Test void emptySingletonOddEvenAndAbsentPairs() {
        for (String s : new String[]{"", "a", "aa", "ab", "aba", "abba", "abcde", "cbbd", "babad"}) allMethods(s);
    }
    @Test void earliestStartWinsEveryEqualLengthTie() {
        assertEquals(new LongestPalindromes.Range(0, 3), LongestPalindromes.manacherUnits("babad"));
        assertEquals(new LongestPalindromes.Range(0, 1), LongestPalindromes.expandUnits("abc"));
        allMethods("abbaxxacca"); allMethods("abaXcdc");
    }
    @Test void everyShortTernaryStringAndEveryRadius() {
        int visited = 0;
        for (int length = 0, limit = 1; length <= 8; length++, limit *= 3) {
            for (int code = 0; code < limit; code++) {
                char[] a = new char[length]; int v = code;
                for (int i = 0; i < length; i++) { a[i] = (char) ('a' + v % 3); v /= 3; }
                String s = new String(a); allMethods(s); radiiOracle(s); visited++;
            }
        }
        assertEquals(9841, visited);
    }
    @Test void seededArbitraryUtf16() {
        Random random = new Random(5042026L);
        for (int trial = 0; trial < 2000; trial++) {
            char[] a = new char[random.nextInt(32)];
            for (int i = 0; i < a.length; i++) a[i] = (char) random.nextInt(65536);
            String s = new String(a); allMethods(s); radiiOracle(s);
        }
    }
    @Test void malformedSurrogateAlphabetExhaustive() {
        char[] alphabet = {'a', (char) 0, (char) 1, (char) 2, (char) 3, (char) 4, (char) 5, (char) 6};
        // Delimiter-like values are normal data, never sentinels.
        for (char c : alphabet) allMethods("#" + c + "#");
        char[] surrogates = {'a', (char) 0xD800, (char) 0xDC00};
        for (int length = 0, limit = 1; length <= 6; length++, limit *= 3) {
            for (int code = 0; code < limit; code++) {
                char[] a = new char[length]; int v = code;
                for (int i = 0; i < length; i++) { a[i] = surrogates[v % 3]; v /= 3; }
                allMethods(new String(a));
            }
        }
    }
    @Test void supplementaryPointsUseWholeOffsetsAndPointLength() {
        String face = new String(Character.toChars(0x1F600));
        String s = face + "a" + face;
        assertEquals(new LongestPalindromes.Range(0, 5), LongestPalindromes.manacherCodePoints(s));
        allMethods(s); allMethods("ab" + face + face + "cd");
        allMethods("abaX" + face + "Y" + face); // equal point counts, unequal unit counts
    }
    @Test void mirrorClippingAndEvenBoundaryTransitions() {
        for (String s : new String[]{"abacaba", "abacabadabacaba", "aaaaabaaaa", "aabbaa", "aabaaba", "abababababa", "abcbabcbabcba"}) {
            allMethods(s); radiiOracle(s);
        }
    }
    @Test void radiusArraysAreDetached() {
        var result = LongestPalindromes.radiiUnits("abba");
        int[] odd = result.odd(), even = result.even();
        Arrays.fill(odd, 999); Arrays.fill(even, 999);
        assertArrayEquals(new int[]{1,1,1,1}, result.odd());
        assertArrayEquals(new int[]{0,0,2,0}, result.even());
    }
    @Test void nullAndRangeContracts() {
        assertThrows(NullPointerException.class, () -> LongestPalindromes.bruteUnits(null));
        assertThrows(NullPointerException.class, () -> LongestPalindromes.expandUnits(null));
        assertThrows(NullPointerException.class, () -> LongestPalindromes.manacherUnits(null));
        assertThrows(NullPointerException.class, () -> LongestPalindromes.manacherCodePoints(null));
        assertThrows(NullPointerException.class, () -> LongestPalindromes.radiiUnits(null));
        assertThrows(IllegalArgumentException.class, () -> new LongestPalindromes.Range(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> new LongestPalindromes.Range(2, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> new LongestPalindromes.Range(0, 9).slice("abc"));
        assertEquals("bb", new LongestPalindromes.Range(1,3).slice("abba"));
    }
    @Test void casePunctuationAndCombiningMarksStayExact() {
        for (String s : new String[]{"Aa", "A,a", "a\u0301a", "a#b#b#a", "^#$#$^", "\u0000a\u0000"}) allMethods(s);
    }
    @Test void officialExamplesAndJudgePromises() {
        var judge = new LongestPalindromeJudge();
        assertEquals("bab", judge.longestPalindrome("babad"));
        assertEquals("bb", judge.longestPalindrome("cbbd"));
        assertThrows(NullPointerException.class, () -> judge.longestPalindrome(null));
        assertThrows(IllegalArgumentException.class, () -> judge.longestPalindrome(""));
        assertThrows(IllegalArgumentException.class, () -> judge.longestPalindrome("a!a"));
        assertThrows(IllegalArgumentException.class, () -> judge.longestPalindrome("x".repeat(1001)));
    }
    @Test void longEqualRunAndAlternatingLinearCase() {
        String equal = "x".repeat(100000);
        assertEquals(new LongestPalindromes.Range(0,100000), LongestPalindromes.manacherUnits(equal));
        String alternating = "ab".repeat(50000);
        assertEquals(new LongestPalindromes.Range(0,99999), LongestPalindromes.manacherUnits(alternating));
        assertEquals(new LongestPalindromes.Range(0,1000), LongestPalindromes.expandUnits("x".repeat(1000)));
    }
}
