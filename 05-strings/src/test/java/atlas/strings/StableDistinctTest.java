package atlas.strings;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class StableDistinctTest {
    private static String direct(String s) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.indexOf(s.charAt(i)) == i) out.append(s.charAt(i));
        }
        return out.toString();
    }
    private static String decodedOracle(String s) {
        List<Integer> values = new ArrayList<>();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            int value = s.charAt(i);
            if (value >= 0xD800 && value <= 0xDBFF && i + 1 < s.length()) {
                int next = s.charAt(i + 1);
                if (next >= 0xDC00 && next <= 0xDFFF) {
                    value = 0x10000 + ((value - 0xD800) << 10) + next - 0xDC00;
                    i++;
                }
            }
            if (!values.contains(value)) {
                values.add(value);
                if (value < 0x10000) out.append((char) value);
                else {
                    int rest = value - 0x10000;
                    out.append((char) (0xD800 + (rest >> 10)));
                    out.append((char) (0xDC00 + (rest & 1023)));
                }
            }
        }
        return out.toString();
    }
    private static void check(String s) {
        String expected = direct(s);
        assertEquals(expected, StableDistinct.unitsWithSet(s));
        assertEquals(expected, StableDistinct.unitsWithFlags(s));
        assertEquals(expected, StableDistinct.unitsByPrefixScan(s));
        assertEquals(decodedOracle(s), StableDistinct.codePointsWithSet(s));
    }
    @Test void examplesAndOutputContract() {
        assertEquals("ban", StableDistinct.unitsWithSet("banana"));
        assertEquals("cbad", StableDistinct.unitsWithSet("cbacdcbc"));
        assertEquals("abc", StableDistinct.unitsWithSet("abbaca"));
        assertEquals("abc", StableDistinct.unitsWithSet("abacb"));
        assertEquals("geEksforG", new StableDistinctJudge().removeDuplicates("geEksforGEeks"));
        assertEquals("HaPpyNewYr", new StableDistinctJudge().removeDuplicates("HaPpyNewYear"));
    }
    @Test void emptyAndNull() {
        check("");
        assertEquals("", StableDistinct.lowercaseWithFlags(""));
        assertThrows(NullPointerException.class, () -> StableDistinct.unitsWithSet(null));
        assertThrows(NullPointerException.class, () -> StableDistinct.unitsWithFlags(null));
        assertThrows(NullPointerException.class, () -> StableDistinct.lowercaseWithFlags(null));
        assertThrows(NullPointerException.class, () -> StableDistinct.codePointsWithSet(null));
        assertThrows(NullPointerException.class, () -> StableDistinct.unitsByPrefixScan(null));
    }
    @Test void preservesCaseSpaceAndZero() {
        check("Aa A\u0000a\u0000\n\n");
        assertEquals("Aa \u0000\n", StableDistinct.unitsWithFlags("Aa A\u0000a\u0000\n\n"));
        check("\uffff\u0100\u0000\uffff\u0100");
    }
    @Test void lowercaseValidationDoesNotStopAtFullAlphabet() {
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        assertEquals(alphabet, StableDistinct.lowercaseWithFlags(alphabet.repeat(3)));
        for (String bad : new String[]{"A", "abc!", "a a", alphabet + "Z", "\u0100", "\uD800"}) {
            assertThrows(IllegalArgumentException.class, () -> StableDistinct.lowercaseWithFlags(bad));
        }
    }
    @Test void exhaustiveTernaryThroughEight() {
        int power = 1;
        for (int length = 0; length <= 8; length++) {
            for (int mask = 0; mask < power; mask++) {
                int n = mask;
                StringBuilder s = new StringBuilder();
                for (int i = 0; i < length; i++, n /= 3) s.append((char) ('a' + n % 3));
                String text = s.toString();
                check(text);
                assertEquals(direct(text), StableDistinct.lowercaseWithFlags(text));
            }
            power *= 3;
        }
    }
    @Test void seededArbitraryUnits() {
        Random random = new Random(5092026);
        for (int run = 0; run < 1600; run++) {
            char[] units = new char[random.nextInt(70)];
            for (int i = 0; i < units.length; i++) units[i] = (char) random.nextInt(65536);
            check(new String(units));
        }
    }
    @Test void seededSurrogateHeavyInputs() {
        Random random = new Random(509);
        char[] pool = {'a', 'b', '\uD800', '\uD83D', '\uDBFF', '\uDC00', '\uDE00', '\uDE01', '\uDFFF'};
        for (int run = 0; run < 1600; run++) {
            char[] units = new char[random.nextInt(60)];
            for (int i = 0; i < units.length; i++) units[i] = pool[random.nextInt(pool.length)];
            check(new String(units));
        }
    }
    @Test void unitsAndDecodedValuesAreNotInterchangeable() {
        String text = "\uD83D\uDE00\uD83D\uDE01\uD83D\uDE00";
        assertEquals("\uD83D\uDE00\uDE01", StableDistinct.unitsWithSet(text));
        assertEquals("\uD83D\uDE00\uD83D\uDE01", StableDistinct.codePointsWithSet(text));
        String malformed = "\uD800a\uDC00a\uD800";
        check(malformed);
        assertEquals("\uD800a\uDC00", StableDistinct.codePointsWithSet(malformed));
        // Removing a repeated separator can create a new decoded pair.
        String crossing = "a\uD800a\uDC00";
        assertEquals("a\uD800\uDC00", StableDistinct.codePointsWithSet(crossing));
        check(crossing);
    }
    @Test void completeUnitDomainAndLargeRepetition() {
        StringBuilder all = new StringBuilder();
        for (int value = 0; value < 65536; value++) all.append((char) value);
        String text = all.toString();
        assertEquals(text, StableDistinct.unitsWithFlags(text + text));
        assertEquals(text, StableDistinct.unitsWithSet(text + text));
        assertEquals("az", StableDistinct.unitsWithSet("a".repeat(100000) + "z"));
        assertEquals("az", StableDistinct.unitsWithFlags("a".repeat(100000) + "z"));
        assertEquals("az", StableDistinct.lowercaseWithFlags("a".repeat(100000) + "z"));
    }
    @Test void stableSubsequenceAndIdempotenceForUnits() {
        for (String s : new String[]{"", "banana", "cbacdcbc", " \u0000 \u0000", "\uD800a\uDC00a"}) {
            String out = StableDistinct.unitsWithSet(s);
            assertEquals(out, StableDistinct.unitsWithSet(out));
            int from = 0;
            for (int i = 0; i < out.length(); i++) {
                int at = s.indexOf(out.charAt(i), from);
                assertTrue(at >= from);
                assertEquals(s.indexOf(out.charAt(i)), at);
                from = at + 1;
            }
        }
    }
}
