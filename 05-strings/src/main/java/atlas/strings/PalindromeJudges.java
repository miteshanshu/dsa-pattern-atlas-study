package atlas.strings;

import java.util.Objects;

/** Ordinary signatures for the two official input promises. */
public final class PalindromeJudges {
    public boolean isPalindrome(String s) {
        return Palindromes.filteredAscii(s);
    }

    public boolean validPalindrome(String s) {
        Objects.requireNonNull(s, "s");
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < 'a' || s.charAt(i) > 'z') {
                throw new IllegalArgumentException("expected lowercase English letters");
            }
        }
        return Palindromes.atMostOneUnitDeletion(s);
    }
}
