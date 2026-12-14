package atlas.window.practice;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class AnagramPracticeTest {
    @Test void countExamplesAndRepeatedWindows() {
        var solver = new CountAnagramsGfg();
        assertEquals(3, solver.search("for", "forxxorfxdofr"));
        assertEquals(4, solver.search("aaba", "aabaabaa"));
        assertEquals(3, solver.search("aa", "aaaa"));
        assertEquals(1, solver.search("ab", "aaab"));
    }

    @Test void allStartExamples() {
        var solver = new FindAnagrams438();
        assertEquals(List.of(0, 6), solver.findAnagrams("cbaebabacd", "abc"));
        assertEquals(List.of(0, 1, 2), solver.findAnagrams("abab", "ab"));
        assertEquals(List.of(), solver.findAnagrams("a", "bb"));
    }

    @Test void existenceExamplesAndMultiplicity() {
        var solver = new Permutation567();
        assertTrue(solver.checkInclusion("ab", "eidbaooo"));
        assertFalse(solver.checkInclusion("ab", "eidboaoo"));
        assertTrue(solver.checkInclusion("ab", "aaab"));
        assertFalse(solver.checkInclusion("aab", "abb"));
    }

    @Test void wholeTokensDoNotReduceToLetters() {
        var solver = new WordConcatenation30();
        assertEquals(List.of(0, 9), solver.findSubstring("barfoothefoobarman", new String[]{"foo", "bar"}).stream().sorted().toList());
        assertEquals(List.of(), solver.findSubstring("wordgoodgoodgoodbestword", new String[]{"word", "good", "best", "word"}));
        assertEquals(List.of(6, 9, 12), solver.findSubstring("barfoofoobarthefoobarman", new String[]{"bar", "foo", "the"}).stream().sorted().toList());
        assertEquals(List.of(), solver.findSubstring("acdb", new String[]{"ab", "cd"}));
        assertEquals(List.of(0, 1), solver.findSubstring("aaaaa", new String[]{"aa", "aa"}).stream().sorted().toList());
        String[] words = {"ab", "ba"};
        solver.findSubstring("abba", words);
        assertTrue(Arrays.equals(new String[]{"ab", "ba"}, words));
    }
}
