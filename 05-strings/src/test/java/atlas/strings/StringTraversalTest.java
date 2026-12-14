package atlas.strings;

import org.junit.jupiter.api.Test;
import java.util.Locale;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class StringTraversalTest {
    @Test void rejectsNullAcrossAllEntryPoints() {
        assertThrows(NullPointerException.class, () -> StringTraversal.countCodeUnit(null, 'a'));
        assertThrows(NullPointerException.class, () -> StringTraversal.countCodePoint(null, 'a'));
        assertThrows(NullPointerException.class, () -> StringTraversal.lowerAscii(null));
        assertThrows(NullPointerException.class, () -> StringTraversal.lastWordLengthAscii(null));
    }

    @Test void emptyInputHasEmptyOrZeroResult() {
        assertEquals(0, StringTraversal.countCodeUnit("", 'a'));
        assertEquals(0, StringTraversal.countCodePoint("", 0x10FFFF));
        assertEquals("", StringTraversal.lowerAscii(""));
        assertEquals(0, StringTraversal.lastWordLengthAscii(""));
    }

    @Test void validatesCodePointTargetEvenOnEmptyInput() {
        for (int value : new int[]{Integer.MIN_VALUE, -1, 0x110000, Integer.MAX_VALUE}) {
            assertThrows(IllegalArgumentException.class,
                    () -> StringTraversal.countCodePoint("", value));
        }
        assertEquals(1, StringTraversal.countCodePoint("\uFFFF", 0xFFFF));
        assertEquals(1, StringTraversal.countCodePoint("\uDBFF\uDFFF", 0x10FFFF));
    }

    @Test void supplementaryPairIsTwoUnitsButOneCodePoint() {
        String text = "A\uD83D\uDE00A";
        assertEquals(4, text.length());
        assertEquals(2, StringTraversal.countCodeUnit(text, 'A'));
        assertEquals(1, StringTraversal.countCodeUnit(text, '\uD83D'));
        assertEquals(1, StringTraversal.countCodeUnit(text, '\uDE00'));
        assertEquals(1, StringTraversal.countCodePoint(text, 0x1F600));
        assertEquals(0, StringTraversal.countCodePoint(text, 0xD83D));
        assertEquals(text, StringTraversal.lowerAscii(text).replace('a', 'A'));
    }

    @Test void malformedSurrogatesRemainSingleUnpairedVisits() {
        String text = "\uD83DX\uDE00\uD83D\uDE00\uD83D";
        assertEquals(2, StringTraversal.countCodePoint(text, 0xD83D));
        assertEquals(1, StringTraversal.countCodePoint(text, 0xDE00));
        assertEquals(1, StringTraversal.countCodePoint(text, 0x1F600));
        assertEquals(3, StringTraversal.countCodeUnit(text, '\uD83D'));
    }

    @Test void combiningSequencesAreNotGraphemeCounting() {
        String text = "e\u0301\u00E9";
        assertEquals(1, StringTraversal.countCodePoint(text, 'e'));
        assertEquals(1, StringTraversal.countCodePoint(text, 0x301));
        assertEquals(1, StringTraversal.countCodePoint(text, 0xE9));
        assertEquals("\u00C9i\u0130", StringTraversal.lowerAscii("\u00C9I\u0130"));
    }

    @Test void exhaustiveSmallUtf16StringsMatchIndependentOracles() {
        char[] alphabet = {'a', 'A', ' ', '\0', '\uD83D', '\uDE00', '\u0301'};
        int checked = 0;
        for (int length = 0; length <= 5; length++) {
            int combinations = (int) Math.pow(alphabet.length, length);
            for (int encoded = 0; encoded < combinations; encoded++) {
                int remaining = encoded;
                char[] units = new char[length];
                for (int i = 0; i < length; i++) {
                    units[i] = alphabet[remaining % alphabet.length];
                    remaining /= alphabet.length;
                }
                checkOracles(new String(units));
                checked++;
            }
        }
        assertEquals(19608, checked);
    }

    @Test void seededFullRangeCodeUnitsAndCodePointsMatchOracles() {
        Random random = new Random(5012026L);
        for (int trial = 0; trial < 2500; trial++) {
            StringBuilder text = new StringBuilder();
            int size = random.nextInt(81);
            for (int i = 0; i < size; i++) {
                if (random.nextBoolean()) text.append((char) random.nextInt(65536));
                else text.appendCodePoint(random.nextInt(0x110000));
            }
            checkOracles(text.toString());
        }
    }

    @Test void asciiConversionMatchesAllPrintableAsciiAndBoundaries() {
        StringBuilder text = new StringBuilder();
        for (char value = 32; value <= 126; value++) text.append(value);
        String input = text.toString();
        assertEquals(input.toLowerCase(Locale.ROOT), StringTraversal.lowerAscii(input));
        assertEquals("@az[az`{", StringTraversal.lowerAscii("@AZ[az`{"));
        assertEquals(input, text.toString());
    }

    @Test void lastWordRetainsCompletedLengthAcrossTrailingSpaces() {
        assertEquals(0, StringTraversal.lastWordLengthAscii("     "));
        assertEquals(1, StringTraversal.lastWordLengthAscii(" Z "));
        assertEquals(4, StringTraversal.lastWordLengthAscii("  fly to moon  "));
        assertEquals(3, StringTraversal.lastWordLengthAscii("A bb CCC"));
        assertEquals(10000, StringTraversal.lastWordLengthAscii("A".repeat(10000)));
    }

    @Test void lastWordValidatesEntireAlphabetWithoutEarlyReturn() {
        for (String input : new String[]{"x\ty", "one1 ", "\u00E9", "valid \uD83D\uDE00 ", "a\n"}) {
            assertThrows(IllegalArgumentException.class,
                    () -> StringTraversal.lastWordLengthAscii(input));
        }
        Random random = new Random(58L);
        for (int trial = 0; trial < 2500; trial++) {
            StringBuilder text = new StringBuilder();
            int length = random.nextInt(150);
            for (int i = 0; i < length; i++) text.append(" AaZz".charAt(random.nextInt(5)));
            String input = text.toString();
            String trimmed = input.trim();
            int expected = trimmed.isEmpty() ? 0 : trimmed.length() - trimmed.lastIndexOf(' ') - 1;
            assertEquals(expected, StringTraversal.lastWordLengthAscii(input));
        }
    }

    @Test void allSixOfficialPracticeExamplesMatchAdapters() {
        LowerCaseJudge lower = new LowerCaseJudge();
        assertEquals("hello", lower.toLowerCase("Hello"));
        assertEquals("here", lower.toLowerCase("here"));
        assertEquals("lovely", lower.toLowerCase("LOVELY"));
        LastWordJudge word = new LastWordJudge();
        assertEquals(5, word.lengthOfLastWord("Hello World"));
        assertEquals(4, word.lengthOfLastWord("   fly me   to   the moon  "));
        assertEquals(6, word.lengthOfLastWord("luffy is still joyboy"));
    }

    private static void checkOracles(String input) {
        String original = input;
        char[] units = input.toCharArray();
        for (char target : new char[]{'a', 'A', ' ', '\0', '\uD83D', '\uDE00', '\u0301', '\uFFFF'}) {
            int expected = 0;
            for (char value : units) if (value == target) expected++;
            assertEquals(expected, StringTraversal.countCodeUnit(input, target));
        }
        int[] values = input.codePoints().toArray();
        for (int target : new int[]{'a', 'A', ' ', 0, 0xD83D, 0xDE00, 0x301, 0x1F600, 0x10FFFF}) {
            int expected = 0;
            for (int value : values) if (value == target) expected++;
            assertEquals(expected, StringTraversal.countCodePoint(input, target));
        }
        char[] expectedLower = units.clone();
        for (int i = 0; i < expectedLower.length; i++) {
            int value = expectedLower[i];
            if (value >= 65 && value <= 90) expectedLower[i] = (char) (value + 32);
        }
        String lowered = StringTraversal.lowerAscii(input);
        assertEquals(new String(expectedLower), lowered);
        assertEquals(input.length(), lowered.length());
        assertEquals(lowered, StringTraversal.lowerAscii(lowered));
        assertEquals(original, input);
    }
}
