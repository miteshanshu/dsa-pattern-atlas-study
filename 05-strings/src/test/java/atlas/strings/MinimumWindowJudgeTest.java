package atlas.strings;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MinimumWindowJudgeTest {
    @Test void allOfficialExamplesAndMaximumLengths() {
        assertEquals("BANC", MinimumWindowJudge.minWindow("ADOBECODEBANC","ABC"));
        assertEquals("a", MinimumWindowJudge.minWindow("a","a"));
        assertEquals("", MinimumWindowJudge.minWindow("a","aa"));
        assertFalse(MinimumWindowJudge.canConstruct("a","b"));
        assertFalse(MinimumWindowJudge.canConstruct("aa","ab"));
        assertTrue(MinimumWindowJudge.canConstruct("aa","aab"));
        String large = "a".repeat(100000);
        assertEquals(large, MinimumWindowJudge.minWindow(large,large));
        assertTrue(MinimumWindowJudge.canConstruct(large,large));
    }
    @Test void invalidOfficialInputsAreRejectedBeforeLibraryExecution() {
        for (String bad : new String[]{"", "a1", "\u03bb", "a".repeat(100001)}) {
            assertThrows(IllegalArgumentException.class, () -> MinimumWindowJudge.minWindow(bad,"a"));
            assertThrows(IllegalArgumentException.class, () -> MinimumWindowJudge.minWindow("a",bad));
            assertThrows(IllegalArgumentException.class, () -> MinimumWindowJudge.canConstruct(bad,"a"));
            assertThrows(IllegalArgumentException.class, () -> MinimumWindowJudge.canConstruct("a",bad));
        }
        assertThrows(IllegalArgumentException.class, () -> MinimumWindowJudge.canConstruct("A","a"));
        assertThrows(IllegalArgumentException.class, () -> MinimumWindowJudge.canConstruct("a","A"));
        assertThrows(NullPointerException.class, () -> MinimumWindowJudge.minWindow(null,"a"));
        assertThrows(NullPointerException.class, () -> MinimumWindowJudge.canConstruct("a",null));
    }
}
