package atlas.lasttrue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LastTruePracticeTest {
    @Test
    void specialArrayOnTheOfficialExamples() {
        assertEquals(2, Q1608.specialArray(new int[] {3, 5}));
        assertEquals(-1, Q1608.specialArray(new int[] {0, 0}));
        assertEquals(3, Q1608.specialArray(new int[] {0, 4, 3, 0, 4}));
    }

    @Test
    void specialArrayOnTheEdges() {
        assertEquals(1, Q1608.specialArray(new int[] {1}));
        assertEquals(-1, Q1608.specialArray(new int[] {0}));
        assertEquals(1, Q1608.specialArray(new int[] {100}));
    }

    @Test
    void maximumRemovalsOnTheOfficialExamples() {
        assertEquals(2, Q1898.maximumRemovals("abcacb", "ab", new int[] {3, 1, 0}));
        assertEquals(1, Q1898.maximumRemovals("abcbddddd", "abcd", new int[] {3, 2, 1, 4, 5, 6}));
        assertEquals(0, Q1898.maximumRemovals("abcab", "abc", new int[] {0, 1, 2, 3, 4}));
    }

    @Test
    void specialArrayAgreesWithAScanOnRandomArrays() {
        Random random = new Random(2303);
        for (int trial = 0; trial < 300; trial++) {
            int n = 1 + random.nextInt(30);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = random.nextInt(30);
            }
            int expected = -1;
            for (int x = 0; x <= n; x++) {
                int count = 0;
                for (int value : nums) {
                    if (value >= x) {
                        count++;
                    }
                }
                if (count == x) {
                    expected = x;
                }
            }
            assertEquals(expected, Q1608.specialArray(nums), "trial " + trial);
        }
    }

    @Test
    void maximumRemovalsAgreesWithAScanOnRandomCases() {
        Random random = new Random(2304);
        for (int trial = 0; trial < 300; trial++) {
            int length = 2 + random.nextInt(12);
            StringBuilder builder = new StringBuilder();
            for (int i = 0; i < length; i++) {
                builder.append((char) ('a' + random.nextInt(3)));
            }
            String s = builder.toString();
            String p = "" + s.charAt(random.nextInt(length));
            int[] removable = new int[length];
            for (int i = 0; i < length; i++) {
                removable[i] = i;
            }
            for (int i = length - 1; i > 0; i--) {
                int j = random.nextInt(i + 1);
                int swap = removable[i];
                removable[i] = removable[j];
                removable[j] = swap;
            }
            int expected = -1;
            for (int k = 0; k <= removable.length; k++) {
                if (Q1898.keeps(s, p, removable, k)) {
                    expected = k;
                }
            }
            assertEquals(expected, Q1898.maximumRemovals(s, p, removable), "trial " + trial);
        }
    }
}
