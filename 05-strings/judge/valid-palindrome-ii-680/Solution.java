import java.util.Objects;

public class Solution {
    /** Delete at most one UTF-16 unit. No text is copied or changed. */
    public boolean validPalindrome(String text) {
        Objects.requireNonNull(text, "text");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 'a' || c > 'z') throw new IllegalArgumentException("expected lowercase English letters");
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return rangeUnits(text, left + 1, right) || rangeUnits(text, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }

    private static boolean rangeUnits(String text, int left, int right) {
        while (left < right) {
            if (text.charAt(left++) != text.charAt(right--)) return false;
        }
        return true;
    }

}
