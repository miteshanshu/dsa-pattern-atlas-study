package atlas.atcount;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CountPracticeTest {

    /** The longest length found by trying every subsequence of a short string, used as the check on 2311. */
    private static int slowLongest(String s, int k) {
        int best = 0;
        int n = s.length();
        for (int mask = 0; mask < (1 << n); mask++) {
            long value = 0;
            int length = 0;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    value = value * 2 + (s.charAt(i) - '0');
                    length++;
                    if (value > k) {
                        break;
                    }
                }
            }
            if (value <= k && length > best) {
                best = length;
            }
        }
        return best;
    }

    /** The total distance found by comparing every pair, used as the check on 477. */
    private static int slowTotal(int[] nums) {
        int total = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                total += Integer.bitCount(nums[i] ^ nums[j]);
            }
        }
        return total;
    }

    @Test
    @DisplayName("2311 answers both of its official examples")
    void longestOfficial() {
        assertEquals(5, Q2311.longestSubsequence("1001010", 5));
        assertEquals(6, Q2311.longestSubsequence("00101001", 1));
    }

    @Test
    @DisplayName("2311 answers an all-zero string, a single one and a k that takes everything")
    void longestEdges() {
        assertEquals(4, Q2311.longestSubsequence("0000", 1));
        assertEquals(1, Q2311.longestSubsequence("1", 1));
        assertEquals(0, Q2311.longestSubsequence("1", 0) + 0);
        assertEquals(6, Q2311.longestSubsequence("101010", 1000000000));
        assertThrows(IllegalArgumentException.class, () -> Q2311.longestSubsequence(null, 1));
        assertThrows(IllegalArgumentException.class, () -> Q2311.longestSubsequence("", 1));
        assertThrows(IllegalArgumentException.class, () -> Q2311.longestSubsequence("102", 1));
        assertThrows(IllegalArgumentException.class, () -> Q2311.longestSubsequence("101", -1));
    }

    @Test
    @DisplayName("2311 agrees with every subsequence of a short string on five hundred random cases")
    void longestRandom() {
        Random random = new Random(2311);
        for (int trial = 0; trial < 500; trial++) {
            int length = 1 + random.nextInt(10);
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < length; i++) {
                s.append(random.nextBoolean() ? '1' : '0');
            }
            int k = random.nextInt(40);
            assertEquals(slowLongest(s.toString(), k), Q2311.longestSubsequence(s.toString(), k),
                    "trial " + trial + " on " + s + " and " + k);
        }
    }

    @Test
    @DisplayName("477 answers both of its official examples")
    void totalOfficial() {
        assertEquals(6, Q477.totalHammingDistance(new int[] {4, 14, 2}));
        assertEquals(4, Q477.totalHammingDistance(new int[] {4, 14, 4}));
    }

    @Test
    @DisplayName("477 answers one number, two numbers and a single zero")
    void totalEdges() {
        assertEquals(0, Q477.totalHammingDistance(new int[] {7}));
        assertEquals(1, Q477.totalHammingDistance(new int[] {0, 1}));
        assertEquals(0, Q477.totalHammingDistance(new int[] {0}));
        assertEquals(9, Q477.totalHammingDistance(new int[] {0, 1, 2, 4}));
        assertThrows(IllegalArgumentException.class, () -> Q477.totalHammingDistance(null));
    }

    @Test
    @DisplayName("477 agrees with every pair compared on five hundred random arrays")
    void totalRandom() {
        Random random = new Random(477);
        for (int trial = 0; trial < 500; trial++) {
            int[] nums = new int[1 + random.nextInt(8)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(1000);
            }
            assertEquals(slowTotal(nums), Q477.totalHammingDistance(nums), "trial " + trial);
        }
    }

    @Test
    @DisplayName("both problems are the row's count of ones used as a loop")
    void bothCountOnes() {
        assertEquals(3, CountWalk.byBuiltIn(13, new CountStats()));
        assertEquals(2, Integer.bitCount(4 ^ 14) / 2 + 1);
        assertEquals(4, Q2311.longestSubsequence("0001", 1));
    }
}
