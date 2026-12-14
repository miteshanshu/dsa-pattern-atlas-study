import java.util.Objects;

public final class CountAnagrams {
    private CountAnagrams() {}

    public static int count(String text, String pattern) {
        Objects.requireNonNull(text, "text");
        Objects.requireNonNull(pattern, "pattern");
        if (pattern.isEmpty()) throw new IllegalArgumentException("pattern must be nonempty");
        validate(text);
        validate(pattern);
        if (pattern.length() > text.length()) return 0;
        int[] delta = new int[26];
        for (int i = 0; i < pattern.length(); i++) delta[pattern.charAt(i) - 'a']++;
        int count = 0;
        for (int right = 0; right < text.length(); right++) {
            delta[text.charAt(right) - 'a']--;
            if (right >= pattern.length()) delta[text.charAt(right - pattern.length()) - 'a']++;
            if (right >= pattern.length() - 1) {
                boolean same = true;
                for (int value : delta) if (value != 0) { same = false; break; }
                if (same) count++;
            }
        }
        return count;
    }

    private static void validate(String value) {
        for (int i = 0; i < value.length(); i++) {
            if (value.charAt(i) < 'a' || value.charAt(i) > 'z') {
                throw new IllegalArgumentException("only lowercase a-z is supported");
            }
        }
    }
}
