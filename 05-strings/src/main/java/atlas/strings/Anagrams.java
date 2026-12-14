package atlas.strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Multiset equality. No normalization, case folding or ignored punctuation. */
public final class Anagrams {
    private Anagrams() { }

    /** Lowercase English only; validate both complete inputs before length rejection. */
    public static boolean lowercaseFrequency(String first, String second) {
        requireBoth(first, second);
        validateLowercase(first);
        validateLowercase(second);
        if (first.length() != second.length()) return false;
        int[] balance = new int[26];
        for (int i = 0; i < first.length(); i++) {
            balance[first.charAt(i) - 'a']++;
            balance[second.charAt(i) - 'a']--;
        }
        for (int value : balance) if (value != 0) return false;
        return true;
    }

    /** Exact UTF-16 units; unpaired surrogates are ordinary unit values. */
    public static boolean unitMap(String first, String second) {
        requireBoth(first, second);
        if (first.length() != second.length()) return false;
        Map<Integer, Integer> balance = new HashMap<>();
        for (int i = 0; i < first.length(); i++) add(balance, (int) first.charAt(i));
        for (int i = 0; i < second.length(); i++) {
            if (!consume(balance, (int) second.charAt(i))) return false;
        }
        return balance.isEmpty();
    }

    /** Sort copied char arrays, not the immutable String objects. */
    public static boolean unitSorting(String first, String second) {
        requireBoth(first, second);
        if (first.length() != second.length()) return false;
        char[] a = first.toCharArray();
        char[] b = second.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    /** Java-decoded values, not user-perceived characters or normalized text. */
    public static boolean codePointMap(String first, String second) {
        requireBoth(first, second);
        if (first.length() != second.length()) return false;
        Map<Integer, Integer> balance = new HashMap<>();
        for (int i = 0; i < first.length();) {
            int value = first.codePointAt(i);
            add(balance, value);
            i += Character.charCount(value);
        }
        for (int i = 0; i < second.length();) {
            int value = second.codePointAt(i);
            if (!consume(balance, value)) return false;
            i += Character.charCount(value);
        }
        return balance.isEmpty();
    }

    /** Independent sorted-copy alternative for Java-decoded values. */
    public static boolean codePointSorting(String first, String second) {
        requireBoth(first, second);
        if (first.length() != second.length()) return false;
        int[] a = first.codePoints().toArray();
        int[] b = second.codePoints().toArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    private static void requireBoth(String first, String second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
    }

    private static void validateLowercase(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) < 'a' || text.charAt(i) > 'z') {
                throw new IllegalArgumentException("expected lowercase English letters");
            }
        }
    }

    private static void add(Map<Integer, Integer> balance, int value) {
        balance.put(value, balance.getOrDefault(value, 0) + 1);
    }

    private static boolean consume(Map<Integer, Integer> balance, int value) {
        Integer count = balance.get(value);
        if (count == null) return false;
        if (count == 1) balance.remove(value);
        else balance.put(value, count - 1);
        return true;
    }
}
