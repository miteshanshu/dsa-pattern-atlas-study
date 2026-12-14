package atlas.twopointers;

import java.util.Objects;
import java.util.Optional;

/** Printable-ASCII filtered equality, with physical mismatch positions. */
public final class FilteredMirrors {
    private FilteredMirrors() { }

    public record Mismatch(int left, int right) { }

    /** Empty means no unequal retained pair. Validate the whole input first. */
    public static Optional<Mismatch> buffered(String text) {
        validate(text);
        int[] positions = new int[text.length()];
        int size = 0;
        for (int i = 0; i < text.length(); i++) {
            if (retained(text.charAt(i))) positions[size++] = i;
        }
        for (int i = 0; i < size / 2; i++) {
            int left = positions[i];
            int right = positions[size - 1 - i];
            if (fold(text.charAt(left)) != fold(text.charAt(right)))
                return Optional.of(new Mismatch(left, right));
        }
        return Optional.empty();
    }

    /** Same first outer mismatch as buffered, with constant scan storage. */
    public static Optional<Mismatch> skipping(String text) {
        validate(text);
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (!retained(text.charAt(left))) { left++; continue; }
            if (!retained(text.charAt(right))) { right--; continue; }
            if (fold(text.charAt(left)) != fold(text.charAt(right)))
                return Optional.of(new Mismatch(left, right));
            left++;
            right--;
        }
        return Optional.empty();
    }

    private static void validate(String text) {
        Objects.requireNonNull(text, "text");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 32 || c > 126)
                throw new IllegalArgumentException("expected printable ASCII");
        }
    }

    private static boolean retained(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z')
                || (c >= 'a' && c <= 'z');
    }

    private static char fold(char c) {
        return c >= 'A' && c <= 'Z' ? (char) (c + ('a' - 'A')) : c;
    }
}
