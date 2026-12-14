package atlas.xorequalsk;

/** Direct walks that check the row: quadratic counts and brute force over every k. */
public final class SubarrayXorKOracle {
    private SubarrayXorKOracle() { }

    /** The number of subarrays of arr whose XOR equals k, by walking every subarray. */
    public static long countSubarraysXorK(int[] arr, int k) {
        long count = 0;
        for (int l = 0; l < arr.length; l++) {
            int run = 0;
            for (int r = l; r < arr.length; r++) {
                run ^= arr[r];
                if (run == k) count++;
            }
        }
        return count;
    }

    /** The number of wonderful substrings of word, by counting letters for every substring. */
    public static long countWonderful(String word) {
        long count = 0;
        for (int l = 0; l < word.length(); l++) {
            int[] freq = new int[10];
            for (int r = l; r < word.length(); r++) {
                freq[word.charAt(r) - 'a']++;
                int odd = 0;
                for (int f : freq) if (f % 2 == 1) odd++;
                if (odd <= 1) count++;
            }
        }
        return count;
    }

    /** The longest substring of s with every vowel at an even count, by checking every substring. */
    public static int longestEvenVowels(String s) {
        int best = 0;
        for (int l = 0; l < s.length(); l++) {
            int[] freq = new int[5];
            for (int r = l; r < s.length(); r++) {
                int bit = vowelIndex(s.charAt(r));
                if (bit >= 0) freq[bit]++;
                boolean even = true;
                for (int f : freq) if (f % 2 == 1) even = false;
                if (even) best = Math.max(best, r - l + 1);
            }
        }
        return best;
    }

    private static int vowelIndex(char ch) {
        switch (ch) {
            case 'a': return 0;
            case 'e': return 1;
            case 'i': return 2;
            case 'o': return 3;
            case 'u': return 4;
            default: return -1;
        }
    }

    /** Problem 1829 by re-walking each query and trying every k below 2^maximumBit. */
    public static int[] maxXorQueries(int[] nums, int maximumBit) {
        int limit = 1 << maximumBit;
        int[] answer = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int total = 0;
            for (int j = 0; j < nums.length - i; j++) total ^= nums[j];
            int bestK = 0, bestValue = -1;
            for (int k = 0; k < limit; k++) {
                int value = total ^ k;
                if (value > bestValue) { bestValue = value; bestK = k; }
            }
            answer[i] = bestK;
        }
        return answer;
    }
}
