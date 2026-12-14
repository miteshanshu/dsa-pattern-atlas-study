package atlas.subsets;

import java.util.List;

/** Standalone solution: each word becomes a bit mask of its letters, or a mark that it repeats a letter and can never be used. One call looks at one word and either excludes it or includes it when none of its letters is used yet, and the call returns the longest total length from that word on. */
public final class ConcatLength {
    public int longestUnique(List<String> arr) {
        int[] masks = new int[arr.size()];
        for (int i = 0; i < masks.length; i++) {
            int mask = 0;
            for (char c : arr.get(i).toCharArray()) {
                int bit = 1 << (c - 'a');
                if ((mask & bit) != 0) mask = -1;
                if (mask < 0) break;
                mask |= bit;
            }
            masks[i] = mask;
        }
        return best(arr, masks, 0, 0);
    }

    private int best(List<String> arr, int[] masks, int index, int used) {
        if (index == masks.length) return 0;
        int skip = best(arr, masks, index + 1, used);
        if (masks[index] < 0 || (masks[index] & used) != 0) return skip;
        return Math.max(skip, arr.get(index).length() + best(arr, masks, index + 1, used | masks[index]));
    }
}
