package atlas.palindromes;

import java.util.ArrayList;
import java.util.List;

/** Opposite-end comparison keeps a left index and a right index as parameters, compares the two end items, and calls itself on the range between them only while the ends agree. */
public final class OppositeEndComparison {
    /** The largest length accepted, so the call chain of at most that length stays shallow. */
    public static final int MAX_LENGTH = 2000;

    private OppositeEndComparison() { }

    /** True when the text reads the same from both ends. */
    public static boolean isPalindrome(String text) {
        checkLength(text.length());
        return same(text, 0, text.length() - 1);
    }

    private static boolean same(String s, int left, int right) {
        if (left >= right) return true;
        if (s.charAt(left) != s.charAt(right)) return false;
        return same(s, left + 1, right - 1);
    }

    /** True when the array reads the same from both ends. */
    public static boolean isPalindrome(int[] values) {
        checkLength(values.length);
        return same(values, 0, values.length - 1);
    }

    private static boolean same(int[] a, int left, int right) {
        if (left >= right) return true;
        if (a[left] != a[right]) return false;
        return same(a, left + 1, right - 1);
    }

    /** True when the letters and digits of the text read the same from both ends, ignoring case and every other character. */
    public static boolean isPalindromeIgnoringOthers(String text) {
        checkLength(text.length());
        return cleaned(text, 0, text.length() - 1);
    }

    private static boolean cleaned(String s, int left, int right) {
        if (left >= right) return true;
        if (!Character.isLetterOrDigit(s.charAt(left))) return cleaned(s, left + 1, right);
        if (!Character.isLetterOrDigit(s.charAt(right))) return cleaned(s, left, right - 1);
        if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) return false;
        return cleaned(s, left + 1, right - 1);
    }

    /** The first pair of positions whose items differ, as "mismatch i j", or "none" for a palindrome. */
    public static String firstMismatch(String text) {
        checkLength(text.length());
        return mismatch(text, 0, text.length() - 1);
    }

    private static String mismatch(String s, int left, int right) {
        if (left >= right) return "none";
        if (s.charAt(left) != s.charAt(right)) return "mismatch " + left + " " + right;
        return mismatch(s, left + 1, right - 1);
    }

    /** The comparisons the recursion makes, as "compare i j", ending with the first one that fails. */
    public static List<String> compareTrace(String text) {
        checkLength(text.length());
        List<String> events = new ArrayList<>();
        trace(text, 0, text.length() - 1, events);
        return events;
    }

    private static void trace(String s, int left, int right, List<String> events) {
        if (left >= right) return;
        events.add("compare " + left + " " + right);
        if (s.charAt(left) != s.charAt(right)) return;
        trace(s, left + 1, right - 1, events);
    }

    /** The calls the recursion makes on a palindrome of a length: one for each comparison and one that stops. */
    public static int callCount(int length) {
        checkLength(length);
        return length / 2 + 1;
    }

    private static void checkLength(int length) {
        if (length < 0 || length > MAX_LENGTH) throw new IllegalArgumentException("length must be from 0 to " + MAX_LENGTH);
    }

    static {
        if (!isPalindrome("abcba") || isPalindrome("abca") || compareTrace("abca").size() != 2 || callCount(5) != 3) throw new AssertionError("lesson drift");
    }
}
