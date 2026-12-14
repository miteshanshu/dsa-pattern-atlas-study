package atlas.xorequalsk;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Prefix XOR with a frequency map: the counting and longest-run problems of the row. */
public final class SubarrayXorK {
    private SubarrayXorK() { }

    /** The number of subarrays of arr whose XOR equals k. */
    public static long countSubarraysXorK(int[] arr, int k) {
        Objects.requireNonNull(arr, "arr");
        Map<Integer, Long> seen = new HashMap<>();
        seen.put(0, 1L);
        int pre = 0;
        long count = 0;
        for (int v : arr) {
            pre ^= v;
            count += seen.getOrDefault(pre ^ k, 0L);
            seen.merge(pre, 1L, Long::sum);
        }
        return count;
    }

    /** Problem 1915: the number of substrings of word in which at most one letter has an odd count. */
    public static long countWonderful(String word) {
        Objects.requireNonNull(word, "word");
        Map<Integer, Long> seen = new HashMap<>();
        seen.put(0, 1L);
        int mask = 0;
        long count = 0;
        for (int i = 0; i < word.length(); i++) {
            mask ^= 1 << (word.charAt(i) - 'a');
            count += seen.getOrDefault(mask, 0L);
            for (int b = 0; b < 10; b++) count += seen.getOrDefault(mask ^ (1 << b), 0L);
            seen.merge(mask, 1L, Long::sum);
        }
        return count;
    }

    /** Problem 1371: the length of the longest substring of s in which every vowel has an even count. */
    public static int longestEvenVowels(String s) {
        Objects.requireNonNull(s, "s");
        Map<Integer, Integer> earliest = new HashMap<>();
        earliest.put(0, -1);
        int mask = 0;
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            int bit = vowelBit(s.charAt(i));
            if (bit >= 0) mask ^= 1 << bit;
            Integer first = earliest.get(mask);
            if (first == null) earliest.put(mask, i);
            else best = Math.max(best, i - first);
        }
        return best;
    }

    /** The bit of ch in the vowel mask, or -1 when ch is a consonant. */
    private static int vowelBit(char ch) {
        switch (ch) {
            case 'a': return 0;
            case 'e': return 1;
            case 'i': return 2;
            case 'o': return 3;
            case 'u': return 4;
            default: return -1;
        }
    }

    /** Problem 1829: for each query, the k below 2^maximumBit that maximizes the XOR of the remaining prefix with k. */
    public static int[] maxXorQueries(int[] nums, int maximumBit) {
        Objects.requireNonNull(nums, "nums");
        if (maximumBit < 1 || maximumBit > 20) throw new IllegalArgumentException("maximumBit must be in 1..20");
        int limit = 1 << maximumBit;
        int total = 0;
        for (int v : nums) {
            if (v < 0 || v >= limit) throw new IllegalArgumentException("values must be in 0..2^maximumBit - 1");
            total ^= v;
        }
        int mask = limit - 1;
        int[] answer = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            answer[i] = total ^ mask;
            total ^= nums[nums.length - 1 - i];
        }
        return answer;
    }
}
