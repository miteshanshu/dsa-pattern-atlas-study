package atlas.atkdigits;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class KdPracticeTest {
    @Test
    void smallestSubsequenceOfficialExamples() {
        assertEquals("eet", Q2030.smallestSubsequence("leet", 3, 'e', 1));
        assertEquals("ecde", Q2030.smallestSubsequence("leetcode", 4, 'e', 2));
    }

    @Test
    void smallestSubsequenceKeepsTheRepetition() {
        assertEquals("bb", Q2030.smallestSubsequence("bb", 2, 'b', 2));
        assertEquals("abb", Q2030.smallestSubsequence("aaabbbcccddd", 3, 'b', 2));
    }

    @Test
    void smallestSubsequenceMatchesEveryChoice() {
        Random random = new Random(2031);
        for (int t = 0; t < 120; t++) {
            int n = 1 + random.nextInt(7);
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < n; i++) {
                s.append((char) ('a' + random.nextInt(3)));
            }
            int k = 1 + random.nextInt(n);
            char letter = (char) ('a' + random.nextInt(3));
            int have = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == letter) {
                    have++;
                }
            }
            if (have == 0) {
                continue;
            }
            int repetition = 1 + random.nextInt(Math.min(have, k));
            assertEquals(KOracle.smallestSubsequence(s.toString(), k, letter, repetition),
                    Q2030.smallestSubsequence(s.toString(), k, letter, repetition),
                    s + " k=" + k + " letter=" + letter + " repetition=" + repetition);
        }
    }

    @Test
    void smallestSubsequenceHasTheLength() {
        Random random = new Random(2030);
        for (int t = 0; t < 100; t++) {
            int n = 1 + random.nextInt(6);
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < n; i++) {
                s.append((char) ('a' + random.nextInt(3)));
            }
            int k = 1 + random.nextInt(n);
            String built = Q2030.smallestSubsequence(s.toString(), k, 'a', 1);
            assertEquals(k, built.length());
        }
    }

    @Test
    void monotoneOfficialExamples() {
        assertEquals(9, Q738.monotoneIncreasingDigits(10));
        assertEquals(1234, Q738.monotoneIncreasingDigits(1234));
        assertEquals(299, Q738.monotoneIncreasingDigits(332));
    }

    @Test
    void monotoneMatchesEveryCandidate() {
        Random random = new Random(738);
        for (int t = 0; t < 200; t++) {
            int n = random.nextInt(100000);
            assertEquals(KOracle.largestIncreasing(n), Q738.monotoneIncreasingDigits(n));
        }
    }

    @Test
    void monotoneOnSmallNumbers() {
        assertEquals(0, Q738.monotoneIncreasingDigits(0));
        assertEquals(9, Q738.monotoneIncreasingDigits(9));
        assertEquals(19, Q738.monotoneIncreasingDigits(21));
    }

    @Test
    void monotoneOnRepeatedDigits() {
        assertEquals(1111, Q738.monotoneIncreasingDigits(1111));
        assertEquals(999, Q738.monotoneIncreasingDigits(1000));
    }
}
