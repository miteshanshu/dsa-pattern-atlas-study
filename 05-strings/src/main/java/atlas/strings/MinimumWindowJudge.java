package atlas.strings;

import java.util.Objects;

/** Official nonempty English-letter contracts, separate from the wider UTF-16 library. */
public final class MinimumWindowJudge {
    private MinimumWindowJudge() { }
    private static void letters(String value, boolean lowercaseOnly) {
        Objects.requireNonNull(value, "value");
        if (value.isEmpty() || value.length() > 100000)
            throw new IllegalArgumentException("unsupported official length");
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (!(c >= 'a' && c <= 'z') && (lowercaseOnly || !(c >= 'A' && c <= 'Z')))
                throw new IllegalArgumentException("unsupported official alphabet");
        }
    }
    public static String minWindow(String source, String target) {
        letters(source, false); letters(target, false);
        return MinimumWindows.minimumSubstring(source, target);
    }
    public static boolean canConstruct(String note, String magazine) {
        letters(note, true); letters(magazine, true);
        return MinimumWindows.covers(magazine, note);
    }
}
