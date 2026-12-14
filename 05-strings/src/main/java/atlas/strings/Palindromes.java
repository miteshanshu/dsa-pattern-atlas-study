package atlas.strings;

import java.util.Objects;

/** Palindrome checks with separate equality and input contracts. */
public final class Palindromes {
    private Palindromes() { }

    /** Exact UTF-16 code units, including unpaired surrogates. */
    public static boolean exactUnits(String text) {
        Objects.requireNonNull(text, "text");
        return rangeUnits(text, 0, text.length() - 1);
    }

    /** Java-decoded values, not grapheme clusters or normalized text. */
    public static boolean exactCodePoints(String text) {
        Objects.requireNonNull(text, "text");
        int left = 0;
        int right = text.length();
        while (left < right) {
            int a = text.codePointAt(left);
            int b = text.codePointBefore(right);
            if (a != b) return false;
            left += Character.charCount(a);
            right -= Character.charCount(b);
        }
        return true;
    }

    /** Printable ASCII only. Ignore punctuation/spaces and fold A..Z. */
    public static boolean filteredAscii(String text) {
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

    /** Delete at most one UTF-16 unit. No text is copied or changed. */
    public static boolean atMostOneUnitDeletion(String text) {
        Objects.requireNonNull(text, "text");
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

    private static boolean asciiAlphanumeric(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }

    private static char lowerAscii(char c) {
        return c >= 'A' && c <= 'Z' ? (char) (c + ('a' - 'A')) : c;
    }
}
