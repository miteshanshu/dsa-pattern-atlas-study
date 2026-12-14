package atlas.window;

import atlas.window.adapters.PermutationExistence567;
import atlas.window.adapters.PermutationReporting438;
import atlas.window.adapters.PermutationCover76;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PermutationPracticeTest {
    @Test void existenceContract() {
        var solution = new PermutationExistence567();
        assertTrue(solution.checkInclusion("ab", "eidbaooo"));
        assertFalse(solution.checkInclusion("ab", "eidboaoo"));
        assertTrue(solution.checkInclusion("aab", "caaabac"));
        assertFalse(solution.checkInclusion("aaa", "aab"));
    }
    @Test void allIndicesNotJustFirst() {
        var solution = new PermutationReporting438();
        assertEquals(List.of(0,6), solution.findAnagrams("cbaebabacd", "abc"));
        assertEquals(List.of(0,1,2), solution.findAnagrams("abab", "ab"));
        assertEquals(List.of(), solution.findAnagrams("a", "aa"));
    }
    @Test void variableCoverIsNotFixedEquality() {
        var solution = new PermutationCover76();
        assertEquals("BANC", solution.minWindow("ADOBECODEBANC", "ABC"));
        assertEquals("a", solution.minWindow("a", "a"));
        assertEquals("", solution.minWindow("a", "aa"));
        assertEquals("aXb", solution.minWindow("aXb", "ab"));
        assertEquals("", solution.minWindow("a", "A"));
    }
}
