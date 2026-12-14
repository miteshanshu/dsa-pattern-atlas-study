package atlas.strings;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class StringSegmentationJudgeTest {
    @Test void officialExamples() {
        assertTrue(StringSegmentationJudge.wordBreak("leetcode", List.of("leet", "code")));
        assertTrue(StringSegmentationJudge.wordBreak("applepenapple", List.of("apple", "pen")));
        assertFalse(StringSegmentationJudge.wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat")));
        assertEquals(1, StringSegmentationJudge.minExtraChar("leetscode", new String[]{"leet", "code", "leetcode"}));
        assertEquals(3, StringSegmentationJudge.minExtraChar("sayhelloworld", new String[]{"hello", "world"}));
    }

    @Test void exactProblemBounds() {
        assertTrue(StringSegmentationJudge.wordBreak("a".repeat(300), List.of("a".repeat(20))));
        assertEquals(0, StringSegmentationJudge.minExtraChar("a".repeat(50), new String[]{"a".repeat(50)}));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentationJudge.wordBreak("", List.of("a")));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentationJudge.wordBreak("a".repeat(301), List.of("a")));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentationJudge.wordBreak("a", List.of("a", "a")));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentationJudge.wordBreak("a", List.of("a".repeat(21))));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentationJudge.minExtraChar("a".repeat(51), new String[]{"a"}));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentationJudge.minExtraChar("a", new String[0]));
        assertThrows(IllegalArgumentException.class, () -> StringSegmentationJudge.minExtraChar("A", new String[]{"a"}));
        assertThrows(NullPointerException.class, () -> StringSegmentationJudge.minExtraChar("a", null));
    }
}
