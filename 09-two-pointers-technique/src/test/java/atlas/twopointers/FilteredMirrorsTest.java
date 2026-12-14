package atlas.twopointers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

class FilteredMirrorsTest {
    private Optional<FilteredMirrors.Mismatch> oracle(String text) {
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".indexOf(c) >= 0)
                indices.add(i);
        }
        for (int i = 0; i < indices.size() / 2; i++) {
            int a = indices.get(i), b = indices.get(indices.size() - 1 - i);
            if (Character.toLowerCase(text.charAt(a)) != Character.toLowerCase(text.charAt(b)))
                return Optional.of(new FilteredMirrors.Mismatch(a, b));
        }
        return Optional.empty();
    }
    private void check(String s) {
        var expected = oracle(s);
        assertEquals(expected, FilteredMirrors.buffered(s), s);
        assertEquals(expected, FilteredMirrors.skipping(s), s);
    }
    @Test void physicalPositionsAndLogicalPairs() {
        check(" .A,b:C,a! ");
        assertEquals(Optional.of(new FilteredMirrors.Mismatch(4, 6)),
                FilteredMirrors.skipping(" .A,b:C,a! "));
        for (String s : new String[]{"", "!? ,", "A", "Aa", "0P", "0P0", "A man, a plan, a canal: Panama", "race a car", " "}) check(s);
    }
    @Test void exhaustiveShortFilteredAlphabet() {
        String alphabet = "aA0b! ";
        for (int n = 0; n <= 6; n++) {
            int count = 1;
            for (int i = 0; i < n; i++) count *= alphabet.length();
            for (int mask = 0; mask < count; mask++) {
                int x = mask;StringBuilder s = new StringBuilder();
                for (int i = 0; i < n; i++, x /= alphabet.length()) s.append(alphabet.charAt(x % alphabet.length()));
                check(s.toString());
            }
        }
    }
    @Test void everyPrintableValueAndRandomInputs() {
        for (char a = 32; a <= 126; a++) for (char b = 32; b <= 126; b++) check("!" + a + "?" + b + " ");
        Random r = new Random(909);
        for (int t = 0; t < 5000; t++) {
            char[] chars = new char[r.nextInt(101)];
            for (int i = 0; i < chars.length; i++) chars[i] = (char) (32 + r.nextInt(95));
            check(new String(chars));
        }
    }
    @Test void completeValidationAndLongRuns() {
        assertThrows(NullPointerException.class, () -> FilteredMirrors.buffered(null));
        assertThrows(NullPointerException.class, () -> FilteredMirrors.skipping(null));
        for (String s : new String[]{"ab\n", "abé", "ab\uD83D\uDE00", "ab\u007f"}) {
            assertThrows(IllegalArgumentException.class, () -> FilteredMirrors.buffered(s));
            assertThrows(IllegalArgumentException.class, () -> FilteredMirrors.skipping(s));
        }
        check("!".repeat(100000) + "A0a" + " ".repeat(100000));
        check("a".repeat(200000));
    }
    private boolean exact(String text) {
        char[] reversed = new char[text.length()];
        for (int i = 0; i < reversed.length; i++) reversed[i] = text.charAt(reversed.length - 1 - i);
        return text.equals(new String(reversed));
    }
    private boolean brute(String a, String b) {
        for (int cut = 0; cut <= a.length(); cut++) {
            if (exact(a.substring(0, cut) + b.substring(cut)) || exact(b.substring(0, cut) + a.substring(cut))) return true;
        }
        return false;
    }
    private void checkSplice(String a, String b) {
        boolean expected = brute(a, b);
        for (var result : List.of(PalindromeSplice.allCuts(a, b), PalindromeSplice.matchedShell(a, b))) {
            assertEquals(expected, result.isPresent(), a + "/" + b);
            if (result.isPresent()) {
                var cut = result.get();
                assertTrue(cut.index() >= 0 && cut.index() <= a.length());
                String prefix = cut.reversed() ? b : a, suffix = cut.reversed() ? a : b;
                assertTrue(exact(prefix.substring(0, cut.index()) + suffix.substring(cut.index())));
            }
        }
    }
    @Test void spliceExamplesAndAllBinaryPairs() {
        checkSplice("x", "y");checkSplice("xbdef", "xecab");checkSplice("ulacfd", "jizalu");checkSplice("", "");
        for (int n = 0; n <= 7; n++) for (int a = 0; a < (1 << n); a++) for (int b = 0; b < (1 << n); b++) {
            StringBuilder x = new StringBuilder(), y = new StringBuilder();
            for (int i = 0; i < n; i++) { x.append((a & (1 << i)) == 0 ? 'a' : 'b');y.append((b & (1 << i)) == 0 ? 'a' : 'b'); }
            checkSplice(x.toString(), y.toString());
        }
    }
    @Test void arbitraryUnitsAndSplicePreconditions() {
        Random r = new Random(1616);
        for (int t = 0; t < 3000; t++) {
            int n = r.nextInt(21);char[] a = new char[n], b = new char[n];
            for (int i = 0; i < n; i++) { a[i] = (char) r.nextInt(65536); b[i] = (char) r.nextInt(65536); }
            checkSplice(new String(a), new String(b));
        }
        assertThrows(NullPointerException.class, () -> PalindromeSplice.allCuts(null, ""));
        assertThrows(NullPointerException.class, () -> PalindromeSplice.matchedShell("", null));
        assertThrows(IllegalArgumentException.class, () -> PalindromeSplice.allCuts("a", ""));
        assertThrows(IllegalArgumentException.class, () -> PalindromeSplice.matchedShell("a", ""));
        assertTrue(PalindromeSplice.matchedShell("a".repeat(200000), "b".repeat(200000)).isPresent());
    }
}
