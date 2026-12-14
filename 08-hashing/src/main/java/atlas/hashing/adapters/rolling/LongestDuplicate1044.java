package atlas.hashing.adapters.rolling;

public final class LongestDuplicate1044 {
    public String longestDupSubstring(String s) {
        return longest(s, 65_537L, 1_000_000_007L);
    }
    // Package-local parameters make deliberate fingerprint collisions testable.
    String longest(String s, long base, long mod) {
        java.util.Objects.requireNonNull(s, "s");
        if (base < 1 || base >= mod || mod > 1_000_000_009L) {
            throw new IllegalArgumentException("hash parameters");
        }
        int n = s.length();
        long[] prefix = new long[n + 1], power = new long[n + 1];
        power[0] = 1;
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = (prefix[i] * base + s.charAt(i) + 1L) % mod;
            power[i + 1] = power[i] * base % mod;
        }
        int low = 1, high = n - 1, bestStart = 0, bestLength = 0;
        while (low <= high) {
            int length = low + (high - low) / 2;
            int start = duplicate(s, length, prefix, power, mod);
            if (start == -1) high = length - 1;
            else {
                bestStart = start; bestLength = length;
                low = length + 1;
            }
        }
        return s.substring(bestStart, bestStart + bestLength);
    }
    private int duplicate(String s, int length, long[] prefix, long[] power, long mod) {
        java.util.HashMap<Long, java.util.ArrayList<Integer>> buckets = new java.util.HashMap<>();
        for (int start = 0; start <= s.length() - length; start++) {
            long key = (prefix[start + length] - prefix[start] * power[length] % mod + mod) % mod;
            java.util.ArrayList<Integer> earlier = buckets.get(key);
            if (earlier == null) {
                earlier = new java.util.ArrayList<>();
                buckets.put(key, earlier);
            } else {
                for (int other : earlier) {
                    int matched = 0;
                    while (matched < length && s.charAt(start + matched) == s.charAt(other + matched)) matched++;
                    if (matched == length) return start;
                }
            }
            // A rejected collision cannot replace or erase an earlier candidate.
            earlier.add(start);
        }
        return -1;
    }
}
