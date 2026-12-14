package atlas.attoggle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TogglePracticeTest {

    /** The letter found by counting both strings, used as the check on 389. */
    private static char slowLetter(String s, String t) {
        int[] counts = new int[128];
        for (int index = 0; index < t.length(); index++) {
            counts[t.charAt(index)]++;
        }
        for (int index = 0; index < s.length(); index++) {
            counts[s.charAt(index)]--;
        }
        for (int index = 0; index < counts.length; index++) {
            if (counts[index] == 1) {
                return (char) index;
            }
        }
        throw new IllegalStateException("no extra letter");
    }

    /** The XOR of every pairing found by writing them out, used as the check on 2425. */
    private static int slowPairings(int[] nums1, int[] nums2) {
        int answer = 0;
        for (int first : nums1) {
            for (int second : nums2) {
                answer ^= first ^ second;
            }
        }
        return answer;
    }

    @Test
    @DisplayName("389 answers both of its official examples")
    void letterOfficial() {
        assertEquals('e', Q389.findTheDifference("abcd", "abcde"));
        assertEquals('y', Q389.findTheDifference("", "y"));
    }

    @Test
    @DisplayName("389 answers a single repeated letter and a long pair")
    void letterEdges() {
        assertEquals('a', Q389.findTheDifference("aa", "aaa"));
        assertEquals('z', Q389.findTheDifference("abcdefghijklmnopqrstuvwxy", "abcdefghijklmnopqrstuvwxyz"));
        assertThrows(IllegalArgumentException.class, () -> Q389.findTheDifference(null, "a"));
        assertThrows(IllegalArgumentException.class, () -> Q389.findTheDifference("a", null));
        assertThrows(IllegalArgumentException.class, () -> Q389.findTheDifference("a", "abc"));
    }

    @Test
    @DisplayName("389 agrees with a counted answer on five hundred random pairs")
    void letterRandom() {
        Random random = new Random(389);
        for (int trial = 0; trial < 500; trial++) {
            StringBuilder first = new StringBuilder();
            int length = random.nextInt(12);
            for (int index = 0; index < length; index++) {
                first.append((char) ('a' + random.nextInt(26)));
            }
            char extra = (char) ('a' + random.nextInt(26));
            String second = first.toString() + extra;
            assertEquals(slowLetter(first.toString(), second), Q389.findTheDifference(first.toString(), second),
                    "trial " + trial);
        }
    }

    @Test
    @DisplayName("2425 answers both of its official examples")
    void pairingsOfficial() {
        assertEquals(13, Q2425.xorAllNums(new int[] {2, 1, 3}, new int[] {10, 2, 5, 0}));
        assertEquals(0, Q2425.xorAllNums(new int[] {1, 2}, new int[] {3, 4}));
    }

    @Test
    @DisplayName("2425 answers two odd lengths and two even ones")
    void pairingsEdges() {
        assertEquals(0, Q2425.xorAllNums(new int[] {1}, new int[] {1}));
        assertEquals(3, Q2425.xorAllNums(new int[] {1, 2}, new int[] {1}));
        assertEquals(3, Q2425.xorAllNums(new int[] {1}, new int[] {1, 2}));
        assertEquals(0, Q2425.xorAllNums(new int[0], new int[] {1, 2, 3}));
        assertThrows(IllegalArgumentException.class, () -> Q2425.xorAllNums(null, new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> Q2425.xorAllNums(new int[] {1}, null));
    }

    @Test
    @DisplayName("2425 agrees with a written-out pairing on five hundred random arrays")
    void pairingsRandom() {
        Random random = new Random(2425);
        for (int trial = 0; trial < 500; trial++) {
            int[] nums1 = new int[random.nextInt(6)];
            int[] nums2 = new int[random.nextInt(6)];
            for (int index = 0; index < nums1.length; index++) {
                nums1[index] = random.nextInt(100);
            }
            for (int index = 0; index < nums2.length; index++) {
                nums2[index] = random.nextInt(100);
            }
            assertEquals(slowPairings(nums1, nums2), Q2425.xorAllNums(nums1, nums2), "trial " + trial);
        }
    }

    @Test
    @DisplayName("both problems read the same bit twice and cancel it")
    void bothCancelByXor() {
        assertEquals(0, 13 ^ 13);
        assertEquals(13, 13 ^ 0);
        assertEquals(0, Q2425.xorAllNums(new int[] {5, 5}, new int[] {7}));
        assertEquals('e', Q389.findTheDifference("abcde", "abcdee"));
    }
}
