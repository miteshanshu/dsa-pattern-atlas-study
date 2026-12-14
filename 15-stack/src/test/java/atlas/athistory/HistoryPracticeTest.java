package atlas.athistory;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HistoryPracticeTest {

    @Test
    void theEditorFrom2296MovesItsCursor() {
        Q2296 editor = new Q2296();
        editor.addText("abcde");
        assertEquals("abc", editor.cursorLeft(2));
        assertEquals(1, editor.deleteText(1));
        assertEquals("abd", editor.cursorRight(1));
    }

    @Test
    void theEditorDeletesOnlyWhatIsLeftOfTheCursor() {
        Q2296 editor = new Q2296();
        editor.addText("abc");
        assertEquals(3, editor.deleteText(10));
        assertEquals("", editor.cursorLeft(1));
        assertEquals(0, editor.deleteText(1));
        editor.addText("xy");
        assertEquals("xy", editor.cursorRight(0));
    }

    @Test
    void theEditorAgreesWithABuilderOnRandomOperations() {
        Random random = new Random(2296);
        for (int round = 0; round < 60; round++) {
            Q2296 editor = new Q2296();
            StringBuilder text = new StringBuilder();
            int at = 0;
            for (int step = 0; step < 40; step++) {
                int op = random.nextInt(10);
                if (op < 4) {
                    String add = "ab".substring(0, 1 + random.nextInt(2));
                    editor.addText(add);
                    text.insert(at, add);
                    at += add.length();
                } else if (op < 6) {
                    int k = random.nextInt(4);
                    int expected = Math.min(k, at);
                    assertEquals(expected, editor.deleteText(k));
                    text.delete(at - expected, at);
                    at -= expected;
                } else if (op < 8) {
                    int k = random.nextInt(4);
                    at = Math.max(0, at - k);
                    assertEquals(tail(text, at), editor.cursorLeft(k));
                } else {
                    int k = random.nextInt(4);
                    at = Math.min(text.length(), at + k);
                    assertEquals(tail(text, at), editor.cursorRight(k));
                }
            }
        }
    }

    @Test
    void theEditorFrom2296AnswersItsOfficialExample() {
        Q2296 editor = new Q2296();
        editor.addText("leetcode");
        assertEquals(4, editor.deleteText(4));
        editor.addText("practice");
        assertEquals("etpractice", editor.cursorRight(3));
        assertEquals("leet", editor.cursorLeft(8));
        assertEquals(4, editor.deleteText(10));
        assertEquals("", editor.cursorLeft(2));
        assertEquals("practi", editor.cursorRight(6));
    }

    @Test
    void theOrderedStreamFrom1656HandsValuesOutInOrder() {
        Q1656 stream = new Q1656(5);
        assertEquals(5, stream.capacity());
        assertEquals(List.of(), stream.insert(3, "ccccc"));
        assertEquals(List.of("aaaaa"), stream.insert(1, "aaaaa"));
        assertEquals(List.of("bbbbb", "ccccc"), stream.insert(2, "bbbbb"));
        assertEquals(List.of(), stream.insert(5, "eeeee"));
        assertEquals(List.of("ddddd", "eeeee"), stream.insert(4, "ddddd"));
    }

    @Test
    void theOrderedStreamHoldsValuesUntilThePointerReachesThem() {
        Q1656 stream = new Q1656();
        assertEquals(List.of(), stream.insert(3, "c"));
        assertEquals(List.of("a"), stream.insert(1, "a"));
        assertEquals(List.of("b", "c"), stream.insert(2, "b"));
        assertEquals(List.of(), stream.insert(5, "e"));
    }

    @Test
    void theOrderedStreamAgreesWithASortedHandout() {
        Random random = new Random(1656);
        for (int round = 0; round < 50; round++) {
            int n = 1 + random.nextInt(8);
            List<Integer> ids = new ArrayList<>();
            for (int i = 1; i <= n; i++) {
                ids.add(i);
            }
            java.util.Collections.shuffle(ids, random);
            Q1656 stream = new Q1656();
            List<String> handed = new ArrayList<>();
            for (int id : ids) {
                handed.addAll(stream.insert(id, "v" + id));
            }
            List<String> expected = new ArrayList<>();
            for (int i = 1; i <= n; i++) {
                expected.add("v" + i);
            }
            assertEquals(expected, handed);
        }
    }

    private static String tail(StringBuilder text, int at) {
        int start = Math.max(0, at - 10);
        return text.substring(start, at);
    }
}
