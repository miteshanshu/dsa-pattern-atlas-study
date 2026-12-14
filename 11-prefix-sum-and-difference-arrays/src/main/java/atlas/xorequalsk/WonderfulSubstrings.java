package atlas.xorequalsk;

import java.util.HashMap;
import java.util.Map;

/** Standalone solution: the number of substrings in which at most one letter has an odd count, from a parity mask and a frequency map. */
public final class WonderfulSubstrings {
    public long wonderfulSubstrings(String word) {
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
}
