package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class AnagramWindowsTest {
    @Test void officialAndOverlapExamples() {
        assertEquals(3, AnagramWindows.count("forxxorfxdofr", "for"));
        assertEquals(List.of(0, 1, 3, 4), AnagramWindows.starts("aabaabaa", "aaba"));
        assertEquals(List.of(0, 6), AnagramWindows.starts("cbaebabacd", "abc"));
        assertEquals(List.of(0, 1, 2), AnagramWindows.starts("abab", "ab"));
        assertEquals(List.of(2), AnagramWindows.starts("aaab", "ab"));
    }

    @Test void exactMultiplicityAndFinalWindow() {
        assertEquals(List.of(), AnagramWindows.starts("abb", "aab"));
        assertEquals(List.of(2), AnagramWindows.starts("zzab", "ab"));
        assertEquals(List.of(0, 1, 2), AnagramWindows.starts("aaaa", "aa"));
        assertEquals(List.of(), AnagramWindows.starts("ad", "bc"));
        assertEquals(List.of(0), AnagramWindows.starts("z", "z"));
        assertEquals(List.of(0), AnagramWindows.starts("ba", "ab"));
    }

    @Test void declaredDomainBeforeNoFitOrEarlyMatch() {
        for (int method = 0; method < 4; method++) {
            int selected = method;
            assertThrows(NullPointerException.class, () -> call(selected, null, "a"));
            assertThrows(NullPointerException.class, () -> call(selected, "a", null));
            assertThrows(IllegalArgumentException.class, () -> call(selected, "abc", ""));
            assertThrows(IllegalArgumentException.class, () -> call(selected, "a!", "aaa"));
            assertThrows(IllegalArgumentException.class, () -> call(selected, "", "A"));
            assertThrows(IllegalArgumentException.class, () -> call(selected, "abc!", "ab"));
            assertThrows(IllegalArgumentException.class, () -> call(selected, "é", "a"));
            assertEquals(0, call(selected, "", "a"));
            assertEquals(0, call(selected, "a", "aaa"));
        }
    }

    private static int call(int method, String text, String pattern) {
        return switch (method) {
            case 0 -> AnagramWindows.count(text, pattern);
            case 1 -> AnagramWindows.starts(text, pattern).size();
            case 2 -> AnagramWindows.comparedStarts(text, pattern).size();
            default -> AnagramWindows.sortedStarts(text, pattern).size();
        };
    }

    @Test void randomIndependentRemovalOracle() {
        Random random = new Random(1005);
        for (int trial = 0; trial < 5000; trial++) {
            String text = word(random, random.nextInt(25));
            String pattern = word(random, 1 + random.nextInt(10));
            List<Integer> expected = oracle(text, pattern);
            assertEquals(expected, AnagramWindows.starts(text, pattern));
            assertEquals(expected, AnagramWindows.comparedStarts(text, pattern));
            assertEquals(expected, AnagramWindows.sortedStarts(text, pattern));
            assertEquals(expected.size(), AnagramWindows.count(text, pattern));
        }
    }

    private static String word(Random random, int size) {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < size; i++) s.append((char) ('a' + random.nextInt(4)));
        return s.toString();
    }

    private static List<Integer> oracle(String text, String pattern) {
        List<Integer> starts = new ArrayList<>();
        for (int left = 0; left <= text.length() - pattern.length(); left++) {
            StringBuilder unused = new StringBuilder(pattern);
            boolean same = true;
            for (int offset = 0; offset < pattern.length(); offset++) {
                int found = unused.indexOf(String.valueOf(text.charAt(left + offset)));
                if (found < 0) { same = false; break; }
                unused.deleteCharAt(found);
            }
            if (same) starts.add(left);
        }
        return starts;
    }

    @Test void resultsAreDetachedImmutableAndCountsDoNotWrap() {
        var starts = AnagramWindows.starts("abab", "ab");
        assertThrows(UnsupportedOperationException.class, () -> starts.add(7));
        AnagramWindows.starts("zz", "zz");
        assertEquals(List.of(0, 1, 2), starts);
        String many = "a".repeat(70000);
        assertEquals(4465, AnagramWindows.count(many, "a".repeat(65536)));
        assertEquals(70000, AnagramWindows.count(many, "a"));
    }
}
