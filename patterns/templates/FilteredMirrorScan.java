import java.util.Objects;

/** Printable ASCII only; retain A..Z, a..z and 0..9, fold ASCII capitals. */
public final class FilteredMirrorScan {
    private FilteredMirrorScan() { }
    public static boolean isPalindrome(String text) {
        Objects.requireNonNull(text, "text");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 32 || c > 126) throw new IllegalArgumentException("expected printable ASCII");
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            char a = text.charAt(left);
            char b = text.charAt(right);
            if (!kept(a)) { left++; continue; }
            if (!kept(b)) { right--; continue; }
            if (lower(a) != lower(b)) return false;
            left++;
            right--;
        }
        return true;
    }
    private static boolean kept(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }
    private static char lower(char c) {
        return c >= 'A' && c <= 'Z' ? (char) (c + ('a' - 'A')) : c;
    }
}
