import java.util.Arrays;
import java.util.Objects;

class Solution {
    static void lowercase(String value) {
        Objects.requireNonNull(value, "value");
        for (int i = 0; i < value.length(); i++) {
            if (value.charAt(i) < 'a' || value.charAt(i) > 'z')
                throw new IllegalArgumentException("expected lowercase English letters");
        }
    }
    public String removeDuplicateLetters(String value) {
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
