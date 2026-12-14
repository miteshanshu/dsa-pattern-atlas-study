package atlas.twopointers;

import java.util.Objects;
import java.util.Optional;

/** Same-cut composition of equal-length strings, comparing raw UTF-16 units. */
public final class PalindromeSplice {
    private PalindromeSplice() { }

    /** false: a prefix plus b suffix; true: b prefix plus a suffix. */
    public record Cut(boolean reversed, int index) { }

    /** Quadratic-time baseline; compares virtual joins without allocation. */
    public static Optional<Cut> allCuts(String a, String b) {
        validate(a, b);
        for (int direction = 0; direction < 2; direction++) {
            String prefix = direction == 0 ? a : b;
            String suffix = direction == 0 ? b : a;
            int cut = 0;
            while (true) {
                if (joinedPalindrome(prefix, suffix, cut))
                    return Optional.of(new Cut(direction == 1, cut));
                if (cut == a.length()) break;
                cut++;
            }
        }
        return Optional.empty();
    }

    /** Linear time, constant workspace; witness need not be the earliest cut. */
    public static Optional<Cut> matchedShell(String a, String b) {
        validate(a, b);
        int cut = direction(a, b);
        if (cut >= 0) return Optional.of(new Cut(false, cut));
        cut = direction(b, a);
        return cut >= 0 ? Optional.of(new Cut(true, cut)) : Optional.empty();
    }

    private static int direction(String prefix, String suffix) {
        int left = 0;
        int right = prefix.length() - 1;
        while (left < right && prefix.charAt(left) == suffix.charAt(right)) {
            left++;
            right--;
        }
        if (range(suffix, left, right)) return left;
        if (range(prefix, left, right)) return right + 1;
        return -1;
    }

    private static boolean joinedPalindrome(String prefix, String suffix, int cut) {
        int right = prefix.length() - 1;
        for (int left = 0; left < right; left++, right--) {
            char a = left < cut ? prefix.charAt(left) : suffix.charAt(left);
            char b = right < cut ? prefix.charAt(right) : suffix.charAt(right);
            if (a != b) return false;
        }
        return true;
    }

    private static boolean range(String text, int left, int right) {
        while (left < right) {
            if (text.charAt(left++) != text.charAt(right--)) return false;
        }
        return true;
    }

    private static void validate(String a, String b) {
        Objects.requireNonNull(a, "a");
        Objects.requireNonNull(b, "b");
        if (a.length() != b.length()) throw new IllegalArgumentException("different lengths");
    }
}
