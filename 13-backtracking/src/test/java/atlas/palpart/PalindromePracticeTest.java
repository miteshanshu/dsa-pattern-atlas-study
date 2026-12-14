package atlas.palpart;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PalindromePracticeTest {
    @Test
    void longestPalindromeOfficialCases() {
        assertEquals(7, LongestPalindrome.longestPalindrome("abccccdd"));
        assertEquals(1, LongestPalindrome.longestPalindrome("a"));
        assertEquals(2, LongestPalindrome.longestPalindrome("bb"));
        assertEquals(3, LongestPalindrome.longestPalindrome("aba"));
        assertThrows(IllegalArgumentException.class, () -> LongestPalindrome.longestPalindrome(null));
    }

    @Test
    void longestPalindromeAgreesWithAPermutationSearch() {
        Random random = new Random(4091);
        for (int round = 0; round < 60; round++) {
            int length = 1 + random.nextInt(7);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(3)));
            }
            assertEquals(slowLongest(text.toString()), LongestPalindrome.longestPalindrome(text.toString()), text.toString());
        }
    }

    private static int slowLongest(String text) {
        char[] letters = text.toCharArray();
        java.util.Arrays.sort(letters);
        int best = 0;
        do {
            for (int end = 1; end <= letters.length; end++) {
                if (end <= best) {
                    continue;
                }
                if (reads(new String(letters, 0, end))) {
                    best = end;
                }
            }
        } while (next(letters));
        return best;
    }

    private static boolean next(char[] letters) {
        int pivot = letters.length - 2;
        while (pivot >= 0 && letters[pivot] >= letters[pivot + 1]) {
            pivot--;
        }
        if (pivot < 0) {
            return false;
        }
        int swap = letters.length - 1;
        while (letters[swap] <= letters[pivot]) {
            swap--;
        }
        char held = letters[pivot];
        letters[pivot] = letters[swap];
        letters[swap] = held;
        for (int left = pivot + 1, right = letters.length - 1; left < right; left++, right--) {
            held = letters[left];
            letters[left] = letters[right];
            letters[right] = held;
        }
        return true;
    }

    private static boolean reads(CharSequence text) {
        for (int i = 0; i < text.length() / 2; i++) {
            if (text.charAt(i) != text.charAt(text.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    @Test
    void maxProductOfficialCases() {
        assertEquals(9, MaxProductPalindromic.maxProduct("leetcodecom"));
        assertEquals(1, MaxProductPalindromic.maxProduct("bb"));
        assertEquals(25, MaxProductPalindromic.maxProduct("accbcaxxcxx"));
        assertThrows(IllegalArgumentException.class, () -> MaxProductPalindromic.maxProduct(""));
    }

    @Test
    void maxProductAgreesWithATernarySearch() {
        Random random = new Random(4092);
        for (int round = 0; round < 40; round++) {
            int length = 1 + random.nextInt(8);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(2)));
            }
            assertEquals(slowProduct(text.toString()), MaxProductPalindromic.maxProduct(text.toString()), text.toString());
        }
    }

    private static int slowProduct(String text) {
        int best = 0;
        int states = 1;
        for (int i = 0; i < text.length(); i++) {
            states *= 3;
        }
        for (int state = 0; state < states; state++) {
            StringBuilder first = new StringBuilder();
            StringBuilder second = new StringBuilder();
            int rest = state;
            for (int i = 0; i < text.length(); i++) {
                int choice = rest % 3;
                rest /= 3;
                if (choice == 1) {
                    first.append(text.charAt(i));
                } else if (choice == 2) {
                    second.append(text.charAt(i));
                }
            }
            if (reads(first) && reads(second)) {
                best = Math.max(best, first.length() * second.length());
            }
        }
        return best;
    }

    @Test
    void partitionCostOfficialCases() {
        assertEquals(1, PartitionCost.palindromePartition("abc", 2));
        assertEquals(0, PartitionCost.palindromePartition("aabbc", 3));
        assertEquals(0, PartitionCost.palindromePartition("leetcode", 8));
        assertThrows(IllegalArgumentException.class, () -> PartitionCost.palindromePartition(null, 1));
        assertThrows(IllegalArgumentException.class, () -> PartitionCost.palindromePartition("abc", 4));
    }

    @Test
    void partitionCostAgreesWithACutSearch() {
        Random random = new Random(4093);
        for (int round = 0; round < 60; round++) {
            int length = 1 + random.nextInt(7);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(2)));
            }
            int k = 1 + random.nextInt(length);
            assertEquals(slowCost(text.toString(), k), PartitionCost.palindromePartition(text.toString(), k),
                    text.toString() + " k=" + k);
        }
    }

    private static int slowCost(String text, int k) {
        int best = Integer.MAX_VALUE;
        int gaps = text.length() - 1;
        for (int mask = 0; mask < (1 << gaps); mask++) {
            if (Integer.bitCount(mask) != k - 1) {
                continue;
            }
            int total = 0;
            int start = 0;
            for (int position = 0; position < gaps; position++) {
                if ((mask & (1 << position)) != 0) {
                    total += changes(text, start, position + 1);
                    start = position + 1;
                }
            }
            total += changes(text, start, text.length());
            best = Math.min(best, total);
        }
        return best;
    }

    private static int changes(String text, int start, int end) {
        int count = 0;
        int left = start;
        int right = end - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                count++;
            }
            left++;
            right--;
        }
        return count;
    }
}
