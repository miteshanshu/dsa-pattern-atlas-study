package atlas.choices;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DecisionTreeTest {
    @Test
    void theLessonWordsAndCalls() {
        assertEquals(List.of("aba", "abc", "aca", "acb", "bab", "bac", "bca", "bcb", "cab", "cac", "cba", "cbc"), DecisionTree.words("abc", 3, true));
        assertEquals(22, DecisionTree.callsByRunning("abc", 3, true));
        assertEquals(List.of("aa", "ab", "ac", "ba", "bb", "bc", "ca", "cb", "cc"), DecisionTree.words("abc", 2, false));
        assertEquals(13, DecisionTree.callsByRunning("abc", 2, false));
        assertEquals(27, DecisionTree.words("abc", 3, false).size());
        assertEquals(40, DecisionTree.callsByRunning("abc", 3, false));
        assertEquals(List.of(""), DecisionTree.words("ab", 0, false));
        assertEquals(1, DecisionTree.callsByRunning("ab", 0, false));
        assertEquals(List.of("a"), DecisionTree.words("a", 1, true));
        assertEquals(List.of(), DecisionTree.words("a", 2, true));
    }

    @Test
    void rejectedInputs() {
        assertThrows(IllegalArgumentException.class, () -> DecisionTree.words("", 2, false));
        assertThrows(IllegalArgumentException.class, () -> DecisionTree.words(null, 2, false));
        assertThrows(IllegalArgumentException.class, () -> DecisionTree.words("ab", -1, false));
        assertThrows(IllegalArgumentException.class, () -> DecisionTree.callsByRunning("ab", -1, true));
    }

    @Test
    void wordsMatchTheCountingOracleAndTheCallFormulas() {
        Random r = new Random(1216);
        for (int rep = 0; rep < 800; rep++) {
            int k = 1 + r.nextInt(5), n = r.nextInt(7);
            StringBuilder a = new StringBuilder();
            for (int i = 0; i < k; i++) a.append((char) ('a' + i));
            boolean noRepeat = r.nextBoolean();
            List<String> got = DecisionTree.words(a.toString(), n, noRepeat);
            assertEquals(ChoicesOracle.wordsByCounting(a.toString(), n, noRepeat), got, a + " " + n + " " + noRepeat);
            long nodes = 0, level = 1;
            for (int d = 0; d <= n; d++) {
                nodes += level;
                level = d == 0 ? level * k : (noRepeat ? level * (k - 1) : level * k);
            }
            assertEquals(nodes, DecisionTree.callsByRunning(a.toString(), n, noRepeat), a + " " + n + " " + noRepeat);
        }
    }

    @Test
    void theLargestLessonSizesAndTheDepth() {
        assertEquals(59049, DecisionTree.words("abc", 10, false).size());
        assertEquals(3 * 512, DecisionTree.words("abc", 10, true).size());
        assertEquals(88573, DecisionTree.callsByRunning("abc", 10, false));
        assertEquals(1, DecisionTree.words("abcdef", 0, true).size());
    }
}
