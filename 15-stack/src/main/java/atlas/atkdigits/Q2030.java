package atlas.atkdigits;

/**
 * 2030. Smallest K-Length Subsequence With Occurrences of a Letter.
 *
 * <p>The greedy stack removes a larger digit whenever a smaller one arrives and the length budget still allows it, but it
 * only spends a removal on the required letter while enough of that letter remain to meet the repetition.
 */
public final class Q2030 {
    private Q2030() {
    }

    public static String smallestSubsequence(String s, int k, char letter, int repetition) {
        int n = s.length();
        int[] left = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            left[i] = left[i + 1] + (s.charAt(i) == letter ? 1 : 0);
        }
        StringBuilder stack = new StringBuilder();
        int inStack = 0;
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            while (stack.length() > 0 && stack.charAt(stack.length() - 1) > c
                    && stack.length() - 1 + (n - i) >= k
                    && (stack.charAt(stack.length() - 1) != letter || inStack - 1 + left[i] >= repetition)) {
                if (stack.charAt(stack.length() - 1) == letter) {
                    inStack--;
                }
                stack.deleteCharAt(stack.length() - 1);
            }
            if (stack.length() < k) {
                stack.append(c);
                if (c == letter) {
                    inStack++;
                }
            }
        }
        String built = stack.toString();
        int have = 0;
        for (int i = 0; i < built.length(); i++) {
            if (built.charAt(i) == letter) {
                have++;
            }
        }
        if (have < repetition) {
            char[] chars = built.toCharArray();
            for (int i = chars.length - 1; i >= 0 && have < repetition; i--) {
                if (chars[i] != letter) {
                    chars[i] = letter;
                    have++;
                }
            }
            built = new String(chars);
        }
        return built;
    }
}
