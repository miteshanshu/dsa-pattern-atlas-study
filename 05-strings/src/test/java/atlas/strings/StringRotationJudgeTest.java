package atlas.strings;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringRotationJudgeTest {
    @Test void fiveOfficialExamples() {
        assertTrue(StringRotationJudge.rotateString("abcde", "cdeab"));
        assertFalse(StringRotationJudge.rotateString("abcde", "abced"));
        assertTrue(StringRotationJudge.repeatedSubstringPattern("abab"));
        assertFalse(StringRotationJudge.repeatedSubstringPattern("aba"));
        assertTrue(StringRotationJudge.repeatedSubstringPattern("abcabcabcabc"));
    }
    @Test void unequalOfficialLengthsRemainValidInputs() {
        assertFalse(StringRotationJudge.rotateString("a", "aa"));
        assertTrue(StringRotationJudge.rotateString("a".repeat(100), "a".repeat(100)));
        assertTrue(StringRotationJudge.repeatedSubstringPattern("ab".repeat(5000)));
    }
    @Test void exactOfficialDomains() {
        assertThrows(NullPointerException.class, () -> StringRotationJudge.rotateString(null, "a"));
        assertThrows(IllegalArgumentException.class, () -> StringRotationJudge.rotateString("", ""));
        assertThrows(IllegalArgumentException.class, () -> StringRotationJudge.rotateString("a".repeat(101), "a"));
        assertThrows(IllegalArgumentException.class, () -> StringRotationJudge.rotateString("a", "A"));
        assertThrows(IllegalArgumentException.class, () -> StringRotationJudge.repeatedSubstringPattern(""));
        assertThrows(IllegalArgumentException.class, () -> StringRotationJudge.repeatedSubstringPattern("a".repeat(10001)));
        assertThrows(IllegalArgumentException.class, () -> StringRotationJudge.repeatedSubstringPattern("éé"));
    }
}
