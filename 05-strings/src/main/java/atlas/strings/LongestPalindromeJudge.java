package atlas.strings;

import java.util.Objects;

/** Ordinary official 5 signature. Its English-letter/digit promise is checked. */
public final class LongestPalindromeJudge {
    public String longestPalindrome(String s) {
        Objects.requireNonNull(s, "s");
        if (s.length() < 1 || s.length() > 1000) throw new IllegalArgumentException("expected length1..1000");
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')))
                throw new IllegalArgumentException("expected English letters and digits");
        }
        return LongestPalindromes.manacherUnits(s).slice(s);
    }
}
