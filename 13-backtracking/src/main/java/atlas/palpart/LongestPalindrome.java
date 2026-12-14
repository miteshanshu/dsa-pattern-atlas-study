package atlas.palpart;

/**
 * Longest Palindrome (LeetCode 409): the length of the longest palindrome that can be built from the
 * letters of a text. Every letter used an even number of times contributes all of its copies, and one
 * letter with an odd count contributes one more in the middle.
 */
public final class LongestPalindrome {
    private LongestPalindrome() { }

    public static int longestPalindrome(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("text must not be empty");
        }
        int[] counts = new int[128];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i)]++;
        }
        int length = 0;
        boolean odd = false;
        for (int count : counts) {
            length += count - (count % 2);
            if (count % 2 == 1) {
                odd = true;
            }
        }
        return length + (odd ? 1 : 0);
    }
}
