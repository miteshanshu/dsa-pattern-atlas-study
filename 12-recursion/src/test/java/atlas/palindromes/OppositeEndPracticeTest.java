package atlas.palindromes;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class OppositeEndPracticeTest {
    @Test
    void removePalindromicSubsequencesExamplesAndTheReverseOracle() {
        assertEquals(1, new RemovePalindromicSubsequences().removePalindromeSub("ababa"));
        assertEquals(2, new RemovePalindromicSubsequences().removePalindromeSub("abb"));
        assertEquals(2, new RemovePalindromicSubsequences().removePalindromeSub("baabb"));
        assertEquals(1, new RemovePalindromicSubsequences().removePalindromeSub("a"));
        Random r = new Random(1332);
        for (int rep = 0; rep < 3000; rep++) {
            int n = 1 + r.nextInt(14);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append(r.nextBoolean() ? 'a' : 'b');
            String s = sb.toString();
            assertEquals(OppositeEndOracle.removalsByReverse(s), new RemovePalindromicSubsequences().removePalindromeSub(s), s);
        }
        String longest = "a".repeat(500) + "b".repeat(500);
        assertEquals(2, new RemovePalindromicSubsequences().removePalindromeSub(longest));
        assertEquals(1, new RemovePalindromicSubsequences().removePalindromeSub("a".repeat(1000)));
    }

    @Test
    void breakPalindromeExamplesAndTheTryEverythingOracle() {
        assertEquals("aaccba", new BreakPalindrome().breakPalindrome("abccba"));
        assertEquals("", new BreakPalindrome().breakPalindrome("a"));
        assertEquals("ab", new BreakPalindrome().breakPalindrome("aa"));
        assertEquals("abb", new BreakPalindrome().breakPalindrome("aba"));
        Random r = new Random(1328);
        for (int rep = 0; rep < 3000; rep++) {
            int half = r.nextInt(6);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < half; i++) sb.append((char) ('a' + r.nextInt(3)));
            String left = sb.toString();
            String mid = r.nextBoolean() ? "" : String.valueOf((char) ('a' + r.nextInt(3)));
            String p = left + mid + new StringBuilder(left).reverse();
            if (p.isEmpty()) continue;
            assertEquals(OppositeEndOracle.breakByTrying(p), new BreakPalindrome().breakPalindrome(p), p);
        }
        String big = "a".repeat(1000);
        String out = new BreakPalindrome().breakPalindrome(big);
        assertEquals("a".repeat(999) + "b", out);
    }

    @Test
    void closestPalindromeExamplesAndTheOutwardScan() {
        assertEquals("121", new ClosestPalindrome().nearestPalindromic("123"));
        assertEquals("0", new ClosestPalindrome().nearestPalindromic("1"));
        assertEquals("9", new ClosestPalindrome().nearestPalindromic("10"));
        assertEquals("99", new ClosestPalindrome().nearestPalindromic("100"));
        assertEquals("101", new ClosestPalindrome().nearestPalindromic("99"));
        assertEquals("9", new ClosestPalindrome().nearestPalindromic("11"));
        assertEquals("999", new ClosestPalindrome().nearestPalindromic("1000"));
        for (long n = 1; n <= 30000; n++) {
            assertEquals(OppositeEndOracle.closestByScan(n), new ClosestPalindrome().nearestPalindromic(Long.toString(n)), "n=" + n);
        }
    }

    @Test
    void closestPalindromeAtTheLargestInputs() {
        assertEquals("1000000000000000001", new ClosestPalindrome().nearestPalindromic("999999999999999999"));
        assertEquals("100000000000000001", new ClosestPalindrome().nearestPalindromic("100000000000000002"));
    }
}
