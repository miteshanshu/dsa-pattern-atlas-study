package atlas.strings;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class StringReversalTest {
    private static char[] reversedUnits(char[] input) {
        char[] output = new char[input.length];
        for (int i = 0; i < input.length; i++) output[i] = input[input.length - 1 - i];
        return output;
    }

    // Independent backward decoding: do not call codePoints, codePointAt or a reversal.
    private static String backwardOracle(String text) {
        StringBuilder output = new StringBuilder();
        int end = text.length();
        while (end > 0) {
            char last = text.charAt(--end);
            if (last >= 0xDC00 && last <= 0xDFFF && end > 0
                    && text.charAt(end - 1) >= 0xD800 && text.charAt(end - 1) <= 0xDBFF) {
                output.append(text.charAt(--end)).append(last);
            } else output.append(last);
        }
        return output.toString();
    }

    private static void check(String text) {
        char[] original = text.toCharArray();
        char[] expected = reversedUnits(original);
        char[] a = original.clone(), b = original.clone();
        StringReversal.reverseUnitsInPlace(a);
        StringReversal.reverseUnitsWithStack(b);
        assertArrayEquals(expected, a);
        assertArrayEquals(expected, b);
        StringReversal.reverseUnitsInPlace(a);
        assertArrayEquals(original, a);
        String output = backwardOracle(text);
        assertEquals(output, StringReversal.reverseCodePoints(text));
        assertEquals(output, StringReversal.reverseCodePointsWithStack(text));
        assertEquals(new String(original), text);
    }

    @Test void emptyAndSingleton() { check(""); check("a"); check("\uD800"); }
    @Test void ordinaryExamples() { check("hello"); check("Hannah"); check("aa a!"); }
    @Test void oddAndEven() { check("abcde"); check("abcdef"); }
    @Test void supplementaryPairsStayTogetherOnlyForCodePoints() {
        String text = "A\uD83D\uDE00B";
        assertEquals("B\uD83D\uDE00A", StringReversal.reverseCodePoints(text));
        char[] units = text.toCharArray(); StringReversal.reverseUnitsInPlace(units);
        assertArrayEquals(new char[]{'B', '\uDE00', '\uD83D', 'A'}, units);
        check(text);
    }
    @Test void combiningSequenceIsNotAGraphemeReversal() {
        assertEquals("b\u0301a", StringReversal.reverseCodePoints("a\u0301b"));
        check("a\u0301b"); check("\uD83D\uDC69\u200D\uD83D\uDCBB");
    }
    @Test void malformedSurrogatesCanRePairAndBreakInvolution() {
        String text = "\uDC00\uD800";
        String once = StringReversal.reverseCodePoints(text);
        assertEquals("\uD800\uDC00", once);
        assertEquals(once, StringReversal.reverseCodePoints(once));
        assertNotEquals(text, StringReversal.reverseCodePoints(once));
        check(text); check("\uD800x\uDC00");
    }
    @Test void exhaustiveShortUnitAlphabet() {
        char[] alphabet = {'a', 'b', '\uD800', '\uDC00', '\u0301'};
        for (int n = 0, limit = 1; n <= 5; n++, limit *= alphabet.length) {
            for (int code = 0; code < limit; code++) {
                char[] units = new char[n]; int x = code;
                for (int i = 0; i < n; i++) { units[i] = alphabet[x % alphabet.length]; x /= alphabet.length; }
                check(new String(units));
            }
        }
    }
    @Test void seededArbitraryUtf16() {
        Random random = new Random(5022026);
        for (int trial = 0; trial < 2000; trial++) {
            char[] input = new char[random.nextInt(80)];
            for (int i = 0; i < input.length; i++) input[i] = (char) random.nextInt(65536);
            check(new String(input));
        }
    }
    @Test void scalarStringsHaveCodePointInvolution() {
        Random random = new Random(344502);
        for (int trial = 0; trial < 1500; trial++) {
            int[] points = new int[random.nextInt(60)];
            for (int i = 0; i < points.length; i++) {
                do { points[i] = random.nextInt(0x110000); }
                while (points[i] >= 0xD800 && points[i] <= 0xDFFF);
            }
            String text = new String(points, 0, points.length);
            check(text);
            assertEquals(text, StringReversal.reverseCodePoints(StringReversal.reverseCodePoints(text)));
        }
    }
    @Test void aliasSeesSameArrayMutation() {
        char[] input = {'a', 'b', 'c'}; char[] alias = input;
        StringReversal.reverseUnitsInPlace(input);
        assertSame(input, alias); assertArrayEquals(new char[]{'c','b','a'}, alias);
        StringReversal.reverseUnitsWithStack(input);
        assertArrayEquals(new char[]{'a','b','c'}, alias);
    }
    @Test void nullContracts() {
        assertThrows(NullPointerException.class, () -> StringReversal.reverseUnitsInPlace(null));
        assertThrows(NullPointerException.class, () -> StringReversal.reverseUnitsWithStack(null));
        assertThrows(NullPointerException.class, () -> StringReversal.reverseCodePoints(null));
        assertThrows(NullPointerException.class, () -> StringReversal.reverseCodePointsWithStack(null));
    }
    @Test void judgeAndLargeArray() {
        char[] input = "hello".toCharArray(); new ReverseStringJudge().reverseString(input);
        assertArrayEquals("olleh".toCharArray(), input);
        input = new char[100000]; Arrays.fill(input, 'x'); input[0] = '!';
        new ReverseStringJudge().reverseString(input); assertEquals('!', input[99999]);
        assertEquals('x', input[0]);
    }
}
