package atlas.intervals;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 763 Partition Labels: the sizes of the largest number of letter-closed parts. */
public final class Q763 {

    private Q763() {
    }

    /** Partition sizes, each part holding every occurrence of the letters it contains. */
    public static int[] partitionSizes(String s) {
        if (s == null || s.isEmpty()) {
            return new int[0];
        }
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> sizes = new ArrayList<>();
        int start = 0;
        int end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                sizes.add(end - start + 1);
                start = i + 1;
            }
        }
        int[] out = new int[sizes.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = sizes.get(i);
        }
        return out;
    }
}
