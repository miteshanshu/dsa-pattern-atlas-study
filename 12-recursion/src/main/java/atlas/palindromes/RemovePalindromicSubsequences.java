package atlas.palindromes;

/** Standalone solution: a string of only a and b is removed in one step when it is a palindrome and in two steps otherwise, because all the a letters form one palindromic subsequence and all the b letters form another. The palindrome test is a recursion that compares the two ends and calls on the range between them. */
public final class RemovePalindromicSubsequences {
    public int removePalindromeSub(String s) {
        if (s.isEmpty()) return 0;
        return same(s, 0, s.length() - 1) ? 1 : 2;
    }

    private boolean same(String s, int left, int right) {
        if (left >= right) return true;
        if (s.charAt(left) != s.charAt(right)) return false;
        return same(s, left + 1, right - 1);
    }
}
