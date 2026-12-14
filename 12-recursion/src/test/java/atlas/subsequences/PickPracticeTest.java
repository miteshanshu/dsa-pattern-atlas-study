package atlas.subsequences;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PickPracticeTest {
    @Test
    void binaryWatchExamplesAndTheClockOracle() {
        BinaryWatch b = new BinaryWatch();
        List<String> one = b.readBinaryWatch(1);
        Collections.sort(one);
        assertEquals(List.of("0:01", "0:02", "0:04", "0:08", "0:16", "0:32", "1:00", "2:00", "4:00", "8:00"), one);
        assertEquals(List.of(), b.readBinaryWatch(9));
        assertEquals(List.of("0:00"), b.readBinaryWatch(0));
        for (int on = 0; on <= 10; on++) {
            List<String> got = b.readBinaryWatch(on), want = PickOracle.watchByClock(on);
            Collections.sort(got);
            Collections.sort(want);
            assertEquals(want, got, "turnedOn=" + on);
        }
    }

    @Test
    void maxOrExamplesAndTheMaskOracle() {
        MaxOrSubsets m = new MaxOrSubsets();
        assertEquals(2, m.countMaxOrSubsets(new int[] {3, 1}));
        assertEquals(7, m.countMaxOrSubsets(new int[] {2, 2, 2}));
        assertEquals(6, m.countMaxOrSubsets(new int[] {3, 2, 1, 5}));
        assertEquals(1, m.countMaxOrSubsets(new int[] {7}));
        Random r = new Random(2044);
        for (int rep = 0; rep < 600; rep++) {
            int n = 1 + r.nextInt(16);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + r.nextInt(rep % 3 == 0 ? 100_000 : 8);
            int[] copy = a.clone();
            assertEquals(PickOracle.maxOrByMask(a), m.countMaxOrSubsets(a), java.util.Arrays.toString(copy));
            assertEquals(java.util.Arrays.toString(copy), java.util.Arrays.toString(a));
        }
        int[] same = new int[16];
        java.util.Arrays.fill(same, 100_000);
        assertEquals(65_535, m.countMaxOrSubsets(same));
    }

    @Test
    void wordScoreExamplesAndTheMaskOracle() {
        WordScore w = new WordScore();
        int[] s1 = {1, 0, 9, 5, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int[] s2 = {4, 4, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 0, 10};
        int[] s3 = {0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0};
        assertEquals(23, w.maxScoreWords(new String[] {"dog", "cat", "dad", "good"}, new char[] {'a', 'a', 'c', 'd', 'd', 'd', 'g', 'o', 'o'}, s1));
        assertEquals(27, w.maxScoreWords(new String[] {"xxxz", "ax", "bx", "cx"}, new char[] {'z', 'a', 'b', 'c', 'x', 'x', 'x'}, s2));
        assertEquals(0, w.maxScoreWords(new String[] {"leetcode"}, new char[] {'l', 'e', 't', 'c', 'o', 'd'}, s3));
        Random r = new Random(1255);
        for (int rep = 0; rep < 400; rep++) {
            int n = 1 + r.nextInt(rep % 20 == 0 ? 14 : 8);
            String[] words = new String[n];
            for (int i = 0; i < n; i++) {
                StringBuilder b = new StringBuilder();
                int len = 1 + r.nextInt(5);
                for (int j = 0; j < len; j++) b.append((char) ('a' + r.nextInt(6)));
                words[i] = b.toString();
            }
            char[] letters = new char[1 + r.nextInt(30)];
            for (int i = 0; i < letters.length; i++) letters[i] = (char) ('a' + r.nextInt(6));
            int[] score = new int[26];
            for (int i = 0; i < 26; i++) score[i] = r.nextInt(11);
            assertEquals(PickOracle.scoreByMask(words, letters, score), w.maxScoreWords(words, letters, score), String.join(",", words));
        }
        int[] before = s1.clone();
        w.maxScoreWords(new String[] {"dog", "cat"}, new char[] {'d', 'o', 'g'}, s1);
        assertEquals(java.util.Arrays.toString(before), java.util.Arrays.toString(s1));
    }
}
