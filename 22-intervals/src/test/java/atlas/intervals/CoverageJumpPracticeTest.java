package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the two practice problems against their official examples and against a brute reading. */
class CoverageJumpPracticeTest {

    @Test
    void partitionLabelsAnswersItsExamples() {
        assertEquals("[9, 7, 8]", Arrays.toString(Q763.partitionSizes("ababcbacadefegdehijhklij")));
        assertEquals("[10]", Arrays.toString(Q763.partitionSizes("eccbbbbdec")));
        assertEquals("[1]", Arrays.toString(Q763.partitionSizes("a")));
        assertEquals("[4, 2]", Arrays.toString(Q763.partitionSizes("ababcc")));
    }

    @Test
    void partitionLabelsAgreesWithTheLetterSpans() {
        Random random = new Random(2221L);
        for (int trial = 0; trial < 200; trial++) {
            int length = 1 + random.nextInt(12);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(3)));
            }
            assertEquals(spansByBrute(text.toString()), Arrays.toString(Q763.partitionSizes(text.toString())), text.toString());
        }
    }

    @Test
    void canReachAnswersItsExamples() {
        int[] lesson = {4, 2, 3, 0, 3, 1, 2};
        assertTrue(Q1306.canReach(lesson, 5));
        assertTrue(Q1306.canReach(lesson, 0));
        assertFalse(Q1306.canReach(new int[] {3, 0, 2, 1, 2}, 2));
        assertTrue(Q1306.canReach(new int[] {0}, 0));
        assertFalse(Q1306.canReach(new int[] {1, 1}, 0));
    }

    @Test
    void canReachAgreesWithAWalkOverThePositions() {
        Random random = new Random(2222L);
        for (int trial = 0; trial < 200; trial++) {
            int length = 1 + random.nextInt(6);
            int[] arr = new int[length];
            for (int i = 0; i < length; i++) {
                arr[i] = random.nextInt(length);
            }
            int start = random.nextInt(length);
            assertEquals(reachesZeroByWalk(arr, start), Q1306.canReach(arr, start), Arrays.toString(arr) + " " + start);
        }
    }

    @Test
    void theTwoPracticesUseDifferentReadings() {
        assertTrue(Q1306.canReach(new int[] {1, 1, 0}, 0));
        assertEquals("[1, 1, 1]", Arrays.toString(Q763.partitionSizes("abc")));
        assertFalse(Q1306.canReach(new int[] {1, 1}, 0));
    }

    private static String spansByBrute(String text) {
        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, -1);
        Arrays.fill(last, -1);
        for (int i = 0; i < text.length(); i++) {
            int letter = text.charAt(i) - 'a';
            if (first[letter] == -1) {
                first[letter] = i;
            }
            last[letter] = i;
        }
        List<Integer> sizes = new ArrayList<>();
        int start = 0;
        int i = 0;
        while (i < text.length()) {
            int reach = last[text.charAt(i) - 'a'];
            for (int j = i; j <= reach; j++) {
                reach = Math.max(reach, last[text.charAt(j) - 'a']);
            }
            sizes.add(reach - start + 1);
            start = reach + 1;
            i = reach + 1;
        }
        return sizes.toString();
    }

    private static boolean reachesZeroByWalk(int[] arr, int start) {
        boolean[] seen = new boolean[arr.length];
        List<Integer> open = new ArrayList<>();
        open.add(start);
        seen[start] = true;
        while (!open.isEmpty()) {
            int at = open.remove(open.size() - 1);
            if (arr[at] == 0) {
                return true;
            }
            for (int next : new int[] {at - arr[at], at + arr[at]}) {
                if (next >= 0 && next < arr.length && !seen[next]) {
                    seen[next] = true;
                    open.add(next);
                }
            }
        }
        return false;
    }
}
