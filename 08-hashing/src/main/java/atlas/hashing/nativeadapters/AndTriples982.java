package atlas.hashing.nativeadapters;

import java.util.HashMap;
import java.util.Map;

public final class AndTriples982 {
    public int countTriplets(int[] nums) {
        Map<Integer, Integer> pairMasks = new HashMap<>();
        for (int first : nums) {
            for (int second : nums) {
                int mask = first & second;
                pairMasks.put(mask, pairMasks.getOrDefault(mask, 0) + 1);
            }
        }
        int triples = 0;
        for (int third : nums) {
            for (Map.Entry<Integer, Integer> group : pairMasks.entrySet()) {
                if ((group.getKey() & third) == 0) triples += group.getValue();
            }
        }
        return triples;
    }
}
