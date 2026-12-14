package atlas.strings;

import org.junit.jupiter.api.Test;
import java.math.BigInteger;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static org.junit.jupiter.api.Assertions.*;

class IntegerParsingTest {
    private static final Pattern PREFIX = Pattern.compile("^ *([+-]?[0-9]+)");
    private static int oracle(String text) {
        Matcher matcher = PREFIX.matcher(text);
        if (!matcher.find()) return 0;
        BigInteger value = new BigInteger(matcher.group(1));
        if (value.compareTo(BigInteger.valueOf(Integer.MIN_VALUE)) < 0) return Integer.MIN_VALUE;
        if (value.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) > 0) return Integer.MAX_VALUE;
        return value.intValueExact();
    }
    private static void check(String text) {
        int expected = oracle(text);
        assertEquals(expected, IntegerParsing.atoiIndexed(text), text);
        assertEquals(expected, IntegerParsing.atoiStateMachine(text), text);
    }
    @Test void exhaustiveSmallAlphabetPrefixes() {
        char[] alphabet = {' ', '+', '-', '0', '1', '9', 'x'};
        for (int length = 0; length <= 6; length++) {
            int possibilities = 1;
            for (int i = 0; i < length; i++) possibilities *= alphabet.length;
            for (int code = 0; code < possibilities; code++) {
                int rest = code;
                char[] text = new char[length];
                for (int i = 0; i < length; i++) {text[i] = alphabet[rest % 7]; rest /= 7;}
                check(new String(text));
            }
        }
    }
    @Test void boundaryMagnitudeAndNeighbourhoods() {
        for (long value = -2147483700L; value <= -2147483590L; value++) check(Long.toString(value));
        for (long value = 2147483590L; value <= 2147483700L; value++) check("+" + value);
        for (String s : new String[] {"", " ", "+", "-", "-0", "+-12", "--12", "  + 1", "0-1", "1 2", ".1", "1.2", "42words", "words42"}) check(s);
    }
    @Test void longRunsCannotOverflowAccumulator() {
        for (String s : new String[] {"9".repeat(10000), "-" + "9".repeat(10000), "0".repeat(10000) + "2147483647", " -" + "0".repeat(10000) + "2147483648", " ".repeat(10000)}) check(s);
    }
    @Test void asciiIsNotUnicodeDigitOrWhitespace() {
        for (String s : new String[] {"\t12", "\n12", "\u00a012", "\uff11\uff12", "12\uff13", "12\t34", "-\u0661", "12\u000034"}) check(s);
    }
    @Test void seededStringsAgainstIndependentRegexBigInteger() {
        Random random = new Random(518);
        String alphabet = "  +-0123456789aZ.\t";
        for (int run = 0; run < 5000; run++) {
            StringBuilder text = new StringBuilder();
            for (int i = random.nextInt(220); i > 0; i--) text.append(alphabet.charAt(random.nextInt(alphabet.length())));
            check(text.toString());
        }
    }
    @Test void decimalRenderingRoundTripsAllTestedInts() {
        Random random = new Random(8);
        for (int i = 0; i < 10000; i++) {
            int value = random.nextInt();
            assertEquals(value, IntegerParsing.atoiStateMachine(Integer.toString(value)));
            assertEquals(value, IntegerParsing.atoiIndexed(Integer.toString(value)));
        }
    }
    @Test void nullIsNotAnEmptyPrefix() {
        assertThrows(NullPointerException.class, () -> IntegerParsing.atoiIndexed(null));
        assertThrows(NullPointerException.class, () -> IntegerParsing.atoiStateMachine(null));
    }
    private static int reverseOracle(int value) {
        long result = 0, remaining = value;
        while (remaining != 0) {result = result * 10 + remaining % 10; remaining /= 10;}
        return result < Integer.MIN_VALUE || result > Integer.MAX_VALUE ? 0 : (int) result;
    }
    @Test void reverseBroadSignedInputsAndOverflowBoundaries() {
        for (int value = -100000; value <= 100000; value++) assertEquals(reverseOracle(value), IntegerParsing.reverseChecked(value));
        Random random = new Random(7);
        for (int i = 0; i < 10000; i++) {int value = random.nextInt();assertEquals(reverseOracle(value), IntegerParsing.reverseChecked(value));}
        for (int value : new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE, 1534236469, -1563847412, 1463847412, -2147483412}) assertEquals(reverseOracle(value), IntegerParsing.reverseChecked(value));
    }
}
