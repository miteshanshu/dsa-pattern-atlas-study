package atlas.hashing.adapters.equalprefix;

import java.util.Arrays;
import java.util.Objects;

public final class Awesome1542 {
    public int longestAwesome(String s) {
        Objects.requireNonNull(s, "s");
        int[] first = new int[1 << 10];
        Arrays.fill(first, -1); // -1 means unseen, boundary zero is a real position.
        first[0] = 0;
        int mask = 0, best = 0;
        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            if (digit < 0 || digit > 9) throw new IllegalArgumentException("ASCII digits required");
            mask ^= 1 << digit;
            int boundary = i + 1;
            if (first[mask] >= 0) best = Math.max(best, boundary - first[mask]);
            for (int bit = 0; bit < 10; bit++) {
                int neighbor = mask ^ (1 << bit);
                if (first[neighbor] >= 0) best = Math.max(best, boundary - first[neighbor]);
            }
            if (first[mask] < 0) first[mask] = boundary;
        }
        return best;
    }
}
