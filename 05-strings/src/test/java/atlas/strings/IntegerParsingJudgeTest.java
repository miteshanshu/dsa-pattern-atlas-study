package atlas.strings;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IntegerParsingJudgeTest {
    @Test void allEightOfficialExamples() {
        assertEquals(42, IntegerParsingJudge.myAtoi("42"));
        assertEquals(-42, IntegerParsingJudge.myAtoi(" -042"));
        assertEquals(1337, IntegerParsingJudge.myAtoi("1337c0d3"));
        assertEquals(0, IntegerParsingJudge.myAtoi("0-1"));
        assertEquals(0, IntegerParsingJudge.myAtoi("words and 987"));
        assertEquals(321, IntegerParsingJudge.reverse(123));
        assertEquals(-321, IntegerParsingJudge.reverse(-123));
        assertEquals(21, IntegerParsingJudge.reverse(120));
    }
    @Test void exactOfficialStringDomain() {
        assertEquals(0, IntegerParsingJudge.myAtoi(""));
        assertEquals(Integer.MAX_VALUE, IntegerParsingJudge.myAtoi("9".repeat(200)));
        assertThrows(IllegalArgumentException.class, () -> IntegerParsingJudge.myAtoi("0".repeat(201)));
        assertThrows(IllegalArgumentException.class, () -> IntegerParsingJudge.myAtoi("12\t"));
        assertThrows(IllegalArgumentException.class, () -> IntegerParsingJudge.myAtoi("\uff11"));
        assertThrows(NullPointerException.class, () -> IntegerParsingJudge.myAtoi(null));
    }
}
