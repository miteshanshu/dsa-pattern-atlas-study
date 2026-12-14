package atlas.xorequalsk;

import java.util.HashMap;
import java.util.Map;

/** Standalone solution: the length of the longest substring with every vowel at an even count, from a parity mask and a first-position map. */
public final class EvenVowelSubstring {
    public int findTheLongestSubstring(String s) {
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
}
