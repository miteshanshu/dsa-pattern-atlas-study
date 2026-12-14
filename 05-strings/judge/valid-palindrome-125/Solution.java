import java.util.Objects;

public class Solution {
    /** Printable ASCII only. Ignore punctuation/spaces and fold A..Z. */
    public boolean isPalindrome(String text) {
        Objects.requireNonNull(text, "text");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 32 || c > 126) throw new IllegalArgumentException("expected printable ASCII");
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            while (left < right && !asciiAlphanumeric(text.charAt(left))) left++;
            while (left < right && !asciiAlphanumeric(text.charAt(right))) right--;
            if (lowerAscii(text.charAt(left)) != lowerAscii(text.charAt(right))) return false;
            left++;
            right--;
        }
        return true;
    }

    private static boolean asciiAlphanumeric(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }

    private static char lowerAscii(char c) {
        return c >= 'A' && c <= 'Z' ? (char) (c + ('a' - 'A')) : c;
    }
}
