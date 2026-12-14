package atlas.hashing.nativeadapters;

import java.util.Arrays;
import java.util.Objects;

public class EarliestAwesome1542 {
    public int longestAwesome(String s) {
        Objects.requireNonNull(s, "s");
        for (int i = 0; i < s.length(); i++) {
            char digit = s.charAt(i);
            if (digit < '0' || digit > '9') throw new IllegalArgumentException("ASCII digits required");
        }
        int[] first = new int[1 << 10];
        Arrays.fill(first, -1);
        first[0] = 0;
        int parity = 0;
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            parity ^= 1 << (s.charAt(i) - '0');
            int end = i + 1;
            if (first[parity] >= 0) best = Math.max(best, end - first[parity]);
            for (int digit = 0; digit < 10; digit++) {
                int start = first[parity ^ (1 << digit)];
                if (start >= 0) best = Math.max(best, end - start);
            }
            if (first[parity] < 0) first[parity] = end;
        }
        return best;
    }
}
