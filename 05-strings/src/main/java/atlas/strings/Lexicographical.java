package atlas.strings;

import java.util.Arrays;
import java.util.Objects;

/** Each method states its alphabet and ordering rather than assuming dictionary order. */
public final class Lexicographical {
    private Lexicographical() { }

    /** Same ordering sign as String.compareTo, measured in UTF-16 units, not locale rules. */
    public static int compareUtf16(String left, String right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");
        int common = Math.min(left.length(), right.length());
        for (int i = 0; i < common; i++) {
            if (left.charAt(i) != right.charAt(i))
                return Character.compare(left.charAt(i), right.charAt(i));
        }
        return Integer.compare(left.length(), right.length());
    }

    static void lowercase(String value) {
        Objects.requireNonNull(value, "value");
        for (int i = 0; i < value.length(); i++) {
            if (value.charAt(i) < 'a' || value.charAt(i) > 'z')
                throw new IllegalArgumentException("expected lowercase English letters");
        }
    }

    /** Allows empty words and an empty sequence. Validates everything before comparing. */
    public static boolean isAlienSorted(String[] words, String order) {
        Objects.requireNonNull(words, "words");
        lowercase(order);
        if (order.length() != 26) throw new IllegalArgumentException("alphabet must have 26 letters");
        int[] rank = new int[26];
        Arrays.fill(rank, -1);
        for (int i = 0; i < order.length(); i++) {
            int c = order.charAt(i) - 'a';
            if (rank[c] != -1) throw new IllegalArgumentException("duplicate alphabet letter");
            rank[c] = i;
        }
        for (String word : words) lowercase(word);
        for (int i = 1; i < words.length; i++) {
            String left = words[i - 1], right = words[i];
            int j = 0, common = Math.min(left.length(), right.length());
            while (j < common && left.charAt(j) == right.charAt(j)) j++;
            if (j == common) {
                if (left.length() > right.length()) return false;
            } else if (rank[left.charAt(j) - 'a'] > rank[right.charAt(j) - 'a']) return false;
        }
        return true;
    }

    /** Empty array gives an empty string. Nonempty inputs must be nonnegative; no mutation. */
    public static String largestConcatenation(int[] numbers) {
        Objects.requireNonNull(numbers, "numbers");
        String[] parts = new String[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) throw new IllegalArgumentException("negative number");
            parts[i] = Integer.toString(numbers[i]);
        }
        if (parts.length == 0) return "";
        // Compare the result of the pair, not each number or each string alone.
        Arrays.sort(parts, (a, b) -> (b + a).compareTo(a + b));
        if (parts[0].equals("0")) return "0";
        return String.join("", parts);
    }

    /** Smallest subsequence containing every distinct lowercase letter exactly once. */
    public static String smallestDistinctSubsequence(String value) {
        lowercase(value);
        int[] last = new int[26];
        for (int i = 0; i < value.length(); i++) last[value.charAt(i) - 'a'] = i;
        boolean[] chosen = new boolean[26];
        char[] stack = new char[26];
        int size = 0;
        for (int i = 0; i < value.length(); i++) {
            char incoming = value.charAt(i);
            if (chosen[incoming - 'a']) continue;
            while (size > 0 && stack[size - 1] > incoming
                    && last[stack[size - 1] - 'a'] > i) {
                chosen[stack[--size] - 'a'] = false;
            }
            stack[size++] = incoming;
            chosen[incoming - 'a'] = true;
        }
        return new String(stack, 0, size);
    }
}
