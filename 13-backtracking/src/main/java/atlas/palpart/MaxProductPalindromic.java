package atlas.palpart;

/**
 * Maximum Product of the Lengths of Two Palindromic Subsequences (LeetCode 2002): split the letters
 * into two disjoint subsequences, both palindromes, and maximise the product of their lengths. Every
 * letter is given to the first, the second or neither, so the search walks three choices per letter.
 */
public final class MaxProductPalindromic {
    private MaxProductPalindromic() { }

    public static int maxProduct(String s) {
        if (s == null || s.isEmpty()) {
            throw new IllegalArgumentException("text must not be empty");
        }
        return step(s, 0, new StringBuilder(), new StringBuilder());
    }

    private static int step(String s, int index, StringBuilder first, StringBuilder second) {
        if (index == s.length()) {
            if (!reads(first) || !reads(second)) {
                return 0;
            }
            return first.length() * second.length();
        }
        char letter = s.charAt(index);
        int best = step(s, index + 1, first, second);
        first.append(letter);
        best = Math.max(best, step(s, index + 1, first, second));
        first.setLength(first.length() - 1);
        second.append(letter);
        best = Math.max(best, step(s, index + 1, first, second));
        second.setLength(second.length() - 1);
        return best;
    }

    private static boolean reads(CharSequence text) {
        for (int i = 0; i < text.length() / 2; i++) {
            if (text.charAt(i) != text.charAt(text.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}
