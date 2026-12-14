package atlas.palindromes;

/** Walks the lesson examples and the three practice examples, checking the lesson against a direct oracle. */
public final class OppositeEndDemo {
    private OppositeEndDemo() { }

    public static void main(String[] args) {
        for (String s : new String[] {"abcba", "abca", "abba"})
            System.out.println("isPalindrome(" + s + ")=" + OppositeEndComparison.isPalindrome(s) + " oracle=" + OppositeEndOracle.byReverse(s) + " firstMismatch=" + OppositeEndComparison.firstMismatch(s));
        System.out.println("ignoring others(A man, a plan, a canal: Panama)=" + OppositeEndComparison.isPalindromeIgnoringOthers("A man, a plan, a canal: Panama"));
        for (String event : OppositeEndComparison.compareTrace("abcba")) System.out.println("trace abcba " + event);
        for (String event : OppositeEndComparison.compareTrace("abca")) System.out.println("trace abca " + event);
        System.out.println("callCount(5)=" + OppositeEndComparison.callCount(5) + " callCount(6)=" + OppositeEndComparison.callCount(6));
        for (String s : new String[] {"ababa", "abb", "baabb"}) System.out.println("1332 s=" + s + " answer=" + new RemovePalindromicSubsequences().removePalindromeSub(s));
        for (String s : new String[] {"abccba", "a", "aa", "aba"}) System.out.println("1328 palindrome=" + s + " answer=" + new BreakPalindrome().breakPalindrome(s));
        for (String s : new String[] {"123", "1", "99", "1000"}) System.out.println("564 n=" + s + " answer=" + new ClosestPalindrome().nearestPalindromic(s));
    }
}
