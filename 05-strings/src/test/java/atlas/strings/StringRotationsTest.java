package atlas.strings;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringRotationsTest {
    private static boolean rotationOracle(String source, String goal) {
        if (source.length() != goal.length()) return false;
        if (source.isEmpty()) return true;
        String moved = source;
        for (int i = 0; i < source.length(); i++) {
            if (moved.equals(goal)) return true;
            moved = moved.substring(1) + moved.charAt(0);
        }
        return false;
    }
    private static boolean repeatOracle(String value) {
        for (int size = 1; size <= value.length() / 2; size++) {
            if (value.length() % size == 0 &&
                    value.substring(0, size).repeat(value.length() / size).equals(value))
                return true;
        }
        return false;
    }
    private static void check(String source, String goal) {
        boolean expected = rotationOracle(source, goal);
        assertEquals(expected, StringRotations.byOffsets(source, goal));
        assertEquals(expected, StringRotations.byConcatenation(source, goal));
        assertEquals(expected, StringRotations.byVirtualSearch(source, goal));
    }
    @Test void exhaustiveBinaryPairsThroughSevenUnits() {
        List<String> words = new ArrayList<>();
        for (int n = 0; n <= 7; n++) {
            for (int mask = 0; mask < (1 << n); mask++) {
                StringBuilder word = new StringBuilder();
                for (int bit = 0; bit < n; bit++) word.append((mask & (1 << bit)) == 0 ? 'a' : 'b');
                words.add(word.toString());
            }
        }
        for (String source : words) {
            assertEquals(repeatOracle(source), StringRotations.repeatedBlock(source));
            for (String goal : words) check(source, goal);
        }
    }
    @Test void randomFullUtf16UnitsAndEveryChosenRotation() {
        Random random = new Random(519);
        for (int test = 0; test < 1500; test++) {
            int n = random.nextInt(61);
            StringBuilder a = new StringBuilder(), b = new StringBuilder();
            for (int i = 0; i < n; i++) {
                a.append((char) random.nextInt(65536));
                b.append((char) random.nextInt(65536));
            }
            String source = a.toString();
            check(source, b.toString());
            int shift = n == 0 ? 0 : random.nextInt(n);
            check(source, source.substring(shift) + source.substring(0, shift));
            assertEquals(repeatOracle(source), StringRotations.repeatedBlock(source));
        }
    }
    @Test void repeatedPrefixesAndAnagramCounterexamples() {
        for (String source : new String[] {"", "a", "aa", "ab", "abab", "aba", "abcabcabcabc", "aaaaab", "aabaab", "abababa"})
            assertEquals(repeatOracle(source), StringRotations.repeatedBlock(source));
        check("abcde", "abced");
        check("aab", "aba");
        check("abab", "baba");
        check("abc", "bc");
        check("abc", "abcabc");
    }
    @Test void surrogateUnitsAreNotClaimedAsCharacters() {
        String face = new String(new char[] {'\ud83d', '\ude00'});
        String split = new String(new char[] {'\ude00', '\ud83d'});
        check(face, split);
        assertTrue(StringRotations.byVirtualSearch(face, split));
        check("x" + face, face + "x");
    }
    @Test void longAdversarialAndPeriodicInputs() {
        String source = "a".repeat(9999) + "b";
        assertFalse(StringRotations.byVirtualSearch(source, "a".repeat(9998) + "bb"));
        assertTrue(StringRotations.byConcatenation(source, "b" + "a".repeat(9999)));
        assertFalse(StringRotations.repeatedBlock(source));
        assertTrue(StringRotations.repeatedBlock("abcde".repeat(2000)));
        assertTrue(StringRotations.repeatedBlock("a".repeat(10000)));
    }
    @Test void nullIsRejectedBeforeAnyEqualityShortcut() {
        assertThrows(NullPointerException.class, () -> StringRotations.byOffsets(null, ""));
        assertThrows(NullPointerException.class, () -> StringRotations.byConcatenation("", null));
        assertThrows(NullPointerException.class, () -> StringRotations.byVirtualSearch(null, null));
        assertThrows(NullPointerException.class, () -> StringRotations.repeatedBlock(null));
    }
}
