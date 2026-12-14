package atlas.palindromes;

/** Standalone solution: in a palindrome the second half mirrors the first, so only the first half is read. The first letter there that is not a is changed to a. If the first half is all a, the last letter is changed to b. A single letter cannot be broken. */
public final class BreakPalindrome {
    public String breakPalindrome(String palindrome) {
        int n = palindrome.length();
        if (n == 1) return "";
        int at = firstNotA(palindrome, 0, n / 2);
        char[] chars = palindrome.toCharArray();
        if (at < 0) chars[n - 1] = 'b';
        else chars[at] = 'a';
        return new String(chars);
    }

    private int firstNotA(String s, int i, int half) {
        if (i >= half) return -1;
        if (s.charAt(i) != 'a') return i;
        return firstNotA(s, i + 1, half);
    }
}
